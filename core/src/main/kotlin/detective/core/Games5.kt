package detective.core

/**
 * The small games of chapter 5: tossing crêpes (unit 33), a bicycle ride with
 * traffic rules (34 and 39), the mirrors of Versailles (35), a canoe under
 * the Roman bridge (36), the labyrinth (37) and the bay at low tide (38).
 */

// ======================================================================
// Unit 33: crêpes. She puts on what was ordered, tosses, and moves the pan
// under the crêpe. A crêpe on the floor goes to the dog.
// ======================================================================

class CrepeScreen(g: Game, id: String, onExit: () -> Unit, onDone: () -> Unit) : PlayGame(g, id, onExit, onDone) {
    private class Order(val name: String, val face: FaceSpec, val line: Line?, val wants: List<String>, val thanks: Line?)
    private class Filling(val icon: String, val fr: String)

    private val orders = ArrayList<Order>()
    private val fillings = ArrayList<Filling>()
    private var oi = 0
    private var part = 0        // 0 fill, 1 ready to toss, 2 in the air, 3 served, 4 the dog eats
    private val on = ArrayList<String>()
    private var panX = 200f
    private var cx = 200f
    private var cy = 0f
    private var vx = 0f
    private var air = 0f
    private var tosses = 0
    private var dogT = 0f
    private var dogX = 0f
    private var fails = 0

    override fun setup() {
        for (f in j.list("fillings")) fillings.add(Filling(f.str("icon"), Text.french(f.str("text"))))
        for (o in j.list("orders")) orders.add(Order(o.str("name"), FaceSpec.from(o["face"]), lineOf(o["line"]), o.strings("wants"), lineOf(o["thanks"])))
    }

    override fun start() { ask() }
    private fun ask() { clearToast(); part = 0; tosses = 0; fails = 0; on.clear(); panX = 200f; speak(orders[oi].line); rebuild() }

    override fun playButtons() {
        if (part == 0) for ((i, f) in fillings.withIndex()) {
            val b = add(Button("fill:${f.icon}", 6f + i * 65f, 186f, 62f, 50f, "", Style.PLAIN) { fill(f) })
            b.tag = i
        }
        if (part == 1) add(Button("toss", 148f, 206f, 104f, 28f, line("toss")?.fr ?: "Hop !", Style.PRIMARY) { toss() }).also { it.font = Font.DISPLAY; it.size = 15f }
        if (part == 0) voiceButtons(276f, 84f)
    }

    override fun drawsOwn(b: Button) = b.id.startsWith("fill:")

    private fun fill(f: Filling) {
        val o = orders[oi]
        if (!o.wants.contains(f.icon) || on.contains(f.icon)) { button("fill:${f.icon}")?.shake = 1f; miss(); return }
        on.add(f.icon)
        g.audio.sfx("ok")
        if (on.size >= o.wants.size) { part = 1; said = null }
        rebuild()
    }

    private fun toss() {
        if (part != 1) return
        part = 2
        air = 0f
        cx = panX
        val r = 60f - fails * 18f
        val target = (panX + (if (g.rng.next(2) == 0) -1 else 1) * (r * 0.5f + g.rng.next(Math.max(1, (r * 0.5f).toInt())))).coerceIn(80f, 320f)
        vx = target - panX
        g.audio.sfx("tap")
        g.say(line("toss"))
        rebuild()
    }

    override fun touchDown(x: Float, y: Float) { if (touchedSaid(x, y)) return; if (part == 2 || part == 1) panX = panX }
    override fun touchMove(x: Float, y: Float) { goal = x }
    override fun touchUp(x: Float, y: Float) { }
    private var goal = 200f
    override fun keys(dx: Int, dy: Int) { goal = if (dx == 0) panX else panX + dx * 60f }

    override fun play(dt: Float) {
        // the pan goes no faster than her arm
        if (part == 2) panX += (goal.coerceIn(60f, 340f) - panX).coerceIn(-dt * 130f, dt * 130f) else goal = panX
        if (part == 2) {
            air += dt / 2.0f
            cx = (startX() + vx * air)
            cy = Math.sin(air.coerceIn(0f, 1f) * Math.PI).toFloat()
            if (air >= 1f) land()
        }
        if (part == 4) { dogT += dt; if (dogT > 2.2f) { part = 1; rebuild() } }
    }

    private var sx = 200f
    private fun startX() = sx

    private fun land() {
        if (Math.abs(cx - panX) < 30f) {
            g.audio.sfx("ok")
            tosses++
            if (tosses >= j.int("tosses", 1)) {
                part = 3
                rebuild()
                val d0 = speak(orders[oi].thanks)
                after(d0 + 0.7f) { oi++; if (oi >= orders.size) { oi = orders.size - 1; win(line("done"), j.strOrNull("doneNarr")) } else { ask(); sx = panX } }
            } else { part = 1; sx = panX; rebuild() }
        } else {
            fails++
            misses++
            part = 4
            dogT = 0f
            dogX = cx
            g.audio.sfx("bump")
            line("dog")?.let { g.say(it); showToast(it.fr) }
            sx = panX
            rebuild()
        }
    }

    override fun drawGame(p: Painter) {
        toastY = 120f
        p.fillRect(0f, 0f, Game.W, Game.H, 0xFFF0DDB8.toInt())
        for (k in 0 until 9) p.fillRect(k * 50f, 0f, 25f, 26f, if (k % 2 == 0) C.RED else C.WHITE)
        p.fillRect(0f, 26f, Game.W, 3f, 0xFFC9A46A.toInt())
        p.fillRect(0f, 176f, Game.W, 64f, 0xFF9A6634.toInt())
        p.fillRect(0f, 176f, Game.W, 4f, 0xFFB98A55.toInt())
        val o = orders[oi]
        p.image(Faces.get("crepe$oi", o.face, if (part == 3) "smile" else "neutral"), 10f, 44f, 58f, 63f, false, 1f)
        Text.line(p, "${oi + 1} / ${orders.size}", 39f, 114f, 10f, C.INK, Font.BOLD, Align.CENTER)
        if (part == 0 || part == 3) drawSaid(p, 84f, 40f, 308f, 38f)
        // the pan and the crêpe
        val py = 158f
        if (part != 4 || dogT < 0.1f) {
            val flat = part != 2
            val x = if (part == 2) cx else panX
            val y = if (part == 2) py - 5f - cy * 108f else py - 6f
            val sq = if (flat) 1f else Math.abs(Math.cos(air * Math.PI * 3)).toFloat() * 0.75f + 0.25f
            pan(p, py)
            val h = 13f * sq
            p.fillOval(x - 32f, y - h / 2f, 64f, h + 2f, 0xFFD9A750.toInt())
            p.fillOval(x - 31f, y - h / 2f - 1.5f, 62f, h, 0xFFF0CF8A.toInt())
            for ((i, f) in on.withIndex()) Icons.draw(p, f, x - 21f + i * 22f - (if (on.size == 1) -10f else 0f), y - 17f, 20f)
        } else pan(p, py)
        if (part == 2) p.fillOval(startX() + vx - 30f, py + 12f, 60f, 6f, 0x55C98A14)
        if (part == 4) { val a = Math.min(1f, dogT * 1.6f); Icons.draw(p, "dog", dogX - 90f + a * 60f, 180f - 46f, 50f); if (dogT < 1.5f) p.fillOval(dogX - 24f, 172f, 48f, 8f, 0xFFF0CF8A.toInt()) }
        for (b in buttons) if (b.id.startsWith("fill:")) {
            val f = fillings[b.tag]
            val dx = if (b.shake > 0f) (Math.sin(b.shake * 40.0) * 3.0).toFloat() else 0f
            val used = on.contains(f.icon)
            Draw.card(p, b.x + dx, b.y, b.w, b.h, if (used) 0xFFCFE8D6.toInt() else C.WHITE, 6f)
            Icons.draw(p, f.icon, b.x + 15f + dx, b.y + 3f, 32f)
            var fs = 8.5f
            while (fs > 6f && p.textWidth(f.fr, fs, Font.BOLD) > b.w - 4f) fs -= 0.25f
            Text.line(p, f.fr, b.x + b.w / 2f + dx, b.y + 42f, fs, C.INK, Font.BOLD, Align.CENTER)
        }
        if (part == 1 || part == 2) Text.line(p, if (part == 1) "Toss the crêpe, then slide the pan under it." else "Slide!", 200f, 190f, 10.5f, C.WHITE, Font.BOLD, Align.CENTER)
    }

    private fun pan(p: Painter, py: Float) {
        p.fillOval(panX - 38f, py - 9f, 76f, 20f, C.INK)
        p.fillOval(panX - 34f, py - 8f, 68f, 14f, 0xFF3A3D52.toInt())
        p.line(panX + 34f, py + 1f, panX + 72f, py - 4f, 6f, 0xFF7A5226.toInt())
    }

    override fun stageName() = "order ${oi + 1} part $part"
    override fun advice(): String? {
        if (paused()) return null
        return when (part) {
            0 -> orders[oi].wants.firstOrNull { !on.contains(it) }?.let { "tap:fill:$it" }
            1 -> "tap:toss"
            2 -> "hold:${sx + vx},150"
            else -> null
        }
    }
    override fun mistake(): String? = if (paused() || part != 0) null else fillings.firstOrNull { !orders[oi].wants.contains(it.icon) }?.let { "tap:fill:${it.icon}" }
}

// ======================================================================
// Units 34 and 39: the bicycle. She rolls along; each thing ahead needs one
// right answer. If she does nothing, the bike stops by itself and waits.
// ======================================================================

class BikeScreen(g: Game, id: String, onExit: () -> Unit, onDone: () -> Unit) : PlayGame(g, id, onExit, onDone) {
    /** type: lane (the green path changes side), light, sign (a light with the yellow bike sign), people, turn, slow (a crossing). */
    private class Event(val type: String, val need: String, val line: Line?, val scold: Line?, val look: String, val name: String)
    private val events = ArrayList<Event>()
    private var ei = 0
    private var at = 0f           // distance to the next event, in pixels
    private var speed = 0f
    private var scroll = 0f
    private var lane = 1          // 0 left, 1 middle, 2 right
    private var track = 1
    private var laneX = 1f
    private var trackX = 1f
    private var told = false
    private var solved = false
    private var scolded = false
    private var aside = 0f
    private var bendT = 0f
    private var bendDir = 1f
    private var ended = false
    private var redT = 0f
    private val gap = 210f

    override fun setup() {
        for (e in j.list("events")) events.add(Event(e.str("type"), e.str("need"), lineOf(e["line"]), lineOf(e["scold"]), e.str("look", "tourist"), Text.french(e.str("name"))))
        lane = 1; track = 1
        at = gap
    }

    override fun start() { speed = 46f }

    override fun playButtons() {
        fun sayBtn(id: String, x: Float, w: Float, icon: String, key: String, fn: () -> Unit) {
            val ln = line(key)
            add(Button(id, x, 203f, w, 33f, ln?.fr ?: key, Style.PRIMARY) { g.say(ln); fn() }).also { it.icon = icon; it.iconSize = 22f; it.size = 9.5f }
        }
        sayBtn("left", 4f, 98f, "dir:left", "left") { answer("left") }
        sayBtn("bell", 106f, 90f, "bike_bell", "bell") { answer("bell") }
        sayBtn("brake", 200f, 92f, "brake", "brake") { answer("brake") }
        sayBtn("right", 296f, 100f, "dir:right", "right") { answer("right") }
    }

    private fun cur(): Event? = events.getOrNull(ei)

    private fun answer(a: String) {
        val e = cur() ?: return
        if (!told || solved) return
        if (a != e.need) {
            // braking for a green sign or for people is never a fault; it just does not help
            misses++
            g.audio.sfx("no")
            showToast(e.scold?.fr ?: line("wrong")?.fr ?: "?")
            return
        }
        g.audio.sfx("ok")
        solved = true
        when (e.type) {
            "lane" -> { lane = (lane + if (a == "left") -1 else 1).coerceIn(0, 2) }
            "turn" -> { bendT = 1.6f; bendDir = if (a == "left") -1f else 1f }
            "light" -> redT = 2.2f
            "slow" -> redT = 1.8f
        }
    }

    override fun touchDown(x: Float, y: Float) { touchedSaid(x, y) }

    override fun play(dt: Float) {
        if (ended) return
        laneX += (lane - laneX).coerceIn(-dt * 1.6f, dt * 1.6f)
        trackX += (track - trackX).coerceIn(-dt * 1.4f, dt * 1.4f)
        if (bendT > 0f) bendT -= dt
        val e = cur()
        if (e == null) { ended = true; after(0.6f) { win(line("done"), j.strOrNull("doneNarr")) }; return }
        // speak when it comes into view
        if (!told && at < 150f) {
            told = true
            speak(e.line)
            if (e.type == "lane") track = (track + if (e.need == "left") -1 else 1).coerceIn(0, 2)
        }
        if (solved) aside = Math.min(1f, aside + dt * 1.2f)
        val stopAt = if (e.type == "lane" || e.type == "turn") 40f else 46f
        val waiting = redT > 0f && at < stopAt + 2f
        if (waiting) redT -= dt
        val blocked = (at < stopAt && !solved) || waiting
        val goal = if (blocked) 0f else if (solved && redT > 0f) 34f else 46f
        speed += (goal - speed).coerceIn(-dt * 130f, dt * 60f)
        if (blocked && speed < 1f && !solved && !scolded) {
            scolded = true
            e.scold?.let { g.say(it); showToast(it.fr) }
        }
        scroll += speed * dt
        at -= speed * dt
        if (at < -46f) { ei++; at += gap; told = false; solved = false; scolded = false; aside = 0f; redT = 0f; if (cur() == null) said = null }
    }

    private fun laneAt(v: Float) = 128f + v * 72f
    private val heroY = 168f

    override fun drawGame(p: Painter) {
        toastY = 180f
        val bend = if (bendT > 0f) Math.sin((1.6f - bendT) / 1.6 * Math.PI).toFloat() * 26f * bendDir else 0f
        p.fillRect(0f, 0f, Game.W, Game.H, 0xFFD9CDB4.toInt())
        // houses on both sides go by
        for (side in 0..1) for (k in -1..5) {
            val y = k * 60f + scroll % 60f
            val n = ((scroll / 60f).toInt() - k) and 3
            val x = if (side == 0) -14f - bend * 0.4f else 330f - bend * 0.4f
            p.fillRect(x, y, 84f, 54f, intArrayOf(0xFFC9B48E.toInt(), 0xFFB9A98A.toInt(), 0xFFD8C6A0.toInt(), 0xFFA9B0BC.toInt())[(n + side) and 3])
            for (m in 0..1) p.fillRect(x + 20f + m * 26f, y + 14f, 14f, 22f, 0xFF7C93B0.toInt())
        }
        p.fillRect(72f - bend, 0f, 256f, 204f, 0xFFC9C4B7.toInt())       // pavement
        for (k in -1..7) p.fillRect(72f - bend, k * 32f + scroll % 32f, 256f, 0.8f, 0xFFB0A898.toInt())
        p.fillRect(92f - bend, 0f, 216f, 204f, 0xFF6A7080.toInt())       // road
        val tx = laneAt(trackX) - bend
        p.fillRect(tx - 24f, 0f, 48f, 204f, 0xFF5E9E6A.toInt())
        p.fillRect(tx - 25f, 0f, 2f, 204f, C.WHITE); p.fillRect(tx + 23f, 0f, 2f, 204f, C.WHITE)
        for (k in -1..2) Icons.draw(p, "bike_blue", tx - 9f, k * 100f + scroll % 100f, 18f)
        val e = cur()
        if (e != null) {
            val y = heroY - at
            when (e.type) {
                "light", "sign", "slow" -> {
                    p.fillRect(92f - bend, y + 24f, 216f, 4f, C.WHITE)
                    for (k in 0 until 9) p.fillRect(96f + k * 24f - bend, y, 14f, 20f, 0xCCFFFFFF.toInt())
                    if (e.type != "slow") Icons.draw(p, if (solved && redT <= 0f && e.type == "light") "green_light" else "red_light", 300f - bend, y - 34f, 40f)
                    if (e.type == "sign") Icons.draw(p, "bike_sign", 328f - bend, y - 24f, 36f)
                    val walk = if (redT > 0f || !solved) (t * 26f) % 260f else 400f
                    if (e.type != "sign") for (k in 0 until 3) { val wx = 76f + (walk + k * 80f) % 260f; if (!(solved && redT <= 0f)) p.image(Looks.img(g, arrayOf("shopper_f", "tourist", "passer_f")[k], 1 + (t * 5f).toInt() % 2), wx, y - 12f, 18f, 22.5f, false, 1f) }
                }
                "people" -> for (k in 0 until 3) {
                    val wx = tx - 24f + k * 15f + aside * (if (k == 0) -46f else 46f)
                    p.image(Looks.img(g, if (k == 1) "tourist" else e.look, if (aside > 0f && aside < 1f) 1 + (t * 6f).toInt() % 2 else 0), wx, y - 14f + k * 5f, 18f, 22.5f, false, 1f)
                }
                "turn" -> {
                    val w = p.textWidth(e.name, 10f, Font.BOLD) + 34f
                    val sx = if (e.need == "left") 74f else 326f - w
                    p.fillRoundRect(sx, y - 26f, w, 22f, 4f, 0xFF1D3F8C.toInt())
                    Text.line(p, e.name, if (e.need == "left") sx + 27f else sx + 8f, y - 15f, 10f, C.WHITE, Font.BOLD)
                    Draw.arrow(p, if (e.need == "left") sx + 14f else sx + w - 14f, y - 15f, 14f, e.need, C.WHITE)
                    p.fillRect(if (e.need == "left") 0f else 308f, y + 2f, 92f, 34f, 0xFF6A7080.toInt())
                }
            }
        }
        // her bike, seen from behind
        val bx = laneAt(laneX)
        p.fillOval(bx - 9f, heroY + 20f, 18f, 5f, 0x44000000)
        p.fillRoundRect(bx - 2f, heroY + 4f, 4f, 22f, 2f, C.INK)
        p.line(bx - 11f, heroY - 1f, bx + 11f, heroY - 1f, 2.4f, C.INK)
        val wob = if (speed > 3f) Math.sin(t * 9.0).toFloat() * 0.7f else 0f
        p.image(Looks.hero(g, 1, if (speed > 3f) 1 + (t * 4f).toInt() % 2 else 0), bx - 11f + wob, heroY - 19f, 22f, 27.5f, false, 1f)
        p.fillOval(bx - 8f + wob, heroY - 20f, 16f, 11f, 0xFF3F6DB5.toInt())
        p.fillRect(bx - 1f + wob, heroY - 20f, 2f, 9f, C.WHITE)
        if (said != null && told) drawSaid(p, 60f, 26f, 280f, 34f, false)
        // how far along
        p.fillRoundRect(386f, 40f, 6f, 150f, 3f, 0x66FFFFFF)
        val done = (ei + (gap - at).coerceIn(0f, gap) / gap) / Math.max(1, events.size)
        p.fillOval(383f, 184f - 146f * done.coerceIn(0f, 1f), 12f, 12f, C.MUSTARD)
        Icons.draw(p, j.str("goalIcon", "museum"), 376f, 32f, 20f)
        p.fillRect(0f, 200f, Game.W, 40f, C.INK)
    }

    override fun stageName() = "event ${ei + 1} ${cur()?.type ?: "end"} told=$told"
    override fun advice(): String? { val e = cur(); return if (paused() || e == null || !told || solved) null else "tap:${e.need}" }
    override fun mistake(): String? { val e = cur(); return if (paused() || e == null || !told || solved) null else "tap:" + (if (e.need == "bell") "brake" else "bell") }
}

// ======================================================================
// Unit 35: the Hall of Mirrors. The words are backwards. She reads each
// piece in the opposite mirror, puts them in order, then wipes them away.
// ======================================================================

/** A blocky alphabet, so that a whole word can be drawn as a picture and turned round. */
internal object Blocky {
    private val glyphs = HashMap<Char, String>()
    init {
        val g = "A01110100011000111111100011000110001B11110100011000111110100011000111110C01110100011000010000100001000101110" +
            "D11110100011000110001100011000111110E11111100001000011110100001000011111H10001100011000111111100011000110001" +
            "I11111001000010000100001000010011111N10001110011010110011100011000110001O01110100011000110001100011000101110" +
            "P11110100011000111110100001000010000R11110100011000111110101001001010001S01111100001000001110000010000111110" +
            "T11111001000010000100001000010000100U10001100011000110001100011000101110Z11111000010001000100010001000011111" +
            "M10001110111010110001100011000110001L10000100001000010000100001000011111V10001100011000110001100010101000100"
        var i = 0
        while (i < g.length) { glyphs[g[i]] = g.substring(i + 1, i + 36); i += 36 }
    }
    private val cache = HashMap<String, Img>()

    fun word(s: String, color: Int): Img = cache.getOrPut("$s/$color") {
        val w = s.length * 6 + 1
        val r = Raster(w, 9)
        for ((i, ch) in s.withIndex()) { val bits = glyphs[ch] ?: continue; for (y in 0 until 7) for (x in 0 until 5) if (bits[y * 5 + x] == '1') r.set(1 + i * 6 + x, 1 + y, color) }
        r.toImg()
    }
    fun knows(s: String) = s.all { glyphs.containsKey(it) }
}

class MirrorScreen(g: Game, id: String, onExit: () -> Unit, onDone: () -> Unit) : PlayGame(g, id, onExit, onDone) {
    private val chunks = ArrayList<String>()
    private val places = ArrayList<Int>()     // which mirror each chunk is on
    private val read = HashSet<Int>()
    private var part = 0                      // 0 read, 1 put in order, 2 wipe, 3 done
    private var walk = 0f                     // which mirror she stands before
    private var goal = 0
    private var turnT = 0f
    private val placed = ArrayList<Int>()
    private val order = ArrayList<Int>()
    private var clean = BooleanArray(0)
    private var spongeX = 200f
    private var spongeY = 120f
    private var rubbing = false
    private val gridW = 14
    private val gridH = 4
    private var hatT = 0f
    private var n = 5

    override fun setup() {
        chunks.addAll(j.strings("chunks"))
        n = chunks.size
        for (q in j.list("places")) places.add(q.asInt())
        for (i in chunks.indices) order.add(i)
        for (i in order.size - 1 downTo 1) { val k = g.rng.next(i + 1); val s = order[i]; order[i] = order[k]; order[k] = s }
        if (order.indices.all { order[it] == it }) { order[0] = 1; order[1] = 0 }
        clean = BooleanArray(gridW * gridH)
    }

    override fun start() { hint = j.str("hintRead", j.str("hint")) }

    override fun playButtons() {
        when (part) {
            0 -> {
                if (goal > 0) add(Button("left", 6f, 200f, 44f, 34f, "", Style.PRIMARY) { goal--; rebuild() }).also { it.icon = "dir:left"; it.iconSize = 26f }
                if (goal < n - 1) add(Button("right", 350f, 200f, 44f, 34f, "", Style.PRIMARY) { goal++; rebuild() }).also { it.icon = "dir:right"; it.iconSize = 26f }
                val c = chunkAt(goal)
                if (c >= 0 && !read.contains(c)) add(Button("look", 128f, 202f, 144f, 32f, line("look")?.fr ?: "Look", Style.PRIMARY) { look(c) }).also { it.icon = "gold_mirror"; it.size = 11f }
            }
            1 -> for ((i, c) in order.withIndex()) if (!placed.contains(c)) {
                val w = 368f / n
                add(Button("chunk:$c", 16f + i * w, 150f, w - 6f, 40f, "", Style.PLAIN) { put(c) }).tag = c
            }
        }
    }

    override fun drawsOwn(b: Button) = b.id.startsWith("chunk:")

    private fun chunkAt(m: Int): Int = places.indexOf(m)

    private fun look(c: Int) {
        if (turnT > 0f) return
        g.say(line("look"))
        turnT = 1.8f
        read.add(c)
        g.audio.sfx("ok")
        rebuild()
        after(1.9f) {
            if (read.size >= n) { part = 1; hint = j.str("hintOrder"); rebuild() }
        }
    }

    private fun put(c: Int) {
        if (c != placed.size) { button("chunk:$c")?.shake = 1f; miss(); return }
        placed.add(c)
        g.audio.sfx("ok")
        rebuild()
        if (placed.size >= n) {
            after(0.4f) { open(line("message"), j.strOrNull("messageNarr")) { part = 2; hint = j.str("hintWipe"); rebuild() } }
        }
    }

    override fun touchDown(x: Float, y: Float) { rubbing = part == 2; rub(x, y) }
    override fun touchMove(x: Float, y: Float) { rub(x, y) }
    override fun touchUp(x: Float, y: Float) { rubbing = false }

    private fun rub(x: Float, y: Float) {
        if (part != 2 || !rubbing) return
        spongeX = x; spongeY = y
        for (b in 0 until gridH) for (a in 0 until gridW) {
            val cx = 40f + (a + 0.5f) * 320f / gridW
            val cy = 60f + (b + 0.5f) * 100f / gridH
            if (Math.abs(cx - x) < 26f && Math.abs(cy - y) < 24f) clean[b * gridW + a] = true
        }
        if (clean.all { it }) { part = 3; hint = ""; g.audio.sfx("stamp"); hatT = 0.01f; rebuild(); after(2.6f) { win(line("done"), j.strOrNull("doneNarr")) } }
    }

    override fun play(dt: Float) {
        walk += (goal - walk).coerceIn(-dt * 0.75f, dt * 0.75f)
        if (turnT > 0f) turnT -= dt
        if (hatT > 0f) hatT += dt
    }

    private fun mirror(p: Painter, x: Float, y: Float, w: Float, h: Float) {
        p.fillRoundRect(x, y, w, h, 12f, 0xFFC98A14.toInt())
        p.fillRoundRect(x + 3f, y + 3f, w - 6f, h - 6f, 10f, 0xFFF2C14E.toInt())
        p.fillRoundRect(x + 8f, y + 8f, w - 16f, h - 16f, 7f, 0xFFBFDDF0.toInt())
        p.line(x + w * 0.2f, y + h * 0.4f, x + w * 0.34f, y + h * 0.14f, 3f, 0x88FFFFFF.toInt())
    }

    override fun drawGame(p: Painter) {
        toastY = 196f
        p.fillRect(0f, 0f, Game.W, Game.H, 0xFFF0E2C0.toInt())
        p.fillRect(0f, 176f, Game.W, 64f, 0xFFB07A3F.toInt())
        for (k in 0 until 10) p.line(k * 60f - 70f, 240f, 40f + k * 36f, 176f, 0.8f, 0xFF8F6230.toInt())
        p.fillRect(0f, 26f, Game.W, 5f, 0xFFD9A441.toInt())
        val soap = 0xFFFFFFFF.toInt()
        if (part == 0) {
            val off = walk * 230f
            for (m in 0 until n) {
                val x = 100f + m * 230f - off
                if (x < -210f || x > 400f) continue
                mirror(p, x, 38f, 200f, 132f)
                Icons.draw(p, "candle", x - 24f, 78f, 26f)
                val c = chunkAt(m)
                if (c >= 0) {
                    val img = Blocky.word(chunks[c], if (read.contains(c)) 0xFFE8F3FA.toInt() else soap)
                    var hh = 52f
                    var ww = hh * img.w / img.h
                    if (ww > 168f) { hh *= 168f / ww; ww = 168f }
                    // squash it round its middle as it turns
                    val f = if (m == goal && turnT > 0f) Math.cos((1.8f - turnT).coerceAtMost(1f) * Math.PI).toFloat() else if (read.contains(c)) -1f else 1f
                    val sw = ww * Math.max(0.05f, Math.abs(f))
                    p.image(Blocky.word(chunks[c], 0x55203050), x + 101.5f - sw / 2f, 105.5f - hh / 2f, sw, hh, f > 0f, 1f)
                    p.image(img, x + 100f - sw / 2f, 104f - hh / 2f, sw, hh, f > 0f, 1f)
                }
            }
            val moving = Math.abs(goal - walk) > 0.01f
            p.image(Looks.hero(g, 1, if (moving) 1 + (t * 6f).toInt() % 2 else 0), 186f, 160f, 28f, 35f, false, 1f)
            for (m in 0 until n) { val c = chunkAt(m); p.fillOval(168f + m * 14f, 190f + 6f, 7f, 7f, if (c >= 0 && read.contains(c)) C.GREEN else if (m == goal) C.MUSTARD else 0x66FFFFFF) }
        } else {
            mirror(p, 26f, 36f, 348f, 134f)
            if (part == 1) {
                var x = 40f
                for (c in placed) { val img = Blocky.word(chunks[c], 0xFFFFFFFF.toInt()); val hh = 26f; val ww = Math.min(300f / n + 30f, hh * img.w / img.h); p.image(Blocky.word(chunks[c], 0x55203050), x + 1.5f, 71.5f, ww, hh, false, 1f); p.image(img, x, 70f, ww, hh, false, 1f); x += ww + 2f }
                for (b in buttons) if (b.id.startsWith("chunk:")) {
                    val dx = if (b.shake > 0f) (Math.sin(b.shake * 40.0) * 3.0).toFloat() else 0f
                    Draw.card(p, b.x + dx, b.y, b.w, b.h, C.INK, 6f)
                    val img = Blocky.word(chunks[b.tag], 0xFFFFFFFF.toInt())
                    val ww = Math.min(b.w - 8f, 20f * img.w / img.h)
                    p.image(img, b.x + (b.w - ww) / 2f + dx, b.y + 10f, ww, 20f * ww / (20f * img.w / img.h), false, 1f)
                }
            } else {
                if (hatT > 0f) {
                    // behind her, in the clean glass
                    val a = if (hatT < 0.5f) hatT * 2f else if (hatT > 1.9f) Math.max(0f, 1f - (hatT - 1.9f) * 2.5f) else 1f
                    p.image(Looks.img(g, "blue_hat", 0), 250f, 74f, 60f, 75f, false, a)
                }
                p.image(Looks.hero(g, 0, 0), 170f, 84f, 56f, 70f, false, 0.85f)
                val cw = 320f / gridW
                val ch = 100f / gridH
                for (b in 0 until gridH) for (a in 0 until gridW) if (!clean[b * gridW + a]) {
                    p.fillOval(40f + a * cw - 4f, 54f + b * ch - 3f, cw + 8f, ch + 6f, 0xDDEFF6FB.toInt())
                }
                if (part == 2) Icons.draw(p, "sponge", spongeX - 24f, spongeY - 20f, 48f)
            }
        }
    }

    companion object { fun canWrite(s: String) = Blocky.knows(s) }

    override fun stageName() = "part $part read=${read.size} placed=${placed.size}"
    override fun advice(): String? {
        if (paused()) return null
        when (part) {
            0 -> {
                if (turnT > 0f || Math.abs(goal - walk) > 0.02f) return null
                val c = chunkAt(goal)
                if (c >= 0 && !read.contains(c)) return "tap:look"
                return if (read.size >= n) null else if (goal < n - 1 && (0 until n).any { it > goal && !read.contains(chunkAt(it)) }) "tap:right" else "tap:left"
            }
            1 -> return if (placed.size < n) "tap:chunk:${placed.size}" else null
            2 -> { for (b in 0 until gridH) for (a in 0 until gridW) if (!clean[b * gridW + a]) return "hold:${40f + (a + 0.5f) * 320f / gridW},${60f + (b + 0.5f) * 100f / gridH}"; return "up" }
        }
        return null
    }
    override fun mistake(): String? = if (paused() || part != 1 || placed.size >= n - 1) null else "tap:chunk:${n - 1}"
}

// ======================================================================
// Unit 36: a canoe on the Gardon. She drags it left and right, round rocks
// and ducks, and reads one word in pebbles at each bend.
// ======================================================================

class CanoeScreen(g: Game, id: String, onExit: () -> Unit, onDone: () -> Unit) : PlayGame(g, id, onExit, onDone) {
    private class Thing(val kind: String, val y: Float, val x: Float) { var hit = false; var shy = 0f }
    private class Word(val y: Float, val text: String, val line: Line?, val side: Int, val bridge: Boolean)

    private val things = ArrayList<Thing>()
    private val words = ArrayList<Word>()
    private var x = 0f            // -1 to 1 across the river
    private var goal = 0f
    private var y = 0f
    private var wi = 0
    private var reading = false
    private var speed = 0f
    private var back = 0f
    private var len = 1000f
    private val got = ArrayList<String>()

    override fun setup() {
        len = j.num("length", 1400f)
        for (q in j.list("things")) things.add(Thing(q.str("kind"), q.num("y"), q.num("x")))
        for (w in j.list("words")) words.add(Word(w.num("y"), Text.french(w.str("text")), lineOf(w["line"]), if (w.str("side") == "left") -1 else 1, w.bool("bridge")))
    }

    /** The middle of the river at a distance down it. */
    private fun mid(d: Float) = 200f + Math.sin(d * 0.0075).toFloat() * 46f + Math.sin(d * 0.0031 + 1.0).toFloat() * 22f
    private val half = 74f
    private val cy = 172f

    override fun playButtons() { if (reading) add(Button("read", 140f, 200f, 120f, 32f, "On continue !", Style.PRIMARY) { onward() }).also { it.icon = "canoe"; it.size = 11f } }

    private fun onward() {
        reading = false
        said = null
        rebuild()
    }

    override fun touchDown(x: Float, y: Float) { if (!touchedSaid(x, y)) aim(x) }
    override fun touchMove(x: Float, y: Float) { aim(x) }
    private fun aim(px: Float) { goal = ((px - mid(y)) / (half - 14f)).coerceIn(-1f, 1f) }
    override fun keys(dx: Int, dy: Int) { goal = if (dx == 0) x else (x + dx).coerceIn(-1f, 1f) }

    override fun play(dt: Float) {
        if (reading) { speed += (0f - speed).coerceIn(-dt * 60f, dt * 60f); return }
        x += (goal - x).coerceIn(-dt * 0.9f, dt * 0.9f)
        if (back > 0f) { back -= dt; y -= dt * 26f; return }
        speed += (44f - speed).coerceIn(-dt * 60f, dt * 40f)
        y += speed * dt
        for (q in things) {
            if (q.kind == "ducks") { if (Math.abs(q.y - y) < 60f) q.shy = Math.min(1f, q.shy + dt * 0.5f) }
            val qx = q.x + (if (q.kind == "ducks") (if (q.x >= x) 1f else -1f) * q.shy * 0.2f else 0f)
            if (!q.hit && Math.abs(q.y - y) < 15f && Math.abs(qx - x) < 0.36f) {
                q.hit = q.kind == "ducks"
                misses++
                if (q.kind == "ducks") { line("ducks")?.let { g.say(it); showToast(it.fr) } }
                else { g.audio.sfx("bump"); line("rock")?.let { g.say(it); showToast(it.fr) }; back = 1.1f; speed = 0f }
            }
        }
        val w = words.getOrNull(wi)
        if (w != null && y >= w.y) {
            reading = true
            got.add(w.text)
            wi++
            g.audio.sfx("ok")
            speak(w.line)
            rebuild()
        }
        if (y >= len) { y = len; reading = true; rebuild(); buttons.removeAll2("read"); win(line("done"), j.strOrNull("doneNarr")) }
    }

    private fun ArrayList<Button>.removeAll2(id: String) { val it = iterator(); while (it.hasNext()) if (it.next().id == id) it.remove() }

    override fun drawGame(p: Painter) {
        toastY = 190f
        p.fillRect(0f, 0f, Game.W, Game.H, 0xFF9CB878.toInt())
        // the river in slices
        var sy = -4f
        while (sy < Game.H) {
            val d = y + (cy - sy)
            val m = mid(d)
            p.fillRect(m - half - 13f, sy, half * 2f + 26f, 4.6f, 0xFFE9D9B0.toInt())
            p.fillRect(m - half, sy, half * 2f, 4.6f, 0xFF4F9AC8.toInt())
            val k = Math.floor((d / 4f).toDouble()).toInt()
            if (k % 9 == 0) p.fillRect(m - half + 10f + ((k * 37) and 127), sy, 22f, 1.4f, 0xFF8CC3E2.toInt())
            sy += 4f
        }
        // trees on the banks
        val first = Math.floor(((y - 80f) / 46f).toDouble()).toInt()
        for (k in first..first + 7) { val d = k * 46f; val ty = cy - (d - y); val m = mid(d); val r = ((k * 7919) and 31).toFloat(); Icons.draw(p, "tree", m - half - 62f - r, ty - 26f, 40f); Icons.draw(p, "tree", m + half + 22f + r, ty - 10f, 40f) }
        // words in pebbles on the bank
        for (w in words) {
            val wy = cy - (w.y + 74f - y)
            if (wy < -40f || wy > 260f) continue
            val m = mid(w.y + 74f)
            val tw = p.textWidth(w.text, 20f, Font.DISPLAY) + 14f
            val wx = if (w.side < 0) Math.max(4f, m - half - tw - 2f) else Math.min(396f - tw, m + half + 2f)
            p.fillRoundRect(wx, wy - 15f, tw, 30f, 8f, 0xFFE9D9B0.toInt())
            Text.line(p, w.text, wx + 8f, wy + 1f, 20f, 0xFF6D6656.toInt(), Font.DISPLAY)
            Text.line(p, w.text, wx + 7f, wy, 20f, 0xFF9A9282.toInt(), Font.DISPLAY)
        }
        for (q in things) {
            val qy = cy - (q.y - y)
            if (qy < -30f || qy > 260f) continue
            val sway = if (q.kind == "ducks") (if (q.x >= x) 1f else -1f) * q.shy * 0.2f else 0f
            val qx = mid(q.y) + (q.x + sway) * (half - 14f)
            if (q.kind == "ducks") for (k in 0 until 4) {
                val dx = qx - 12f + k * 9f; val dy = qy + Math.sin(t * 3.0 + k).toFloat()
                val s = if (k == 0) 1f else 0.65f
                p.fillOval(dx - 6f * s, dy - 3f * s, 12f * s, 7f * s, if (k == 0) 0xFF8A6A45.toInt() else 0xFFF2D04A.toInt())
                p.fillOval(dx + 2f * s, dy - 8f * s, 6f * s, 6f * s, if (k == 0) 0xFF27774C.toInt() else 0xFFF2D04A.toInt())
                p.fillRect(dx + 7f * s, dy - 5f * s, 3f * s, 1.8f * s, 0xFFF08A3C.toInt())
            } else {
                p.fillOval(qx - 17f, qy - 3f, 34f, 13f, 0xFF8CC3E2.toInt())
                p.fillPoly(floatArrayOf(qx - 14f, qy + 6f, qx - 11f, qy - 7f, qx - 1f, qy - 12f, qx + 9f, qy - 8f, qx + 14f, qy + 6f), 0xFF7D828F.toInt())
                p.fillPoly(floatArrayOf(qx - 9f, qy - 5f, qx - 1f, qy - 10f, qx + 6f, qy - 6f, qx - 2f, qy - 2f), 0xFFA9AEBB.toInt())
            }
        }
        // the canoe
        val bx = mid(y) + x * (half - 14f)
        p.fillPoly(floatArrayOf(bx, cy - 27f, bx + 9f, cy - 8f, bx + 9f, cy + 12f, bx, cy + 28f, bx - 9f, cy + 12f, bx - 9f, cy - 8f), C.RED)
        p.fillPoly(floatArrayOf(bx, cy - 19f, bx + 5.5f, cy - 6f, bx + 5.5f, cy + 10f, bx, cy + 20f, bx - 5.5f, cy + 10f, bx - 5.5f, cy - 6f), 0xFFA83A37.toInt())
        p.image(Looks.hero(g, 1, 0), bx - 8f, cy - 14f, 16f, 20f, false, 1f)
        val pad = Math.sin(t * 3.4).toFloat()
        p.line(bx - 15f, cy - 4f + pad * 5f, bx + 15f, cy - 4f - pad * 5f, 2f, 0xFF7A5226.toInt())
        p.fillOval(bx - 20f, cy - 8f + pad * 6f, 8f, 5f, 0xFFB07A3F.toInt()); p.fillOval(bx + 12f, cy - 8f - pad * 6f, 8f, 5f, 0xFFB07A3F.toInt())
        // the bridge passes over everything
        for (w in words) if (w.bridge) {
            val by = cy - (w.y - 130f - y)
            if (by > -70f && by < 300f) {
                p.fillRect(0f, by - 26f, Game.W, 46f, 0xFFD8C08C.toInt())
                for (k in 0 until 26) p.fillRect(k * 16f, by - 26f, 1f, 46f, 0xFFB99F68.toInt())
                p.fillRect(0f, by - 4f, Game.W, 1.2f, 0xFFB99F68.toInt())
                p.fillRect(0f, by + 20f, Game.W, 9f, 0x44000000)
                Text.line(p, "LE PONT DU GARD", 200f, by - 14f, 10f, 0xFF7A6234.toInt(), Font.BOLD, Align.CENTER)
            }
        }
        if (reading && said != null) drawSaid(p, 60f, 28f, 280f, 36f, false)
        if (got.isNotEmpty()) {
            val s = got.joinToString(" ")
            val w = p.textWidth(s, 11f, Font.HAND) + 16f
            p.fillRoundRect(200f - w / 2f, 68f, w, 17f, 4f, 0xDDFBF1DC.toInt())
            Text.line(p, s, 200f, 76.5f, 11f, C.INK, Font.HAND, Align.CENTER)
        }
    }

    override fun stageName() = "y=${(y / 100f).toInt()} word $wi reading=$reading"
    override fun advice(): String? {
        if (paused()) return null
        if (reading) return if (button("read") != null) "tap:read" else null
        // the clearest side past the next thing
        var want = 0f
        for (q in things) if (q.y > y - 12f && q.y < y + 120f) { want = if (q.x > 0f) q.x - 0.75f else q.x + 0.75f; break }
        return "hold:${mid(y) + want.coerceIn(-1f, 1f) * (half - 14f)},$cy"
    }
    override fun mistake(): String? {
        if (paused() || reading) return null
        val q = things.firstOrNull { it.kind != "ducks" && it.y > y } ?: return null
        return if (misses == 0 && q.y - y < 110f) "hold:${mid(y) + q.x * (half - 14f)},$cy" else null
    }
}

// ======================================================================
// Unit 37: the labyrinth at Chartres. One long path, at a walk. She steps
// aside at the turns when somebody comes the other way.
// ======================================================================

class LabyrinthScreen(g: Game, id: String, onExit: () -> Unit, onDone: () -> Unit) : PlayGame(g, id, onExit, onDone) {
    private class Walker(var s: Float, val look: String, val from: Float, val to: Float) { var dir = -1f; var wait = 0f }
    private class Find(val s: Float, val icon: String, val line: Line?) { var got = false }

    private val pts = ArrayList<FloatArray>()    // x, y, distance along
    private val turns = ArrayList<Float>()
    private var len = 0f
    private var s = 0f
    private var goal = -1f
    private var touching = false
    private var fx = 0f
    private var fy = 0f
    private val walkers = ArrayList<Walker>()
    private val finds = ArrayList<Find>()
    private var pausedT = 0f
    private var bumpT = 0f
    private var ending = false
    private val cx = 178f
    private val cy = 130f

    override fun setup() {
        // Rings joined by short steps; it winds in from the outside, turning back at each gap.
        val rings = j.int("rings", 5)
        val r0 = 98f
        val dr = 17f
        val gap = 0.30
        var a = Math.PI / 2 + gap
        add(cx, cy + r0 + 8f)
        for (r in 0 until rings) {
            val rad = r0 - r * dr
            val dirSign = if (r % 2 == 0) 1 else -1
            val a0 = if (dirSign > 0) Math.PI / 2 + gap else Math.PI / 2 + 2 * Math.PI - gap
            val a1 = if (dirSign > 0) Math.PI / 2 + 2 * Math.PI - gap else Math.PI / 2 + gap
            val n = 60
            for (k in 0..n) { a = a0 + (a1 - a0) * k / n; add(cx + (Math.cos(a) * rad).toFloat(), cy + (Math.sin(a) * rad).toFloat()) }
            turns.add(len)
        }
        add(cx, cy + 14f)
        add(cx, cy)
        for (w in j.list("walkers")) walkers.add(Walker(w.num("at") * len, w.str("look"), w.num("from") * len, w.num("to") * len))
        for (f in j.list("finds")) finds.add(Find(f.num("at") * len, f.str("icon"), lineOf(f["line"])))
    }

    private fun add(x: Float, y: Float) {
        if (pts.isNotEmpty()) { val q = pts[pts.size - 1]; len += Math.sqrt(((x - q[0]) * (x - q[0]) + (y - q[1]) * (y - q[1])).toDouble()).toFloat() }
        pts.add(floatArrayOf(x, y, len))
    }

    private fun at(d: Float): FloatArray {
        val e = d.coerceIn(0f, len)
        for (i in 1 until pts.size) if (pts[i][2] >= e) {
            val a = pts[i - 1]; val b = pts[i]
            val f = if (b[2] > a[2]) (e - a[2]) / (b[2] - a[2]) else 0f
            return floatArrayOf(a[0] + (b[0] - a[0]) * f, a[1] + (b[1] - a[1]) * f)
        }
        return floatArrayOf(pts[pts.size - 1][0], pts[pts.size - 1][1])
    }

    override fun playButtons() { add(Button("wait", 310f, 200f, 84f, 34f, line("wait")?.fr ?: "Pardon.", Style.PRIMARY) { aside() }).also { it.size = 11f } }

    private var asideT = 0f
    private fun aside() { g.say(line("wait")); asideT = 3.2f }

    override fun touchDown(x: Float, y: Float) { touching = true; fx = x; fy = y }
    override fun touchMove(x: Float, y: Float) { fx = x; fy = y }
    override fun touchUp(x: Float, y: Float) { touching = false }

    /** She walks towards the finger, but only along the path and only a little way ahead. */
    private fun wanted(): Float {
        if (!touching) return s
        var best = s
        var bd = 1e9f
        var d = s - 46f
        while (d <= s + 70f) {
            if (d in 0f..len) { val q = at(d); val e = (q[0] - fx) * (q[0] - fx) + (q[1] - fy) * (q[1] - fy); if (e < bd - 0.01f) { bd = e; best = d } }
            d += 2f
        }
        return if (bd < 45f * 45f) best else s
    }

    override fun play(dt: Float) {
        if (ending) return
        if (asideT > 0f) asideT -= dt
        if (bumpT > 0f) bumpT -= dt
        for (w in walkers) {
            val d = w.s - s
            val stop = Math.abs(d) < 20f && asideT <= 0f
            if (!stop) {
                w.s += w.dir * dt * 20f
                if (w.s < w.from) { w.s = w.from; w.dir = 1f }
                if (w.s > w.to) { w.s = w.to; w.dir = -1f }
            }
        }
        val g0 = wanted()
        var ns = s + (g0 - s).coerceIn(-dt * 52f, dt * 52f)
        for (w in walkers) if (asideT <= 0f) {
            val ahead = w.s - s
            if (Math.abs(w.s - ns) < 17f && Math.abs(w.s - ns) < Math.abs(ahead) + 0.01f && ns != s) {
                ns = s
                if (bumpT <= 0f) { bumpT = 4f; misses++; line("meet")?.let { g.say(it); showToast(it.fr) } }
            }
        }
        s = ns
        for (f in finds) if (!f.got && Math.abs(f.s - s) < 7f) { f.got = true; g.audio.sfx("ok"); open(f.line, null, null) }
        if (s > len - 4f) {
            ending = true
            g.audio.sfx("ok")
            after(0.5f) { win(line("done"), j.strOrNull("doneNarr")) }
        }
    }

    override fun drawGame(p: Painter) {
        p.fillRect(0f, 0f, Game.W, Game.H, 0xFF5A5448.toInt())
        for (k in 0 until 14) for (m in 0 until 9) if ((k + m) % 2 == 0) p.fillRect(k * 30f, m * 28f, 30f, 28f, 0xFF625C50.toInt())
        // coloured light from the window
        for ((i, c) in intArrayOf(0x222F5FC8, 0x22D9534F, 0x222F5FC8, 0x22F2C14E).withIndex()) p.fillPoly(floatArrayOf(300f + i * 24f, 0f, 324f + i * 24f, 0f, 214f + i * 30f, 240f, 176f + i * 30f, 240f), c)
        p.fillOval(cx - 112f, cy - 112f, 224f, 224f, 0xFF3E3A32.toInt())
        for (i in 1 until pts.size) p.line(pts[i - 1][0], pts[i - 1][1], pts[i][0], pts[i][1], 13f, 0xFFD8CBA8.toInt())
        for (q in pts) p.fillOval(q[0] - 6.5f, q[1] - 6.5f, 13f, 13f, 0xFFD8CBA8.toInt())
        // where she has been
        var d = 6f
        while (d < s - 6f) { val q = at(d); p.fillOval(q[0] - 1.2f, q[1] - 1.2f, 2.4f, 2.4f, 0xFFA8925E.toInt()); d += 12f }
        p.fillOval(cx - 11f, cy - 11f, 22f, 22f, 0xFFD9534F.toInt())
        p.fillOval(cx - 7f, cy - 7f, 14f, 14f, 0xFFF2C14E.toInt())
        for (f in finds) if (!f.got) { val q = at(f.s); val b = Math.sin(t * 4.0).toFloat(); Icons.draw(p, f.icon, q[0] - 8f, q[1] - 10f + b, 16f) }
        for (w in walkers) {
            val q = at(w.s)
            val side = if (asideT > 0f && Math.abs(w.s - s) < 26f) 7f else 0f
            p.image(Looks.img(g, w.look, 1 + (t * 3f).toInt() % 2), q[0] - 7f + side, q[1] - 14f, 14f, 17.5f, false, 1f)
        }
        val h = at(s)
        val near = walkers.any { Math.abs(it.s - s) < 26f }
        val off = if (asideT > 0f && near) -6f else 0f
        val mv = touching && Math.abs(wanted() - s) > 1.5f
        val q2 = at(Math.min(len, s + 4f))
        val up = q2[1] < h[1] - 2.4f
        p.image(Looks.hero(g, if (up) 1 else 0, if (mv) 1 + (t * 5f).toInt() % 2 else 0), h[0] - 8f + off, h[1] - 16f, 16f, 20f, false, 1f)
        if (!touching) { val n = at(Math.min(len, s + 20f)); p.fillOval(n[0] - 3f, n[1] - 3f, 6f, 6f, C.alpha(C.MUSTARD, 0.5f + 0.5f * Math.sin(t * 5.0).toFloat().let { Math.abs(it) })) }
        // what she has picked up
        for ((i, f) in finds.withIndex()) { p.fillRoundRect(318f, 40f + i * 44f, 68f, 38f, 5f, 0x55000000); if (f.got) Icons.draw(p, f.icon, 335f, 42f + i * 44f, 34f) else Text.line(p, "?", 352f, 59f + i * 44f, 18f, 0x88FFFFFF.toInt(), Font.DISPLAY, Align.CENTER) }
    }

    override fun stageName() = "way ${(s / len * 10f).toInt()} finds=${finds.count { it.got }}"
    override fun advice(): String? {
        if (paused() || ending) return null
        for (w in walkers) if (Math.abs(w.s - s) < 24f && asideT <= 0.5f) return if (touching) "up" else "tap:wait"
        val q = at(Math.min(len, s + 16f))
        return "hold:${q[0]},${q[1]}"
    }
}

// ======================================================================
// Unit 38: the bay of Mont-Saint-Michel at low tide. She keeps to the
// guide's footprints. The water behind her comes at a slow walk.
// ======================================================================

class TideScreen(g: Game, id: String, onExit: () -> Unit, onDone: () -> Unit) : PlayGame(g, id, onExit, onDone) {
    private class Soft(val x: Float, val y: Float, val r: Float)
    private class Post(val x: Float, val y: Float, val line: Line?)

    private val soft = ArrayList<Soft>()
    private val posts = ArrayList<Post>()
    private val pools = ArrayList<Soft>()
    private var hx = 40f
    private var hy = 130f
    private var gx = 40f
    private var gy = 130f
    private var walking = false
    private var pi = 0            // the next post she walks to
    private var safeX = 40f
    private var safeY = 130f
    private var guideX = 90f
    private var guideY = 130f
    private var water = -160f
    private var len = 1400f
    private var stuckT = 0f
    private var letters = ""
    private var lx = 0f
    private var ending = false

    override fun setup() {
        len = j.num("length", 1400f)
        for (q in j.list("soft")) soft.add(Soft(q.num("x"), q.num("y"), q.num("r", 24f)))
        for (q in j.list("pools")) pools.add(Soft(q.num("x"), q.num("y"), q.num("r", 24f)))
        for (q in j.list("posts")) posts.add(Post(q.num("x"), q.num("y"), lineOf(q["line"])))
        letters = Text.french(j.str("letters")); lx = j.num("lettersX", 800f)
        guideX = posts[0].x; guideY = posts[0].y
    }

    override fun start() { speak(posts[0].line); rebuild() }
    override fun playButtons() { if (said != null) voiceButtons(8f, 212f) }

    private fun cam() = (hx - 130f).coerceIn(0f, Math.max(0f, len - Game.W))

    override fun touchDown(x: Float, y: Float) { if (touchedSaid(x, y)) return; down = true; walking = true; aim(x, y) }
    // after a slip she stands still until the finger moves again
    override fun touchMove(x: Float, y: Float) { if (down && stuckT <= 0f) { walking = true; aim(x, y) } }
    override fun touchUp(x: Float, y: Float) { down = false; walking = false }
    private var down = false
    private var tx = 0f
    private var ty = 0f
    private fun aim(x: Float, y: Float) { tx = x; ty = y.coerceIn(74f, 200f) }

    override fun play(dt: Float) {
        if (ending) return
        // the guide walks ahead to the next post, never faster than she does
        val p0 = posts[Math.min(pi, posts.size - 1)]
        val gd = dist(guideX, guideY, p0.x, p0.y)
        if (gd > 1f) { val v = Math.min(gd, dt * 50f); guideX += (p0.x - guideX) / gd * v; guideY += (p0.y - guideY) / gd * v }
        // the sea is slower than she is, and it waits behind the last post she has reached
        val sea = if (pi == 0) -160f else Math.max(-160f, posts[pi - 1].x - 70f)
        val far = hx - 190f
        water += (Math.max(sea, far) - water).coerceIn(0f, dt * 34f)
        if (stuckT > 0f) {
            stuckT -= dt
            if (stuckT <= 0f) { hx = safeX; hy = safeY; walking = false }
            return
        }
        if (walking) {
            val wx = tx + cam()
            val d = dist(hx, hy, wx, ty)
            if (d > 3f) { val v = Math.min(d, dt * 54f); hx += (wx - hx) / d * v; hy += (ty - hy) / d * v; hx = hx.coerceIn(12f, len - 8f) }
        }
        for (q in soft) if (Math.abs(hx - q.x) < q.r && Math.abs(hy - q.y) < q.r * 0.5f) { stuckT = 1.4f; miss("stuck"); return }
        if (hx < water + 6f) { stuckT = 1.0f; miss("wet"); water = safeX - 120f; return }
        if (pi < posts.size && dist(hx, hy, posts[pi].x, posts[pi].y) < 22f) {
            safeX = posts[pi].x; safeY = posts[pi].y
            g.audio.sfx("ok")
            pi++
            if (pi >= posts.size) { ending = true; walking = false; after(0.5f) { win(line("done"), j.strOrNull("doneNarr")) } }
            else { speak(posts[pi].line); rebuild() }
        }
    }

    private fun dist(a: Float, b: Float, c: Float, d: Float) = Math.sqrt(((a - c) * (a - c) + (b - d) * (b - d)).toDouble()).toFloat()

    override fun drawGame(p: Painter) {
        toastY = 184f
        val c = cam()
        p.fillRect(0f, 0f, Game.W, 62f, 0xFFAFCBE0.toInt())
        p.fillRect(0f, 50f, Game.W, 14f, 0xFF7FA9C4.toInt())
        Icons.draw(p, "mont", 250f - c * 0.05f, -22f, 92f)
        p.fillRect(0f, 62f, Game.W, 178f, 0xFFE3D2A2.toInt())
        // ripples
        for (k in 0 until 40) { val x = ((k * 97) % 460) - (c % 460f); val xx = if (x < -30f) x + 460f else x; p.fillRect(xx, 70f + (k * 53) % 160, 26f, 1.1f, 0xFFCDB982.toInt()) }
        for (q in pools) { p.fillOval(q.x - c - q.r, q.y - q.r * 0.45f, q.r * 2f, q.r * 0.9f, 0xFF9CC4D8.toInt()); p.fillOval(q.x - c - q.r * 0.5f, q.y - q.r * 0.25f, q.r * 0.7f, 2f, C.WHITE) }
        for (q in soft) {
            p.fillOval(q.x - c - q.r, q.y - q.r * 0.5f, q.r * 2f, q.r, 0xFFB79F68.toInt())
            p.fillOval(q.x - c - q.r * 0.8f, q.y - q.r * 0.4f, q.r * 1.6f, q.r * 0.75f, 0xFFC9B47E.toInt())
            val gl = (Math.sin(t * 3.0 + q.x).toFloat() + 1f) / 2f
            for (k in 0 until 3) p.fillOval(q.x - c - q.r * 0.5f + k * q.r * 0.4f, q.y - q.r * 0.2f + (k % 2) * q.r * 0.2f, 5f, 2.4f, C.alpha(C.WHITE, 0.4f + 0.6f * gl))
        }
        // the message, written very large
        if (letters.isNotEmpty()) Text.line(p, letters, lx - c, 156f, 54f, 0xFFB79F68.toInt(), Font.DISPLAY)
        // the guide's footprints
        var ax = 40f
        var ay = 130f
        for ((i, q) in posts.withIndex()) {
            if (i > pi) break
            val ex = if (i == pi) guideX else q.x
            val ey = if (i == pi) guideY else q.y
            val d = dist(ax, ay, ex, ey)
            var k = 8f
            var n = 0
            while (k < d) { val fx = ax + (ex - ax) * k / d; val fy = ay + (ey - ay) * k / d + (if (n % 2 == 0) -2.5f else 2.5f); p.fillOval(fx - c - 3f, fy - 1.5f, 6f, 3f, 0xFFA88F58.toInt()); k += 13f; n++ }
            ax = q.x; ay = q.y
        }
        // the sea
        val wx = water - c
        if (wx > -30f) {
            p.fillRect(-10f, 62f, wx + 10f, 178f, 0xFF6FAED0.toInt())
            for (k in 0 until 10) { val yy = 62f + k * 18f; val o = Math.sin(t * 2.0 + k).toFloat() * 5f; p.fillOval(wx - 12f + o, yy, 24f, 20f, 0xFF6FAED0.toInt()); p.fillOval(wx + 2f + o, yy + 5f, 10f, 9f, 0xCCFFFFFF.toInt()) }
        }
        for ((i, q) in posts.withIndex()) if (i <= pi) {
            val fx = q.x - c
            p.line(fx + 14f, q.y - 24f, fx + 14f, q.y + 2f, 1.6f, 0xFF7A5226.toInt())
            p.fillPoly(floatArrayOf(fx + 15f, q.y - 24f, fx + 27f, q.y - 20f, fx + 15f, q.y - 15f), if (i < pi) C.GREEN else C.MUSTARD)
        }
        val moving = pi < posts.size && dist(guideX, guideY, posts[Math.min(pi, posts.size - 1)].x, posts[Math.min(pi, posts.size - 1)].y) > 1.5f
        p.image(Looks.img(g, "bay_guide", if (moving) 1 + (t * 5f).toInt() % 2 else 0), guideX - c - 9f + 4f, guideY - 20f, 18f, 22.5f, false, 1f)
        val sink = if (stuckT > 0f) 6f else 0f
        val mv = walking && stuckT <= 0f
        val img = Looks.heroSide(g, if (mv) (t * 6f).toInt() % 2 else 0)
        p.pushClip(0f, 0f, Game.W, hy + 3f)
        p.image(img, hx - c - 9f, hy - 19f + sink, 18f, 22.5f, walking && tx + c < hx, 1f)
        p.popClip()
        if (said != null) drawSaid(p, 60f, 26f, 280f, 34f, false)
        p.fillRoundRect(150f, 226f, 240f, 5f, 2.5f, 0x55000000)
        p.fillOval(146f + 236f * (hx / len), 222f, 12f, 12f, C.MUSTARD)
    }

    override fun stageName() = "post ${pi + 1} stuck=${stuckT > 0f}"
    override fun advice(): String? {
        if (paused() || ending || stuckT > 0f || pi >= posts.size) return null
        return "hold:${(posts[pi].x - cam()).coerceIn(6f, 394f)},${posts[pi].y}"
    }
    override fun mistake(): String? {
        if (paused() || ending || stuckT > 0f || misses > 0) return null
        val q = soft.firstOrNull { it.x > hx - 20f && it.x - hx < 120f } ?: return null
        return "hold:${q.x - cam()},${q.y}"
    }

    /** Straight walks from post to post must stay off the soft sand. */
    fun solvable(): String? {
        var ax = 40f; var ay = 130f
        for ((i, q) in posts.withIndex()) {
            for (k in 0..40) { val x = ax + (q.x - ax) * k / 40f; val y = ay + (q.y - ay) * k / 40f; for (z in soft) if (Math.abs(x - z.x) < z.r + 2f && Math.abs(y - z.y) < z.r * 0.5f + 2f) return "the walk to post ${i + 1} crosses soft sand at ${z.x}" }
            ax = q.x; ay = q.y
        }
        return null
    }
}
