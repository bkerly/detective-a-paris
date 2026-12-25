package detective.core

/**
 * The small games of chapter 4: carrying the tree (unit 25), the post round
 * (26), the men in red (27), the Christmas market (28), the ink on the ice
 * (29), the roofs (30), giving things back (31) and the cake of kings (32).
 * The chapter 5 games are in Games5. No clock, no lives, nothing lost.
 */

/** A small game that can tell the scripted playthrough what to do next, and that shares a speech bubble and a direction pad. */
abstract class PlayGame(g: Game, id: String, onExit: () -> Unit, onDone: () -> Unit) : MiniGame(g, id, onExit, onDone) {
    var misses = 0; protected set

    /**
     * The next right thing to do: "tap:<button id>", "touch:<x>,<y>" (a finger down
     * and up), "hold:<x>,<y>" (a finger that stays down), "up", or null to wait.
     */
    abstract fun advice(): String?
    /** One wrong thing to try, or null if there is none to try right now. */
    open fun mistake(): String? = null
    /** Where she is in the game, for the name of a picture. */
    abstract fun stageName(): String
    override fun describe() = "${javaClass.simpleName} ${stageName()} misses=$misses tip=$tip advice=${if (tip || dialogShowing()) "-" else advice()}"

    // ---- a speech bubble that shows help when she taps it ----
    protected var said: Line? = null
    private var help = false
    private val box = FloatArray(4)

    protected fun speak(ln: Line?): Float { said = ln; help = false; return g.say(ln) }

    protected fun drawSaid(p: Painter, x: Float, y: Float, w: Float, h: Float, tail: Boolean = true) {
        val ln = said ?: return
        box[0] = x; box[1] = y; box[2] = w; box[3] = h
        if (tail) Draw.bubble(p, x, y, w, h, y + h * 0.5f) else { Draw.card(p, x, y, w, h); p.strokeRoundRect(x, y, w, h, 8f, 1f, C.INK) }
        val en = if (ln.en.isNotEmpty()) ln.en else ln.gloss.joinToString(", ")
        val room = if (en.isNotEmpty()) 11f else 0f
        var fs = 12f
        val fr = g.fill(ln.fr)
        while (fs > 8f && Text.height(p, fr, w - 14f, fs, Font.BOLD, 1.18f) > h - 6f - room) fs -= 0.5f
        val th = Text.height(p, fr, w - 14f, fs, Font.BOLD, 1.18f)
        Text.block(p, fr, x + 7f, y + 3f + (h - 6f - room - th) / 2f, w - 14f, fs, C.INK, Font.BOLD, Align.LEFT, 1.18f)
        if (en.isNotEmpty()) {
            val s = if (help) en else "tap here for help"
            var hs = 8.5f
            while (hs > 6.5f && p.textWidth(s, hs, Font.TEXT) > w - 14f) hs -= 0.25f
            Text.line(p, s, x + 7f, y + h - 8f, hs, if (help) C.INK2 else C.GREY, Font.TEXT)
        }
    }

    /** True if the finger landed on the bubble. */
    protected fun touchedSaid(x: Float, y: Float): Boolean {
        if (said == null || box[2] == 0f) return false
        if (x < box[0] || x > box[0] + box[2] || y < box[1] || y > box[1] + box[3]) return false
        help = !help
        return true
    }

    protected fun voiceButtons(x: Float, y: Float) {
        val ln = said ?: return
        add(Button("again", x, y, 58f, 22f, "Again", Style.DARK) { g.say(ln) }).also { it.icon = "speaker"; it.size = 10f }
        add(Button("slow", x + 62f, y, 54f, 22f, "Slow", Style.DARK) { g.say(ln, true) }).also { it.icon = "slow"; it.size = 10f }
    }

    protected fun miss(key: String = "wrong", loud: Boolean = true) {
        misses++
        g.audio.sfx("no")
        val ln = line(key) ?: return
        if (loud) g.say(ln)
        showToast(ln.fr)
    }

    // ---- four arrows to hold down ----
    protected var padX = 6f
    protected var padY = 207f
    protected val padDirs = intArrayOf(3, 0, 2, 1)   // left, up, down, right
    protected var held = -1

    protected fun drawPad(p: Painter) {
        val names = arrayOf("left", "up", "down", "right")
        for (i in 0 until 4) {
            val x = padX + i * 33f
            val on = held == padDirs[i]
            p.fillRoundRect(x, padY, 30f, 28f, 6f, if (on) C.MUSTARD_D else C.MUSTARD)
            p.strokeRoundRect(x, padY, 30f, 28f, 6f, 1f, C.INK)
            Draw.arrow(p, x + 15f, padY + 14f, 16f, names[i], C.INK)
        }
    }

    protected fun padAt(x: Float, y: Float): Int {
        if (y < padY - 3f || y > padY + 32f) return -1
        for (i in 0 until 4) if (x >= padX + i * 33f - 1f && x < padX + i * 33f + 32f) return padDirs[i]
        return -1
    }

    protected fun padTouch(dir: Int): String {
        for (i in 0 until 4) if (padDirs[i] == dir) return "touch:${padX + i * 33f + 15f},${padY + 14f}"
        return "touch:0,0"
    }

    companion object {
        /** 0 up, 1 right, 2 down, 3 left */
        val DX = intArrayOf(0, 1, 0, -1)
        val DY = intArrayOf(-1, 0, 1, 0)
        fun dirName(d: Int) = arrayOf("up", "right", "down", "left")[d]
    }
}

/** Draws a map of 16-pixel tiles. */
internal object TileMap {
    fun draw(g: Game, p: Painter, set: Tileset, rows: List<String>, ox: Float, oy: Float, size: Float) {
        val floor = g.art.get(set.floor)
        for (y in rows.indices) for (x in rows[y].indices) {
            val c = rows[y][x]
            if (c == ' ') continue
            val def = set.defs[c]
            val px = ox + x * size
            val py = oy + y * size
            if (def == null || def.under) p.image(floor, px, py, size + 0.3f, size + 0.3f, false, 1f)
            if (def != null) p.image(g.art.get(def.img), px, py, size + 0.3f, size + 0.3f, false, 1f)
        }
    }
}

// ======================================================================
// Unit 25: carrying the tree. She and the tree take two squares, and they
// need room to turn.
// ======================================================================

class TreeScreen(g: Game, id: String, onExit: () -> Unit, onDone: () -> Unit) : PlayGame(g, id, onExit, onDone) {
    private class Person(val x: Int, val y: Int, val tx: Int, val ty: Int, val look: String) { var gone = false; var ax = x.toFloat(); var ay = y.toFloat() }

    private lateinit var set: Tileset
    private lateinit var rows: List<String>
    private val people = ArrayList<Person>()
    private var px = 0
    private var py = 0
    private var dir = 1
    private var ax = 0f
    private var ay = 0f
    private var ang = 0f
    private var gx = 0
    private var gy = 0
    private var ox = 0f
    private val oy = 27f
    private val cell = 16f
    private var wait = 0f
    private var steps = 0
    private var arrived = false
    private var noted = 0f

    override fun setup() {
        rows = j.strings("map")
        set = g.tilesets[j.str("tileset", "street")] ?: throw IllegalArgumentException("no tile set ${j.str("tileset")}")
        for (q in j.list("people")) {
            val t = q.list("to")
            people.add(Person(q.int("x"), q.int("y"), t[0].asInt(), t[1].asInt(), q.str("look")))
        }
        val s = j.list("start")
        px = s[0].asInt(); py = s[1].asInt(); dir = s[2].asInt()
        val e = j.list("goal")
        gx = e[0].asInt(); gy = e[1].asInt()
        ax = px.toFloat(); ay = py.toFloat(); ang = dir * 90f
        ox = (Game.W - rows[0].length * cell) / 2f
    }

    override fun playButtons() {
        add(Button("turn", 216f, 207f, 84f, 28f, "Tourner", Style.PRIMARY) { turn() }).icon = "rotate"
        val pr = line("pardon")
        if (pr != null) add(Button("pardon", 306f, 207f, 88f, 28f, pr.fr, Style.GOOD) { pardon() }).icon = "talk"
    }

    private fun wall(x: Int, y: Int, folk: Boolean = true): Boolean {
        if (y < 0 || y >= rows.size || x < 0 || x >= rows[y].length) return true
        val c = rows[y][x]
        if (c == ' ') return true
        if (set.defs[c]?.solid == true) return true
        if (folk) for (q in people) if (!q.gone && q.x == x && q.y == y) return true
        return false
    }

    private fun free(x: Int, y: Int, d: Int, folk: Boolean = true) = !wall(x, y, folk) && !wall(x + DX[d], y + DY[d], folk)

    private fun canTurn(x: Int, y: Int, d: Int, nd: Int, folk: Boolean = true) =
        !wall(x + DX[nd], y + DY[nd], folk) && !wall(x + DX[d] + DX[nd], y + DY[d] + DY[nd], folk)

    private fun stepTo(d: Int): Boolean {
        val nx = px + DX[d]
        val ny = py + DY[d]
        if (!free(nx, ny, dir)) {
            if (noted <= 0f) { noted = 1.6f; miss("noroom") }
            return false
        }
        px = nx; py = ny; steps++
        val hx = px + DX[dir]
        val hy = py + DY[dir]
        if (!arrived && ((px == gx && py == gy) || (hx == gx && hy == gy))) {
            arrived = true
            held = -1
            after(0.5f) { win(line("done"), j.strOrNull("doneNarr")) }
        }
        return true
    }

    private fun turn() {
        if (arrived) return
        val a = (dir + 1) % 4
        val b = (dir + 3) % 4
        when {
            canTurn(px, py, dir, a) -> { dir = a; ang += 90f; g.audio.sfx("ok") }
            canTurn(px, py, dir, b) -> { dir = b; ang -= 90f; g.audio.sfx("ok") }
            else -> miss("noroom")
        }
    }

    private fun near(q: Person): Boolean {
        val hx = px + DX[dir]
        val hy = py + DY[dir]
        return Math.min(Math.abs(q.x - px) + Math.abs(q.y - py), Math.abs(q.x - hx) + Math.abs(q.y - hy)) <= 3
    }

    private fun pardon() {
        g.say(line("pardon"))
        var any = false
        for (q in people) if (!q.gone && near(q) && !((q.tx == px && q.ty == py) || (q.tx == px + DX[dir] && q.ty == py + DY[dir]))) { q.gone = true; any = true }
        if (any) after(0.9f) { line("okay")?.let { g.say(it); showToast(it.fr) } }
    }

    override fun touchDown(x: Float, y: Float) {
        val pad = padAt(x, y)
        if (pad >= 0) held = pad else if (y > oy && y < oy + rows.size * cell) held = towards(x, y)
        if (held >= 0) { wait = 0.28f; stepTo(held) }
    }

    private fun towards(x: Float, y: Float): Int {
        val dx = x - (ox + (px + 0.5f) * cell)
        val dy = y - (oy + (py + 0.5f) * cell)
        if (Math.abs(dx) < 8f && Math.abs(dy) < 8f) return -1
        return if (Math.abs(dx) > Math.abs(dy)) (if (dx > 0) 1 else 3) else (if (dy > 0) 2 else 0)
    }

    override fun touchMove(x: Float, y: Float) { if (held >= 0) { val pad = padAt(x, y); if (pad >= 0) held = pad } }
    override fun touchUp(x: Float, y: Float) { held = -1 }
    override fun keys(dx: Int, dy: Int) { held = if (dx > 0) 1 else if (dx < 0) 3 else if (dy > 0) 2 else if (dy < 0) 0 else -1 }

    override fun play(dt: Float) {
        if (noted > 0f) noted -= dt
        if (held >= 0 && !arrived) { wait -= dt; if (wait <= 0f) { wait += 0.28f; if (!stepTo(held)) held = -1 } }
        val v = dt * 3.7f
        ax += (px - ax).coerceIn(-v, v); ay += (py - ay).coerceIn(-v, v)
        val target = ang.let { dir * 90f }
        var diff = (target - shown) % 360f
        if (diff > 180f) diff -= 360f
        if (diff < -180f) diff += 360f
        shown += diff.coerceIn(-dt * 360f, dt * 360f)
        for (q in people) if (q.gone) { val w = dt * 3f; q.ax += (q.tx - q.ax).coerceIn(-w, w); q.ay += (q.ty - q.ay).coerceIn(-w, w) }
    }

    private var shown = 0f
    override fun start() { shown = dir * 90f }

    override fun drawGame(p: Painter) {
        toastY = 182f
        p.fillRect(0f, 0f, Game.W, Game.H, set.void)
        TileMap.draw(g, p, set, rows, ox, oy, cell)
        for (s in j.list("signs")) {
            val f = s.str("text")
            val w = p.textWidth(f, 7f, Font.BOLD) + 8f
            val sx = ox + s.num("x") * cell
            val sy = oy + s.num("y") * cell
            p.fillRoundRect(sx, sy, w, 11f, 2f, C.INK)
            Text.line(p, f, sx + 4f, sy + 5.5f, 7f, C.WHITE, Font.BOLD)
        }
        // the way in
        val bob = Math.sin(t * 4.0).toFloat() * 2f
        Draw.arrow(p, ox + (gx + 0.5f) * cell, oy + (gy + 0.4f) * cell + bob, 13f, j.str("arrow", "up"), C.MUSTARD)
        for (q in people) {
            val img = Looks.img(g, q.look, if (q.gone && (q.ax != q.tx.toFloat() || q.ay != q.ty.toFloat())) 1 + (t * 5f).toInt() % 2 else 0)
            p.image(img, ox + q.ax * cell, oy + q.ay * cell - 6f, 16f, 20f, false, 1f)
        }
        // the tree lies ahead of her; she holds the trunk
        val hx = ox + (ax + 0.5f) * cell
        val hy = oy + (ay + 0.5f) * cell
        val rad = Math.toRadians((shown - 90f).toDouble())
        val ux = Math.cos(rad).toFloat()
        val uy = Math.sin(rad).toFloat()
        val moving = Math.abs(ax - px) + Math.abs(ay - py) > 0.01f
        val fr = if (moving) 1 + (t * 6f).toInt() % 2 else 0
        val hero = if (dir == 1 || dir == 3) Looks.heroSide(g, fr % 2) else Looks.hero(g, if (dir == 0) 1 else 0, fr)
        if (dir == 0) tree(p, hx, hy, ux, uy)
        p.image(hero, hx - 8f, hy - 13f, 16f, 20f, dir == 3, 1f)
        if (dir != 0) tree(p, hx, hy, ux, uy)
        p.fillRect(0f, 204f, Game.W, 36f, C.alpha(C.NIGHT, 0.75f))
        drawPad(p)
    }

    private fun tree(p: Painter, x: Float, y: Float, ux: Float, uy: Float) {
        fun pt(a: Float, b: Float) = floatArrayOf(x + ux * a - uy * b, y + uy * a + ux * b)
        val s0 = pt(3f, 0f); val s1 = pt(9f, 0f)
        p.line(s0[0], s0[1], s1[0], s1[1], 3f, 0xFF7A5226.toInt())
        for (k in 0 until 3) {
            val b0 = 8f + k * 4.2f
            val w = 7f - k * 1.7f
            val a = pt(b0, -w); val b = pt(b0, w); val c = pt(b0 + 8f - k * 0.6f, 0f)
            p.fillPoly(floatArrayOf(a[0], a[1], b[0], b[1], c[0], c[1]), if (k % 2 == 0) 0xFF2F6B4A.toInt() else 0xFF3F8A60.toInt())
        }
        // two loops of net round it
        for (k in 0 until 2) { val a = pt(11f + k * 5f, -4.5f + k * 1.5f); val b = pt(11f + k * 5f, 4.5f - k * 1.5f); p.line(a[0], a[1], b[0], b[1], 0.8f, 0xCCFFFFFF.toInt()) }
    }

    override fun stageName() = "at $px,$py facing ${dirName(dir)}"

    override fun advice(): String? {
        if (arrived || paused()) return null
        if (held >= 0) return "up"
        return plan(true) ?: plan(false)
    }

    /** Shortest way in moves and turns. With [folk] false, people count as open floor, and she asks them to move. */
    private fun plan(folk: Boolean): String? {
        val w = rows.maxOf { it.length }
        val h = rows.size
        fun key(x: Int, y: Int, d: Int) = (y * w + x) * 4 + d
        val prev = IntArray(w * h * 4) { -2 }
        val act = IntArray(w * h * 4)
        val q = java.util.ArrayDeque<Int>()
        val s = key(px, py, dir)
        prev[s] = -1
        q.add(s)
        var end = -1
        while (q.isNotEmpty()) {
            val cur = q.poll()
            val d = cur % 4
            val x = (cur / 4) % w
            val y = (cur / 4) / w
            if ((x == gx && y == gy) || (x + DX[d] == gx && y + DY[d] == gy)) { end = cur; break }
            for (a in 0 until 5) {
                val nx: Int; val ny: Int; val nd: Int
                if (a < 4) {
                    nx = x + DX[a]; ny = y + DY[a]; nd = d
                    if (!free(nx, ny, nd, folk)) continue
                } else {
                    nx = x; ny = y
                    nd = if (canTurn(x, y, d, (d + 1) % 4, folk)) (d + 1) % 4 else if (canTurn(x, y, d, (d + 3) % 4, folk)) (d + 3) % 4 else continue
                }
                val k = key(nx, ny, nd)
                if (prev[k] != -2) continue
                prev[k] = cur; act[k] = a; q.add(k)
            }
        }
        if (end < 0) return null
        var c = end
        var first = -1
        while (prev[c] != -1) { first = act[c]; c = prev[c] }
        if (first < 0) return null
        if (!folk) {
            val blocked = if (first < 4) !free(px + DX[first], py + DY[first], dir) else !(canTurn(px, py, dir, (dir + 1) % 4) || canTurn(px, py, dir, (dir + 3) % 4))
            if (blocked) return "tap:pardon"
        }
        return if (first < 4) padTouch(first) else "tap:turn"
    }

    fun solvable(): Boolean { return plan(false) != null }

    override fun mistake(): String? {
        for (d in 0 until 4) if (!free(px + DX[d], py + DY[d], dir)) return padTouch(d)
        return null
    }
}

// ======================================================================
// Unit 26: the post round. She reads each address: the street, the number,
// the floor.
// ======================================================================

class PostScreen(g: Game, id: String, onExit: () -> Unit, onDone: () -> Unit) : PlayGame(g, id, onExit, onDone) {
    private class Letter(
        val to: List<String>, val street: String, val streets: List<String>, val no: Int, val nos: List<Int>, val floor: Int,
        val read: Line?, val floorLine: Line?, val thanks: Line?, val face: FaceSpec, val stamp: Int
    )

    private val letters = ArrayList<Letter>()
    private var li = 0
    private var part = 0          // 0 street, 1 number, 2 floor, 3 thanks
    private var walkT = 0f

    override fun setup() {
        for (l in j.list("letters")) letters.add(Letter(
            l.strings("to").map { Text.french(it) }, l.str("street"), l.strings("streets"), l.int("no"), l.list("nos").map { it.asInt() }, l.int("floor"),
            lineOf(l["read"]), lineOf(l["floorLine"]), lineOf(l["thanks"]), FaceSpec.from(l["face"]), Art.parseColor(l.str("stamp", "d9534f"))))
    }

    override fun start() { open1() }

    private fun open1() { clearToast(); part = 0; speak(letters[li].read); rebuild() }

    override fun playButtons() {
        val l = letters.getOrNull(li) ?: return
        when (part) {
            0 -> for ((i, s) in l.streets.withIndex()) {
                val b = add(Button("street:$i", 196f, 50f + i * 45f, 196f, 38f, "", Style.PLAIN) { if (s == l.street) next() else wrong("street:$i") })
                b.tag = i
            }
            1 -> { val n = l.nos.size; val w = 200f / n; for ((i, no) in l.nos.withIndex()) add(Button("no:$no", 194f + i * w, 108f, w - 6f, 84f, "", Style.PLAIN) { if (no == l.no) next() else wrong("no:$no") }).tag = i }
            2 -> for (f in 0..4) add(Button("floor:$f", 214f, 182f - f * 33f, 160f, 30f, "", Style.PLAIN) { if (f == l.floor) next() else wrong("floor:$f") })
        }
        voiceButtons(20f, 206f)
    }

    private fun wrong(id: String) { button(id)?.shake = 1f; miss() }

    private fun next() {
        g.audio.sfx("ok")
        part++
        val l = letters[li]
        if (part == 2 && l.floorLine != null) speak(l.floorLine)
        if (part == 3) {
            g.audio.sfx("stamp")
            val d0 = speak(l.thanks)
            rebuild()
            after(d0 + 0.8f) {
                li++
                if (li >= letters.size) { li = letters.size - 1; win(line("done"), j.strOrNull("doneNarr")) } else open1()
            }
            return
        }
        walkT = 0.5f
        rebuild()
    }

    override fun play(dt: Float) { if (walkT > 0f) walkT -= dt }
    override fun touchDown(x: Float, y: Float) { touchedSaid(x, y) }
    override fun drawsOwn(b: Button) = b.id.startsWith("street:") || b.id.startsWith("no:") || b.id.startsWith("floor:")

    override fun drawGame(p: Painter) {
        p.fillRect(0f, 0f, Game.W, Game.H, 0xFFBFD3E6.toInt())
        p.fillRect(0f, 192f, Game.W, 48f, 0xFFDBE6F2.toInt())
        for (k in 0 until 26) { val sx = (k * 61 + (t * (8f + k % 5)).toInt()) % 400; val sy = ((k * 37 + t * (14f + k % 4 * 3f)) % 200f); p.fillOval(sx.toFloat(), sy, 2.4f, 2.4f, 0xCCFFFFFF.toInt()) }
        val l = letters[li]
        // the envelope
        Draw.card(p, 10f, 34f, 172f, 100f, 0xFFFBF1DC.toInt(), 4f)
        p.strokeRoundRect(10f, 34f, 172f, 100f, 4f, 1f, C.INK2)
        p.fillRect(150f, 41f, 24f, 28f, C.WHITE); p.fillRect(152f, 43f, 20f, 24f, l.stamp)
        Icons.draw(p, "star", 154f, 47f, 16f, C.WHITE)
        for ((i, s) in l.to.withIndex()) Text.line(p, s, 22f, 72f + i * 17f, 13.5f, C.INK, Font.HAND)
        Text.line(p, "${li + 1} / ${letters.size}", 22f, 44f, 9f, C.GREY, Font.BOLD)
        drawSaid(p, 10f, 142f, 172f, 58f, false)
        when (part) {
            0 -> {
                Text.line(p, "Which street?", 294f, 38f, 11f, C.INK, Font.BOLD, Align.CENTER)
                for (b in buttons) if (b.id.startsWith("street:")) {
                    val dx = if (b.shake > 0f) (Math.sin(b.shake * 40.0) * 3.0).toFloat() else 0f
                    p.fillRoundRect(b.x + dx, b.y, b.w, b.h, 4f, 0xFF1F5A3A.toInt())
                    p.fillRoundRect(b.x + 2.5f + dx, b.y + 2.5f, b.w - 5f, b.h - 5f, 3f, 0xFF1D3F8C.toInt())
                    p.strokeRoundRect(b.x + 4.5f + dx, b.y + 4.5f, b.w - 9f, b.h - 9f, 2f, 0.8f, 0xAAFFFFFF.toInt())
                    var fs = 14f
                    val s = Text.french(l.streets[b.tag])
                    while (fs > 9f && p.textWidth(s, fs, Font.BOLD) > b.w - 20f) fs -= 0.5f
                    Text.line(p, s, b.x + b.w / 2f + dx, b.y + b.h / 2f, fs, C.WHITE, Font.BOLD, Align.CENTER)
                }
            }
            1 -> {
                p.fillRect(190f, 66f, 210f, 126f, 0xFFE9DDC4.toInt())
                p.fillRect(190f, 58f, 210f, 9f, 0xFF66758C.toInt())
                Text.line(p, "Which number?", 294f, 80f, 11f, C.INK, Font.BOLD, Align.CENTER)
                val cs = intArrayOf(0xFF27774C.toInt(), 0xFFA83A37.toInt(), 0xFF3F6DB5.toInt(), 0xFF7A5226.toInt(), 0xFF7C3F8C.toInt())
                for (b in buttons) if (b.id.startsWith("no:")) {
                    val dx = if (b.shake > 0f) (Math.sin(b.shake * 40.0) * 3.0).toFloat() else 0f
                    p.fillRoundRect(b.x + dx, b.y + 18f, b.w, b.h - 18f, 4f, cs[b.tag % 5])
                    p.fillRoundRect(b.x + 6f + dx, b.y + 26f, b.w - 12f, 22f, 2f, C.alpha(C.WHITE, 0.25f))
                    p.fillOval(b.x + b.w - 11f + dx, b.y + 58f, 5f, 5f, C.MUSTARD)
                    p.fillRoundRect(b.x + b.w / 2f - 14f + dx, b.y - 2f, 28f, 17f, 3f, 0xFF1D3F8C.toInt())
                    Text.line(p, b.id.substring(3), b.x + b.w / 2f + dx, b.y + 6.5f, 12f, C.WHITE, Font.BOLD, Align.CENTER)
                }
            }
            else -> {
                p.fillPoly(floatArrayOf(204f, 48f, 226f, 30f, 362f, 30f, 384f, 48f), 0xFF66758C.toInt())
                p.fillRect(206f, 48f, 176f, 166f, 0xFFE9DDC4.toInt())
                val names = arrayOf("rez-de-chaussée", "1er", "2e", "3e", "4e")
                for (f in 0..4) {
                    val y = 182f - f * 33f
                    val b = button("floor:$f")
                    val dx = if (b != null && b.shake > 0f) (Math.sin(b.shake * 40.0) * 3.0).toFloat() else 0f
                    val lit = part == 3 && f == l.floor
                    p.fillRect(206f, y + 31f, 176f, 1.4f, 0xFFC9BFA8.toInt())
                    for (k in 0 until 3) {
                        val wx = 256f + k * 40f + dx
                        if (f == 0 && k == 1) p.fillRoundRect(wx, y + 3f, 22f, 28f, 3f, 0xFF27774C.toInt())
                        else { p.fillRect(wx, y + 4f, 22f, 23f, if (lit) 0xFFFFE9A0.toInt() else 0xFF9FC4E0.toInt()); p.strokeRoundRect(wx, y + 4f, 22f, 23f, 1f, 1.4f, C.WHITE) }
                    }
                    if (f == 0) { Text.line(p, "rez-de-", 211f, y + 10f, 9f, C.INK, Font.BOLD); Text.line(p, "chaussée", 211f, y + 20f, 9f, C.INK, Font.BOLD) } else Text.line(p, names[f], 214f, y + 15f, 12f, C.INK, Font.BOLD)
                }
                if (part == 2) Text.line(p, "Which floor?", 294f, 40f, 10f, C.WHITE, Font.BOLD, Align.CENTER)
                else { val f = Faces.get("post$li", l.face, "smile"); val y = 182f - l.floor * 33f; p.image(f, 290f, y - 7f, 34f, 37f, false, 1f) }
            }
        }
    }

    override fun stageName() = "letter ${li + 1} part $part"
    override fun advice(): String? {
        if (paused() || part >= 3) return null
        val l = letters[li]
        return when (part) { 0 -> "tap:street:${l.streets.indexOf(l.street)}"; 1 -> "tap:no:${l.no}"; else -> "tap:floor:${l.floor}" }
    }
    override fun mistake(): String? { val l = letters[li]; return if (part == 0) "tap:street:${l.streets.indices.first { l.streets[it] != l.street }}" else null }
}

// ======================================================================
// Unit 27: the men in red. She taps the one with green gloves, then reads
// the floor sign.
// ======================================================================

class StoreScreen(g: Game, id: String, onExit: () -> Unit, onDone: () -> Unit) : PlayGame(g, id, onExit, onDone) {
    private class Man(val glove: Int, val scarf: Int, val boots: Int, val hat: Int, val right: Boolean) { var x = 0f; var v = 0f; var row = 0; var hop = 0f }
    private class Round(val clue: Line?, val men: List<Man>, val floor: Int, val floorLine: Line?)
    private class Floor(val fr: String, val sub: String, val icon: String)

    private val rounds = ArrayList<Round>()
    private val floors = ArrayList<Floor>()
    private var ri = 0
    private var looking = true
    private var climbing = false

    override fun setup() {
        for (f in j.list("floors")) floors.add(Floor(Text.french(f.str("name")), Text.french(f.str("sub")), f.str("icon")))
        for (r in j.list("rounds")) {
            val men = ArrayList<Man>()
            for (m in r.list("men")) men.add(Man(col(m, "gloves", "ffffff"), col(m, "scarf", ""), col(m, "boots", "1d2b53"), col(m, "hat", "d9534f"), m.bool("right")))
            for ((i, m) in men.withIndex()) {
                m.row = i % 2
                m.x = 40f + i * 330f / Math.max(1, men.size - 1)
                m.v = (16f + g.rng.next(14)) * (if (i % 3 == 1) -1f else 1f)
            }
            rounds.add(Round(lineOf(r["clue"]), men, r.int("floor"), lineOf(r["floorLine"])))
        }
    }

    private fun col(o: J, k: String, d: String): Int { val s = o.str(k, d); return if (s.isEmpty()) 0 else Art.parseColor(s) }

    override fun start() { ask() }
    private fun ask() { clearToast(); looking = true; climbing = false; speak(rounds[ri].clue); rebuild() }

    override fun playButtons() {
        if (climbing) return
        if (!looking) for (i in floors.indices) {
            val b = add(Button("floor:$i", 206f, 190f - i * 42f, 184f, 38f, floors[i].fr, if (i % 2 == 0) Style.PLAIN else Style.PLAIN) { pickFloor(i) })
            b.icon = floors[i].icon; b.iconSize = 32f; b.size = 11f; b.align = Align.LEFT
        }
        voiceButtons(12f, 212f)
    }

    override fun touchDown(x: Float, y: Float) {
        if (touchedSaid(x, y) || !looking || climbing) return
        val men = rounds[ri].men
        var hit: Man? = null
        for (m in men.sortedByDescending { it.row }) if (Math.abs(x - m.x) < 25f && y > foot(m) - 82f && y < foot(m) + 6f) { hit = m; break }
        val m = hit ?: return
        if (m.right) {
            g.audio.sfx("ok")
            looking = false
            speak(rounds[ri].floorLine)
            rebuild()
        } else { m.hop = 0.4f; miss() }
    }

    private fun foot(m: Man) = if (m.row == 0) 158f else 204f

    private fun pickFloor(i: Int) {
        if (climbing) return
        if (i != rounds[ri].floor) { button("floor:$i")?.shake = 1f; miss("wrongFloor"); return }
        g.audio.sfx("ok")
        climbing = true
        rebuild()
        after(1.0f) {
            ri++
            if (ri >= rounds.size) { ri = rounds.size - 1; win(line("done"), j.strOrNull("doneNarr")) } else ask()
        }
    }

    override fun play(dt: Float) {
        for (m in rounds[ri].men) {
            if (m.hop > 0f) m.hop -= dt
            if (!looking) continue
            m.x += m.v * dt
            if (m.x < 26f) { m.x = 26f; m.v = -m.v }
            if (m.x > 374f) { m.x = 374f; m.v = -m.v }
        }
    }

    override fun drawGame(p: Painter) {
        p.fillRect(0f, 0f, Game.W, Game.H, 0xFFF3E7D0.toInt())
        p.fillRect(0f, 128f, Game.W, 112f, 0xFFD9CDB4.toInt())
        for (k in 0 until 9) p.line(k * 60f - 40f, 240f, 60f + k * 35f, 128f, 0.8f, 0xFFC7B999.toInt())
        // garlands and shelves behind
        for (k in 0 until 5) { p.fillRoundRect(8f + k * 80f, 62f, 66f, 66f, 4f, 0xFFB98A55.toInt()); Icons.draw(p, floors[(k + ri) % floors.size].icon, 18f + k * 80f, 74f, 46f) }
        val cs = intArrayOf(C.RED, C.MUSTARD, C.GREEN, 0xFF3F6DB5.toInt())
        for (k in 0 until 40) { val x = k * 10.5f; p.fillOval(x, 54f + Math.sin(k * 0.8).toFloat() * 4f, 5f, 5f, cs[k % 4]) }
        val k = Icons.K(p, 0f, 0f, 1f)
        if (looking) for (m in rounds[ri].men.sortedBy { it.row }) {
            val f = foot(m) - (if (m.hop > 0f) Math.sin(m.hop / 0.4 * Math.PI).toFloat() * 8f else 0f) - Math.abs(Math.sin(t * 5.0 + m.x)).toFloat() * 1.4f
            p.fillOval(m.x - 18f, foot(m) - 4f, 36f, 8f, 0x33000000)
            Icons4.santa(k, m.x, f, 74f, m.glove, true, m.scarf, m.boots, m.hat)
        } else {
            // the moving stairs
            p.fillPoly(floatArrayOf(10f, 200f, 60f, 200f, 196f, 78f, 196f, 50f, 160f, 50f, 10f, 180f), 0xFF8A8FA0.toInt())
            for (i in 0 until 9) { val s = ((t * 14f) % 16f); val x = 24f + i * 16f + s; val y = 184f - (x - 24f) * 0.88f; p.fillRect(x, y, 14f, 2f, C.WHITE) }
            p.line(12f, 164f, 160f, 36f, 4f, C.INK)
            val c = if (climbing) Math.min(1f, 0.4f) else 0f
            Icons4.santa(k, 92f + c * 60f, 122f - c * 52f, 60f, Art.parseColor("3a9e6a"), true)
            p.image(Looks.hero(g, 1, if (climbing) 1 + (t * 5f).toInt() % 2 else 0), 34f + c * 60f, 140f - c * 50f, 26f, 32f, false, 1f)
        }
        drawSaid(p, 40f, 24f, 320f, 32f, false)
    }

    override fun stageName() = "round ${ri + 1} ${if (looking) "crowd" else if (climbing) "up" else "floor"}"
    override fun advice(): String? {
        if (paused() || climbing) return null
        if (!looking) return "tap:floor:${rounds[ri].floor}"
        val m = rounds[ri].men.first { it.right }
        // wait until nobody stands in front of him
        if (rounds[ri].men.any { it !== m && it.row > m.row && Math.abs(it.x - m.x) < 27f }) return null
        return "touch:${m.x},${foot(m) - 40f}"
    }
    override fun mistake(): String? {
        if (!looking) return null
        val m = rounds[ri].men.firstOrNull { !it.right && it.row == 1 } ?: return null
        return "touch:${m.x},${foot(m) - 40f}"
    }
}

// ======================================================================
// Unit 28: the Christmas market. A list, 60 euros, two arms.
// ======================================================================

class MarketScreen(g: Game, id: String, onExit: () -> Unit, onDone: () -> Unit) : PlayGame(g, id, onExit, onDone) {
    private class Good(val id: String, val icon: String, val price: Int, val label: String, val take: Line?)
    private class Stall(val name: String, val color: Int, val goods: List<Good>)
    private class Entry(val id: String, val fr: String)

    private val stalls = ArrayList<Stall>()
    private val list = ArrayList<Entry>()
    private var budget = 60
    private var money = 60
    private var most = 3
    private val arms = ArrayList<Good>()
    private val sledge = ArrayList<Good>()
    private var at = -1

    override fun setup() {
        budget = j.int("budget", 60); money = budget; most = j.int("arms", 3)
        for (e in j.list("list")) list.add(Entry(e.str("id"), Text.french(e.str("text"))))
        for (s in j.list("stalls")) {
            val gs = ArrayList<Good>()
            for (x in s.list("goods")) gs.add(Good(x.str("id"), x.str("icon"), x.int("price"), Text.french(x.str("text")), lineOf(x["take"])))
            stalls.add(Stall(Text.french(s.str("name")), Art.parseColor(s.str("color", "d9534f")), gs))
        }
    }

    private fun have(id: String) = arms.any { it.id == id } || sledge.any { it.id == id }

    override fun playButtons() {
        if (at < 0) {
            for (i in stalls.indices) add(Button("stall:$i", 8f + (i % 3) * 84f, 32f + (i / 3) * 66f, 78f, 60f, "", Style.PLAIN) { at = i; rebuild() }).tag = i
        } else {
            val gs = stalls[at].goods
            for ((i, x) in gs.withIndex()) add(Button("good:$i", 10f + i * 84f, 58f, 78f, 94f, "", Style.PLAIN) { buy(i) }).tag = i
            add(Button("leave", 180f, 32f, 76f, 22f, "Au revoir !", Style.DARK) { at = -1; rebuild() }).size = 9.5f
        }
        for ((i, x) in arms.withIndex()) add(Button("arm:$i", 12f + i * 32f, 180f, 29f, 29f, "", Style.PLAIN) { back(arms, i) }).also { it.icon = x.icon; it.iconSize = 24f }
        for ((i, x) in sledge.withIndex()) add(Button("on:$i", 124f + (i % 6) * 22f, 176f, 21f, 22f, "", Style.PLAIN) { back(sledge, i) }).also { it.icon = x.icon; it.iconSize = 17f }
        if (arms.isNotEmpty()) add(Button("sledge", 182f, 212f, 78f, 24f, "La luge", Style.PRIMARY) { unload() }).also { it.size = 11f; it.icon = "sledge" }
    }

    private fun buy(i: Int) {
        val x = stalls[at].goods[i]
        when {
            list.none { it.id == x.id } -> { button("good:$i")?.shake = 1f; miss("notList") }
            have(x.id) -> { button("good:$i")?.shake = 1f; miss("got") }
            arms.size >= most -> { button("good:$i")?.shake = 1f; miss("full") }
            x.price > money -> { button("good:$i")?.shake = 1f; miss("poor") }
            else -> { money -= x.price; arms.add(x); g.audio.sfx("ok"); g.say(x.take); rebuild() }
        }
    }

    private fun back(from: ArrayList<Good>, i: Int) {
        val x = from.removeAt(i)
        money += x.price
        g.audio.sfx("ok")
        line("back")?.let { g.say(it); showToast(it.fr) }
        rebuild()
    }

    private fun unload() {
        sledge.addAll(arms)
        arms.clear()
        g.audio.sfx("stamp")
        rebuild()
        if (sledge.size >= list.size) after(0.5f) { win(line("done"), j.strOrNull("doneNarr")) }
    }

    override fun play(dt: Float) {}
    override fun drawsOwn(b: Button) = b.id.startsWith("stall:") || b.id.startsWith("good:")

    override fun drawGame(p: Painter) {
        toastY = 152f
        p.fillRect(0f, 0f, Game.W, Game.H, 0xFF22305A.toInt())
        p.fillRect(0f, 24f, 266f, 216f, 0xFFEAF1F8.toInt())
        for (k in 0 until 24) { val sx = (k * 53 + (t * (6f + k % 5)).toInt()) % 262; val sy = 24f + ((k * 41 + t * (12f + k % 4 * 3f)) % 216f); p.fillOval(sx.toFloat(), sy, 2.4f, 2.4f, 0xFFC4D3E6.toInt()) }
        for (b in buttons) {
            val dx = if (b.shake > 0f) (Math.sin(b.shake * 40.0) * 3.0).toFloat() else 0f
            if (b.id.startsWith("stall:")) {
                val s = stalls[b.tag]
                p.fillRoundRect(b.x, b.y + 8f, b.w, b.h - 8f, 3f, 0xFFB07A3F.toInt())
                p.fillRect(b.x + 5f, b.y + 18f, b.w - 10f, 24f, 0xFF3D2714.toInt())
                for (k in 0 until 6) p.fillRect(b.x + k * b.w / 6f, b.y + 5f, b.w / 6f + 0.3f, 10f, if (k % 2 == 0) s.color else C.WHITE)
                p.fillRoundRect(b.x - 2f, b.y, b.w + 4f, 6f, 3f, C.WHITE)
                for ((k, x) in s.goods.withIndex()) Icons.draw(p, x.icon, b.x + 7f + k * 22f, b.y + 20f, 20f)
                var fs = 8.5f
                while (fs > 6f && p.textWidth(s.name, fs, Font.BOLD) > b.w - 6f) fs -= 0.25f
                Text.line(p, s.name, b.x + b.w / 2f, b.y + 51f, fs, C.WHITE, Font.BOLD, Align.CENTER)
            } else if (b.id.startsWith("good:")) {
                val x = stalls[at].goods[b.tag]
                Draw.card(p, b.x + dx, b.y, b.w, b.h, C.WHITE, 5f)
                p.strokeRoundRect(b.x + dx, b.y, b.w, b.h, 5f, 1f, C.GREY_L)
                Icons.draw(p, x.icon, b.x + 18f + dx, b.y + 4f, 42f)
                Text.block(p, x.label, b.x + 3f + dx, b.y + 48f, b.w - 6f, 9f, C.INK, Font.BOLD, Align.CENTER, 1.12f)
                p.fillRoundRect(b.x + 20f + dx, b.y + 74f, 38f, 16f, 4f, C.MUSTARD)
                Text.line(p, "${x.price} €", b.x + 39f + dx, b.y + 82f, 11f, C.INK, Font.BOLD, Align.CENTER)
            }
        }
        if (at >= 0) Text.line(p, stalls[at].name, 12f, 43f, 13f, C.INK, Font.DISPLAY)
        // what she carries, and the sledge
        p.fillRoundRect(6f, 172f, 108f, 64f, 5f, 0xFFC9D6E8.toInt())
        for (k in 0 until most) p.strokeRoundRect(12f + k * 32f, 180f, 29f, 29f, 5f, 1f, C.INK2)
        Text.line(p, "Dans les bras", 60f, 222f, 9f, C.INK, Font.BOLD, Align.CENTER)
        p.fillRoundRect(120f, 172f, 140f, 64f, 5f, 0xFFC9D6E8.toInt())
        p.fillRoundRect(124f, 199f, 132f, 6f, 2f, C.RED)
        p.line(126f, 209f, 178f, 209f, 2.5f, 0xFF7A5226.toInt())
        if (arms.isEmpty()) Text.line(p, "La luge", 220f, 222f, 9f, C.INK, Font.BOLD, Align.CENTER)
        // the list
        Draw.card(p, 270f, 32f, 124f, 158f, 0xFFFBF1DC.toInt(), 4f)
        Text.line(p, "La liste", 332f, 43f, 13f, C.INK, Font.HAND, Align.CENTER)
        for ((i, e) in list.withIndex()) {
            val y = 61f + i * 21.5f
            val got = have(e.id)
            p.strokeRoundRect(276f, y - 5f, 10f, 10f, 2f, 1f, C.INK2)
            if (got) Icons.draw(p, "check", 274f, y - 8f, 15f, C.GREEN)
            var fs = 11.5f
            while (fs > 8f && p.textWidth(e.fr, fs, Font.HAND) > 98f) fs -= 0.25f
            Text.line(p, e.fr, 291f, y, fs, if (got) C.GREY else C.INK, Font.HAND)
        }
        p.fillRoundRect(270f, 196f, 124f, 40f, 5f, if (money < 8 && sledge.size + arms.size < list.size) C.RED else C.GREEN)
        Text.line(p, "Il reste", 332f, 206f, 9f, C.WHITE, Font.BOLD, Align.CENTER)
        Text.line(p, "$money €", 332f, 222f, 18f, C.WHITE, Font.DISPLAY, Align.CENTER)
    }

    override fun stageName() = "stall=$at arms=${arms.size} sledge=${sledge.size} money=$money"

    private fun cheapest(id: String): IntArray? {
        var best: IntArray? = null
        for ((si, s) in stalls.withIndex()) for ((gi, x) in s.goods.withIndex()) if (x.id == id && (best == null || x.price < stalls[best[0]].goods[best[1]].price)) best = intArrayOf(si, gi)
        return best
    }
    fun cheapestTotal(): Int = list.sumBy2 { e -> cheapest(e.id)?.let { stalls[it[0]].goods[it[1]].price } ?: 999 }
    private inline fun <T> List<T>.sumBy2(f: (T) -> Int): Int { var n = 0; for (x in this) n += f(x); return n }

    override fun advice(): String? {
        if (paused()) return null
        val missing = list.filter { !have(it.id) }
        if (missing.isEmpty()) return if (arms.isNotEmpty()) "tap:sledge" else null
        if (arms.size >= most) return "tap:sledge"
        // buy where she stands if it is the cheapest; otherwise walk on
        if (at >= 0) {
            for (e in missing) { val c = cheapest(e.id) ?: continue; if (c[0] == at) return "tap:good:${c[1]}" }
            return "tap:leave"
        }
        val c = cheapest(missing[0].id) ?: return null
        return "tap:stall:${c[0]}"
    }
    override fun mistake(): String? {
        if (at < 0) return null
        for ((i, x) in stalls[at].goods.withIndex()) if (list.none { it.id == x.id }) return "tap:good:$i"
        return null
    }
}

// ======================================================================
// Unit 29: ink on the ice. The lamp makes drops of ink glow. On snow she
// takes one step; on ice she slides until something stops her.
// ======================================================================

class IceScreen(g: Game, id: String, onExit: () -> Unit, onDone: () -> Unit) : PlayGame(g, id, onExit, onDone) {
    private val maps = ArrayList<List<String>>()
    private var mi = 0
    private var x = 0
    private var y = 0
    private var sx = 0
    private var sy = 0
    private var ax = 0f
    private var ay = 0f
    private var tx = 0
    private var ty = 0
    private var moving = false
    private var slid = false
    private var face = 2
    private var cell = 20f
    private var ox = 0f
    private var oy = 27f
    private var busy = false

    override fun setup() { for (m in j.list("maps")) { val r = ArrayList<String>(); for (s in m.list()) r.add(s.asString()); maps.add(r) }; load() }

    private fun load() {
        val rows = maps[mi]
        cell = Math.min(20f, 178f / rows.size)
        ox = (Game.W - rows[0].length * cell) / 2f
        for (b in rows.indices) for (a in rows[b].indices) if (rows[b][a] == 'S') { sx = a; sy = b }
        put(sx, sy)
        busy = false
        moving = false
    }

    private fun put(a: Int, b: Int) { x = a; y = b; tx = a; ty = b; ax = a.toFloat(); ay = b.toFloat() }

    private fun at(a: Int, b: Int): Char { val rows = maps[mi]; return if (b < 0 || b >= rows.size || a < 0 || a >= rows[b].length) '#' else rows[b][a] }
    private fun solid(c: Char) = c == '#' || c == 'X' || c == 'k' || c == 'A' || c == 'L'
    private fun slippery(c: Char) = c == 'i' || c == 'O'

    /** Where one push takes her. */
    private fun push(a: Int, b: Int, d: Int): IntArray {
        var cx = a
        var cy = b
        while (true) {
            val nx = cx + DX[d]
            val ny = cy + DY[d]
            if (solid(at(nx, ny))) break
            cx = nx; cy = ny
            if (!slippery(at(cx, cy))) break
        }
        return intArrayOf(cx, cy)
    }

    override fun playButtons() { add(Button("restart", 306f, 207f, 88f, 28f, "Start again", Style.PLAIN) { if (!busy) { put(sx, sy); moving = false } }).size = 10.5f }

    private fun go(d: Int) {
        if (moving || busy) return
        face = d
        val e = push(x, y, d)
        if (e[0] == x && e[1] == y) { g.audio.sfx("bump"); return }
        tx = e[0]; ty = e[1]
        moving = true
        slid = Math.abs(tx - x) + Math.abs(ty - y) > 1
    }

    override fun touchDown(x: Float, y: Float) {
        val pad = padAt(x, y)
        if (pad >= 0) { held = pad; go(pad); return }
        val dx = x - (ox + (this.x + 0.5f) * cell)
        val dy = y - (oy + (this.y + 0.5f) * cell)
        if (Math.abs(dx) < 8f && Math.abs(dy) < 8f) return
        go(if (Math.abs(dx) > Math.abs(dy)) (if (dx > 0) 1 else 3) else (if (dy > 0) 2 else 0))
    }
    override fun touchUp(x: Float, y: Float) { held = -1 }
    override fun keys(dx: Int, dy: Int) { val d = if (dx > 0) 1 else if (dx < 0) 3 else if (dy > 0) 2 else if (dy < 0) 0 else -1; if (d >= 0) go(d) }

    override fun play(dt: Float) {
        if (!moving) return
        val v = dt * 58f / cell
        ax += (tx - ax).coerceIn(-v, v); ay += (ty - ay).coerceIn(-v, v)
        if (Math.abs(ax - tx) + Math.abs(ay - ty) < 0.001f) {
            moving = false
            x = tx; y = ty
            if (slid) g.audio.sfx("bump")
            when (at(x, y)) {
                'E' -> {
                    busy = true
                    g.audio.sfx("ok")
                    after(0.6f) { if (mi + 1 >= maps.size) win(line("done"), j.strOrNull("doneNarr")) else { mi++; load(); line("onward")?.let { g.say(it); showToast(it.fr) } } }
                }
                'Z' -> { miss("cat"); busy = true; after(1.4f) { put(sx, sy); busy = false } }
                'B' -> { miss("bird"); busy = true; after(1.4f) { put(sx, sy); busy = false } }
            }
        }
    }

    override fun drawGame(p: Painter) {
        p.fillRect(0f, 0f, Game.W, Game.H, 0xFF10182E.toInt())
        val rows = maps[mi]
        val snow = g.art.get("tile_snow")
        val ice = g.art.get("tile_ice")
        for (b in rows.indices) for (a in rows[b].indices) {
            val c = rows[b][a]
            val px = ox + a * cell
            val py = oy + b * cell
            val s = cell + 0.3f
            p.image(if (slippery(c)) ice else snow, px, py, s, s, false, 1f)
            when (c) {
                '#' -> p.image(g.art.get("tile_drift"), px, py, s, s, false, 1f)
                'X' -> p.image(g.art.get("tile_fir_snow"), px, py, s, s, false, 1f)
                'k' -> p.image(g.art.get("tile_crate"), px, py, s, s, false, 1f)
                'A' -> p.image(g.art.get("tile_chalet_red"), px, py, s, s, false, 1f)
                'L' -> p.image(g.art.get("tile_lamp"), px, py, s, s, false, 1f)
                'c', 'Z' -> { Icons.draw(p, "paw", px + 2f, py + 2f, cell * 0.38f); Icons.draw(p, "paw", px + cell * 0.5f, py + cell * 0.48f, cell * 0.38f) }
                'b', 'B' -> for (k in 0 until 2) { val bx = px + 5f + k * 8f; val by = py + 6f + k * 7f; for (m in -1..1) p.line(bx, by, bx + m * 3f, by - 4f, 0.9f, 0xFF7A8AA8.toInt()) }
            }
            if (c == 'E') Draw.arrow(p, px + cell / 2f, py + cell / 2f + Math.sin(t * 4.0).toFloat() * 1.5f, cell * 0.7f, if (a == rows[b].length - 1) "right" else if (b == 0) "up" else "down", 0xFF9C7BFF.toInt())
        }
        // the dark, with a pool of lamplight
        for (b in rows.indices) for (a in rows[b].indices) {
            val d = Math.sqrt(((a - ax) * (a - ax) + (b - ay) * (b - ay)).toDouble()).toFloat()
            val dark = ((d - 2.2f) / 2.6f).coerceIn(0f, 1f) * 0.52f + 0.14f
            p.fillRect(ox + a * cell, oy + b * cell, cell + 0.3f, cell + 0.3f, C.alpha(0xFF0A1024.toInt(), dark))
            val c = rows[b][a]
            if ((c == 'o' || c == 'O') && d < 4.2f) {
                val cx = ox + (a + 0.5f) * cell
                val cy = oy + (b + 0.5f) * cell
                val pulse = 1f + 0.12f * Math.sin(t * 5.0 + a).toFloat()
                p.fillOval(cx - 7f * pulse, cy - 5f * pulse, 14f * pulse, 10f * pulse, 0x559C7BFF)
                p.fillOval(cx - 4f, cy - 3f, 8f, 6f, 0xFFB9A2FF.toInt())
                p.fillOval(cx + 3f, cy + 2f, 3f, 2.4f, 0xFFB9A2FF.toInt())
            }
        }
        val fr = if (moving && !slid) 1 + (t * 6f).toInt() % 2 else 0
        val img = if (face == 1 || face == 3) Looks.heroSide(g, fr % 2) else Looks.hero(g, if (face == 0) 1 else 0, fr)
        p.image(img, ox + (ax + 0.5f) * cell - 9f, oy + (ay + 0.5f) * cell - 14f, 18f, 22.5f, face == 3, 1f)
        drawPad(p)
        Text.line(p, "${mi + 1} / ${maps.size}", 222f, 221f, 11f, C.WHITE, Font.BOLD, Align.CENTER)
    }

    override fun stageName() = "map ${mi + 1} at $x,$y"

    private fun solve(bad: Boolean): Int {
        val w = maps[mi][0].length
        val first = IntArray(w * maps[mi].size) { -2 }
        val q = java.util.ArrayDeque<Int>()
        first[y * w + x] = -1
        q.add(y * w + x)
        while (q.isNotEmpty()) {
            val c = q.poll()
            val ch = at(c % w, c / w)
            if (if (bad) ch == 'Z' || ch == 'B' else ch == 'E') return first[c]
            if (ch == 'Z' || ch == 'B' || ch == 'E') continue
            for (d in 0 until 4) {
                val e = push(c % w, c / w, d)
                val k = e[1] * w + e[0]
                if (first[k] != -2) continue
                first[k] = if (first[c] == -1) d else first[c]
                q.add(k)
            }
        }
        return -1
    }

    /** True if every map can be finished from its start. */
    fun solvable(): String? {
        val keep = mi
        var bad: String? = null
        for (i in maps.indices) { mi = i; load(); if (solve(false) < 0) bad = "map ${i + 1} has no way to its exit" }
        mi = keep; load()
        return bad
    }

    override fun advice(): String? { if (paused() || moving || busy) return null; val d = solve(false); return if (d < 0) null else padTouch(d) }
    override fun mistake(): String? { if (paused() || moving || busy) return null; val d = solve(true); return if (d < 0) null else padTouch(d) }
}

// ======================================================================
// Unit 30: over the roofs after a small bell. The louder it is, the nearer.
// ======================================================================

class RoofsScreen(g: Game, id: String, onExit: () -> Unit, onDone: () -> Unit) : PlayGame(g, id, onExit, onDone) {
    private class Hop(val a: String, val b: String, val right: Int, val line: Line?)
    private val hops = ArrayList<Hop>()
    private var hi = 0
    private var part = 0        // 0 choose, 1 jump, 2 in the air, 3 slipping
    private var mark = 0f
    private var markDir = 1f
    private var air = 0f
    private var slips = 0
    private var ringT = 0f
    private var ringAt = -1

    override fun setup() { for (h in j.list("hops")) hops.add(Hop(h.str("a"), h.str("b"), h.int("right"), lineOf(h["line"]))) }
    override fun start() { ask() }
    private fun ask() { clearToast(); part = 0; slips = 0; mark = 0f; ringAt = -1; val ln = hops[hi].line; if (ln != null) speak(ln) else said = null; rebuild() }

    private fun roofX(i: Int) = if (i == 0) 196f else 244f
    private fun roofY(i: Int) = if (i == 0) 92f else 168f

    override fun playButtons() {
        if (part == 0) for (i in 0..1) {
            add(Button("roof:$i", roofX(i) + 44f, roofY(i) - 30f, 108f, 62f, "", Style.PLAIN) { choose(i) }).tag = i
            add(Button("listen:$i", roofX(i) + 4f, roofY(i) - 28f, 36f, 32f, "", Style.PRIMARY) { listen(i) }).also { it.icon = "hear"; it.iconSize = 26f }
        }
        if (part == 1) add(Button("jump", 150f, 204f, 100f, 30f, line("jump")?.fr ?: "Jump!", Style.PRIMARY) { jump() }).also { it.font = Font.DISPLAY; it.size = 15f }
        if (said != null && part < 2) voiceButtons(8f, 212f)
    }

    override fun drawsOwn(b: Button) = b.id.startsWith("roof:")

    private fun listen(i: Int) {
        ringAt = i
        ringT = 1.4f
        g.audio.sfx(if (i == hops[hi].right) "bell3" else "bell1")
    }

    private fun choose(i: Int) {
        if (i != hops[hi].right) { listen(i); miss(); return }
        g.audio.sfx("ok")
        part = 1
        mark = 0f; markDir = 1f
        rebuild()
    }

    private fun zone() = Math.min(0.36f, 0.12f + slips * 0.07f)

    private fun jump() {
        if (part != 1) return
        if (Math.abs(mark - 0.5f) <= zone()) { part = 2; air = 0f; g.audio.sfx("tap"); g.say(line("jump")) }
        else { part = 3; air = 0f; slips++; miss("slip") }
        rebuild()
    }

    override fun touchDown(x: Float, y: Float) { touchedSaid(x, y) }

    override fun play(dt: Float) {
        if (ringT > 0f) ringT -= dt
        when (part) {
            1 -> { mark += markDir * dt * 0.55f; if (mark > 1f) { mark = 1f; markDir = -1f }; if (mark < 0f) { mark = 0f; markDir = 1f } }
            2 -> { air += dt * 1.1f; if (air >= 1f) { g.audio.sfx("ok"); hi++; if (hi >= hops.size) { hi = hops.size - 1; part = 4; rebuild(); win(line("done"), j.strOrNull("doneNarr")) } else ask() } }
            3 -> { air += dt * 0.9f; if (air >= 1f) { part = 1; mark = 0f; markDir = 1f; rebuild() } }
        }
    }

    private fun roof(p: Painter, x: Float, y: Float, w: Float, hot: Boolean) {
        p.fillRect(x + 8f, y + 30f, w - 16f, 240f - y, 0xFF3B4568.toInt())
        for (r in 0 until 4) for (c in 0 until (w / 26f).toInt()) p.fillRect(x + 16f + c * 24f, y + 40f + r * 26f, 11f, 15f, if ((r * 3 + c * 5 + hi) % 4 == 0) 0xFFFFE9A0.toInt() else 0xFF2A3352.toInt())
        p.fillPoly(floatArrayOf(x, y + 32f, x + 16f, y, x + w - 16f, y, x + w, y + 32f), if (hot) 0xFFA9B8CC.toInt() else 0xFF7888A2.toInt())
        var k = 0f
        while (k < w - 34f) { p.line(x + 18f + k, y + 1f, x + 6f + k * 1.08f, y + 32f, 0.8f, 0xFF5D6B84.toInt()); k += 12f }
        p.fillRect(x + 14f, y - 2f, w - 28f, 4f, 0xFFC9D6E8.toInt())
    }

    private fun thing(p: Painter, name: String, x: Float, y: Float) { Icons.draw(p, name, x, y, 40f) }

    override fun drawGame(p: Painter) {
        Draw.nightSky(p, t)
        Draw.skylineAt(p, -((hi * 40) % 200).toFloat(), 214f, 0xFF1F2A4C.toInt())
        val h = hops[hi]
        val right = h.right
        // the two roofs ahead
        for (i in 0..1) {
            if (part in 1..3 && i != right) continue
            roof(p, roofX(i) + 34f, roofY(i), 126f, part == 0 && ringAt == i && ringT > 0f)
            thing(p, if (i == 0) h.a else h.b, roofX(i) + 92f, roofY(i) - 36f)
            if (ringT > 0f && ringAt == i) {
                val n = if (i == right) 4 else 1
                for (k in 0 until n) { val r = 9f + k * 6f + (t * 14f) % 6f; p.strokeRoundRect(roofX(i) + 72f - r, roofY(i) - 14f - r, r * 2f, r * 2f, r, 1.6f, C.alpha(C.MUSTARD, 0.9f - k * 0.18f)) }
                Icons.draw(p, "small_bell", roofX(i) + (if (n > 1) 60f else 66f), roofY(i) - (if (n > 1) 27f else 20f), if (n > 1) 24f else 12f)
            }
        }
        // her roof
        roof(p, -20f, 150f, 170f, false)
        Icons.draw(p, "chimney", 6f, 112f, 42f)
        var hx = 104f
        var hy = 122f
        var fr = 0
        if (part == 2) { val a = air.coerceIn(0f, 1f); hx += (roofX(right) + 66f - hx) * a; hy += (roofY(right) - 28f - hy) * a - Math.sin(a * Math.PI).toFloat() * 34f; fr = 1 }
        if (part == 3) { hy += Math.sin(air * Math.PI).toFloat() * 26f; hx += Math.sin(air * Math.PI).toFloat() * 14f; fr = 1 + (t * 9f).toInt() % 2 }
        p.image(Looks.heroSide(g, fr % 2), hx, hy, 24f, 30f, false, 1f)
        if (said != null && part < 2) drawSaid(p, 8f, 44f, 172f, 46f, false)
        if (part == 1 || part == 3) {
            p.fillRoundRect(110f, 184f, 180f, 14f, 7f, C.INK)
            val z = zone()
            p.fillRoundRect(110f + 180f * (0.5f - z), 186f, 180f * 2f * z, 10f, 5f, C.GREEN)
            p.fillRoundRect(107f + 180f * mark, 181f, 6f, 20f, 3f, C.MUSTARD)
        }
        for (k in hops.indices) p.fillOval(168f + k * 11f, 27f, 7f, 7f, if (k < hi) C.GREEN else if (k == hi) C.MUSTARD else 0x66FFFFFF)
    }

    override fun stageName() = "hop ${hi + 1} part $part"
    override fun advice(): String? {
        if (paused()) return null
        if (part == 0) return if (ringAt != hops[hi].right && hops[hi].line == null) "tap:listen:${hops[hi].right}" else "tap:roof:${hops[hi].right}"
        if (part == 1 && Math.abs(mark - 0.5f) < zone() * 0.6f) return "tap:jump"
        return null
    }
    override fun mistake(): String? = if (paused()) null else if (part == 0) "tap:roof:${1 - hops[hi].right}" else null
}

// ======================================================================
// Unit 31: giving everything back, and counting thirteen desserts.
// ======================================================================

class ReturnsScreen(g: Game, id: String, onExit: () -> Unit, onDone: () -> Unit) : PlayGame(g, id, onExit, onDone) {
    private class Gift(val fr: String, val icon: String)
    private class Person(val name: String, val face: FaceSpec, val ask: Line?, val item: String, val sorry: Line?, val thanks: Line?, val gifts: List<Gift>)

    private val people = ArrayList<Person>()
    private val sack = ArrayList<String>()
    private val numbers = ArrayList<Line>()
    private val shelf = ArrayList<Gift>()
    private var pi = 0
    private var part = 0      // 0 give, 1 sorry and thanks, 2 count
    private var loir: FaceSpec = FaceSpec()
    private var talking = 0   // 0 the person, 1 Loir

    override fun setup() {
        loir = FaceSpec.from(j["loir"])
        for (n in j.list("numbers")) lineOf(n)?.let { numbers.add(it) }
        for (q in j.list("people")) {
            val gs = ArrayList<Gift>()
            for (x in q.list("gifts")) gs.add(Gift(Text.french(x.str("text")), x.str("icon")))
            people.add(Person(q.str("name"), FaceSpec.from(q["face"]), lineOf(q["ask"]), q.str("item"), lineOf(q["sorry"]), lineOf(q["thanks"]), gs))
            sack.add(q.str("item"))
        }
        // the sack is not in the order she will need
        for (i in sack.size - 1 downTo 1) { val k = g.rng.next(i + 1); val s = sack[i]; sack[i] = sack[k]; sack[k] = s }
    }

    override fun start() { ask() }
    private fun ask() { clearToast(); part = 0; talking = 0; speak(people[pi].ask); rebuild() }

    override fun playButtons() {
        if (part == 0) for ((i, it) in sack.withIndex()) {
            val b = add(Button("give:$it", 12f + i * 64f, 176f, 58f, 56f, "", Style.PLAIN) { give(it) })
            b.icon = it; b.iconSize = 44f
        }
        if (part == 2) {
            val n = shelf.size
            val opts = if (n >= numbers.size) listOf(n - 2, n - 1, n) else if (pi % 2 == 0) listOf(n - 1, n, n + 1) else listOf(n, n + 1, n - 1)
            for ((i, k) in opts.withIndex()) add(Button("count:$k", 64f + i * 94f, 190f, 86f, 36f, numbers[k - 1].fr, Style.PLAIN) { count(k) }).also { it.size = 15f }
        }
        if (part == 0) voiceButtons(100f, 143f)
    }

    private fun give(item: String) {
        val q = people[pi]
        if (item != q.item) { button("give:$item")?.shake = 1f; miss(); return }
        g.audio.sfx("ok")
        sack.remove(item)
        part = 1
        talking = 1
        val d1 = speak(q.sorry)
        rebuild()
        after(d1 + 0.7f) {
            talking = 0
            val d2 = speak(q.thanks)
            after(d2 + 0.5f) { shelf.addAll(q.gifts); g.audio.sfx("stamp"); part = 2; rebuild() }
        }
    }

    private fun count(n: Int) {
        if (n != shelf.size) { button("count:$n")?.shake = 1f; misses++; g.audio.sfx("no"); g.say(numbers[n - 1]); return }
        g.audio.sfx("ok")
        val d0 = g.say(numbers[n - 1])
        part = 3
        rebuild()
        after(d0 + 0.5f) {
            if (pi + 1 >= people.size) {
                j["last"].let { l -> if (!l.isNull) shelf.add(Gift(Text.french(l.str("text")), l.str("icon"))) }
                g.audio.sfx("stamp")
                win(line("done"), j.strOrNull("doneNarr"))
            } else { pi++; ask() }
        }
    }

    override fun play(dt: Float) {}
    override fun touchDown(x: Float, y: Float) { touchedSaid(x, y) }

    override fun drawGame(p: Painter) {
        toastY = 59f
        p.fillRect(0f, 0f, Game.W, Game.H, 0xFF2F3F6E.toInt())
        p.fillRect(0f, 168f, Game.W, 72f, 0xFFEAF1F8.toInt())
        for (k in 0 until 26) { val sx = (k * 61 + (t * (6f + k % 5)).toInt()) % 400; val sy = ((k * 37 + t * (12f + k % 4 * 3f)) % 166f); p.fillOval(sx.toFloat(), sy, 2.4f, 2.4f, 0xAAFFFFFF.toInt()) }
        // the desserts so far
        p.fillRoundRect(40f, 26f, 320f, 30f, 6f, 0xFFB07A3F.toInt())
        p.fillRoundRect(43f, 29f, 314f, 24f, 4f, 0xFF7A5226.toInt())
        for (k in 0 until 13) {
            val sx = 46f + k * 23.9f
            if (k < shelf.size) Icons.draw(p, shelf[k].icon, sx, 30f, 22f) else p.fillOval(sx + 8f, 38f, 6f, 6f, 0x44FFFFFF)
        }
        val q = people[pi]
        p.image(Faces.get("ret$pi", q.face, if (part == 0) "sad" else if (talking == 0) "smile" else "neutral"), 12f, 82f, 76f, 83f, false, 1f)
        Text.line(p, q.name, 50f, 74f, 9.5f, C.WHITE, Font.BOLD, Align.CENTER)
        if (part == 1 || part == 0) p.image(Faces.get("loir", loir, if (talking == 1) "shy" else "neutral"), 326f, 92f, 66f, 72f, true, 1f)
        if (talking == 0) drawSaid(p, 100f, 84f, 216f, 54f) else {
            drawSaid(p, 100f, 84f, 210f, 54f, false)
            p.fillPoly(floatArrayOf(309f, 108f, 322f, 114f, 309f, 120f), C.WHITE)
        }
        if (part == 2 || part == 3) {
            Text.line(p, "Combien de desserts ?", 200f, 178f, 13f, C.INK, Font.BOLD, Align.CENTER)
            for ((k, x) in q.gifts.withIndex()) { Icons.draw(p, x.icon, 322f, 66f + k * 50f, 34f); Text.line(p, x.fr, 339f, 106f + k * 50f, 8f, C.WHITE, Font.BOLD, Align.CENTER) }
        }
    }

    override fun stageName() = "person ${pi + 1} part $part"
    override fun advice(): String? = if (paused()) null else when (part) { 0 -> "tap:give:${people[pi].item}"; 2 -> "tap:count:${shelf.size}"; else -> null }
    override fun mistake(): String? = if (paused() || part != 0 || sack.size < 2) null else "tap:give:${sack.first { it != people[pi].item }}"
}

// ======================================================================
// Unit 32: under the table with the cake of kings. Only shoes and tails.
// ======================================================================

class TableScreen(g: Game, id: String, onExit: () -> Unit, onDone: () -> Unit) : PlayGame(g, id, onExit, onDone) {
    private class Guest(val name: String, val face: FaceSpec, val mouse: Boolean, val shoe: Int, val leg: Int, val boots: Boolean, val desc: String, val say: Line?)
    private class Round(val guest: Int, val feet: Boolean, val line: Line?, val others: List<Int>)

    private val guests = ArrayList<Guest>()
    private val rounds = ArrayList<Round>()
    private val served = HashSet<Int>()
    private var ri = 0
    private var busy = false
    private var dropT = 0f

    override fun setup() {
        for (q in j.list("guests")) guests.add(Guest(q.str("name"), FaceSpec.from(q["face"]), q["face"].str("kind") == "mouse", Art.parseColor(q.str("shoe", "22223b")), Art.parseColor(q.str("leg", "3b4a7a")), q.bool("boots"), Text.french(q.str("text")), lineOf(q["say"])))
        for (r in j.list("rounds")) rounds.add(Round(r.int("guest"), r.bool("feet"), lineOf(r["line"]), r.list("others").map { it.asInt() }))
    }

    override fun start() { ask() }
    private fun ask() { clearToast(); busy = false; speak(rounds[ri].line); rebuild() }

    private fun gx(i: Int) = 26f + i * 50f

    override fun playButtons() {
        if (busy) return
        val r = rounds[ri]
        if (!r.feet) {
            val o = ArrayList(r.others)
            o.add((ri * 2 + 1) % 3, r.guest)
            for ((i, k) in o.withIndex()) add(Button("who:$k", 8f + i * 130f, 168f, 124f, 44f, "", Style.PLAIN) { pick(k) }).tag = k
        }
        voiceButtons(8f, 215f)
    }

    override fun drawsOwn(b: Button) = b.id.startsWith("who:")

    private fun pick(k: Int) {
        if (busy) return
        val r = rounds[ri]
        if (k != r.guest) { button("who:$k")?.shake = 1f; miss(); return }
        g.audio.sfx("ok")
        busy = true
        served.add(k)
        dropT = 0.8f
        rebuild()
        val d0 = g.say(guests[k].say)
        guests[k].say?.let { showToast(it.fr) }
        after(d0 + 0.9f) { ri++; if (ri >= rounds.size) { ri = rounds.size - 1; win(line("done"), j.strOrNull("doneNarr")) } else ask() }
    }

    override fun touchDown(x: Float, y: Float) {
        if (touchedSaid(x, y)) return
        if (busy || !rounds[ri].feet || y < 66f || y > 164f) return
        for (i in guests.indices) if (Math.abs(x - gx(i)) < 25f) { pick(i); return }
    }

    override fun play(dt: Float) { if (dropT > 0f) dropT -= dt }

    override fun drawGame(p: Painter) {
        p.fillRect(0f, 0f, Game.W, Game.H, 0xFF3A2A22.toInt())
        // the rug, the table edge, the cloth
        p.fillRect(0f, 146f, Game.W, 94f, 0xFF7A2D3A.toInt())
        for (k in 0 until 14) p.fillRect(k * 30f, 158f, 15f, 3f, 0xFFD9A441.toInt())
        p.fillRect(0f, 58f, Game.W, 9f, 0xFFB07A3F.toInt())
        for (k in 0 until 20) p.fillPoly(floatArrayOf(k * 20f, 66f, k * 20f + 20f, 66f, k * 20f + 10f, 76f), 0xFFF4F0E4.toInt())
        val r = rounds[ri]
        for ((i, q) in guests.withIndex()) {
            val x = gx(i)
            val sw = Math.sin(t * 2.0 + i * 1.7).toFloat() * 1.6f
            if (!busy && !r.feet && i == r.guest) {
                p.fillRoundRect(x - 23f, 70f, 46f, 90f, 8f, 0x55F2B233)
                Draw.arrow(p, x, 80f + Math.sin(t * 5.0).toFloat() * 2f, 14f, "down", C.MUSTARD)
            }
            val top = if (q.mouse) 104f else 76f
            if (q.mouse) {
                // a tail hangs down beside two small feet
                p.line(x + 12f, 100f, x + 17f + sw, 124f, 2.4f, 0xFFF2A0B0.toInt()); p.line(x + 17f + sw, 124f, x + 12f, 142f, 2.4f, 0xFFF2A0B0.toInt())
                p.fillRect(x - 15f, 96f, 30f, 5f, 0xFF7A5226.toInt())
                p.fillRect(x - 13f, 100f, 3f, 50f, 0xFF5B3A1E.toInt()); p.fillRect(x + 20f, 100f, 0.1f, 0.1f, 0)
            }
            for (s in 0..1) {
                val lx = x - 10f + s * 13f + (if (s == 0) sw else -sw)
                val lw = if (q.mouse) 5f else 8f
                p.fillRect(lx, top, lw, 146f - top, q.leg)
                if (q.boots) p.fillRoundRect(lx - 1.5f, 116f, lw + 3f, 34f, 2f, q.shoe)
                p.fillRoundRect(lx - 3f, 142f, lw + 8f, 10f, 4f, q.shoe)
                p.fillRect(lx - 3f, 150f, lw + 8f, 2f, Icons4.shade(q.shoe, 0.7f))
            }
            if (served.contains(i)) Icons.draw(p, "slice", x - 10f, 60f, 20f)
        }
        drawSaid(p, 40f, 24f, 320f, 32f, false)
        if (!busy && !r.feet) for (b in buttons) if (b.id.startsWith("who:")) {
            val q = guests[b.tag]
            val dx = if (b.shake > 0f) (Math.sin(b.shake * 40.0) * 3.0).toFloat() else 0f
            Draw.card(p, b.x + dx, b.y, b.w, b.h, C.WHITE, 6f)
            p.image(Faces.get("tbl" + b.tag, q.face, "neutral"), b.x + 3f + dx, b.y + 3f, 34f, 37f, false, 1f)
            Text.line(p, q.name, b.x + 41f + dx, b.y + 11f, 10.5f, C.INK, Font.BOLD)
            Text.block(p, q.desc, b.x + 41f + dx, b.y + 19f, b.w - 44f, 9f, C.INK2, Font.TEXT, Align.LEFT, 1.15f)
        }
        if (!busy && r.feet) { Text.line(p, "Tap the right feet.", 200f, 190f, 12f, C.WHITE, Font.BOLD, Align.CENTER) }
        toastY = 215f
    }

    override fun stageName() = "round ${ri + 1} ${if (rounds[ri].feet) "feet" else "who"} busy=$busy"
    override fun advice(): String? = if (paused() || busy) null else if (rounds[ri].feet) "touch:${gx(rounds[ri].guest)},120" else "tap:who:${rounds[ri].guest}"
    override fun mistake(): String? = if (paused() || busy || rounds[ri].feet) null else "tap:who:${rounds[ri].others[0]}"
}
