package detective.core

import detective.core.Icons4.calendar
import detective.core.Icons4.fir
import detective.core.Icons4.person
import detective.core.Icons4.shade
import detective.core.Icons4.starShape
import detective.core.Icons4.sub
import detective.core.Icons4.woman

/**
 * Pictures for the words of chapter 5 (fruit and crêpes, money and work, the
 * newspaper, the bike, a palace, the map of France, trains, a cathedral, the
 * sea, letters and the radio, a plan and a concert).
 */
object Icons5 {
    private val SKIN = 0xFFF2C9A0.toInt()
    private val WOOD = 0xFFB07A3F.toInt()
    private val WOOD_D = 0xFF7A5226.toInt()
    private val GOLD = 0xFFF2C14E.toInt()
    private val GOLD_D = 0xFFC98A14.toInt()
    private val SILVER = 0xFFC9CED8.toInt()
    private val SILVER_D = 0xFF8A8FA0.toInt()
    private val BLUE = 0xFF3F6DB5.toInt()
    private val PURPLE = 0xFF7C3F8C.toInt()
    private val STONE = 0xFFC9BFA8.toInt()
    private val STONE_D = 0xFF9C917A.toInt()
    private val CREAM = 0xFFFBF1DC.toInt()
    private val CHOC = 0xFF6B4226.toInt()
    private val SEA = 0xFF4F9AC8.toInt()
    private val SEA_D = 0xFF3A7CA8.toInt()
    private val SAND = 0xFFE9D3A0.toInt()
    private val SAND_D = 0xFFD0B57C.toInt()
    private val ROAD = 0xFF6A7080.toInt()
    private val LAWN = 0xFF8FBF7A.toInt()
    private val YELLOW = 0xFFF7D54A.toInt()
    private val CREPE = 0xFFF0CF8A.toInt()
    private val CREPE_D = 0xFFD9A750.toInt()

    private val NAMES = hashSetOf(
        // the crêperie
        "banana", "strawberry", "apple", "pear", "lemon", "cherry", "spread", "will_have", "cost", "too_dear", "free_gift", "big_bill", "work", "investigation",
        "searching", "blue_hat_man", "crepe_pan", "crepe_message", "dog",
        // the newspaper and the bike
        "newspaper", "headline", "front_page", "statue", "vanished", "last_night", "helmet", "bike_bell", "bike_lane", "pavement", "red_light", "green_light",
        "brake", "will_turn", "bike_sign", "closet", "bike_blue",
        // the palace
        "palace", "hall", "ceiling", "gardens", "broken", "dirty", "clean", "soap", "sponge", "cleaning", "wipe", "backwards", "going_to_clean", "throne", "sun_king", "gold_mirror",
        // the map of France
        "north", "south", "east", "west", "sea", "mountain", "city", "village", "will_visit", "romans", "stone", "build", "old", "solid", "long_ago", "canoe", "bank",
        "roman_bridge", "france",
        // the train and the cathedral
        "train", "platform", "one_way", "return_ticket", "next_train", "direct", "late", "train_leaving", "stained_glass", "statue_hand", "hand_part", "labyrinth", "keep_watch",
        "careful", "word", "chartres", "shell_grey", "guitar_string", "music_sheet", "timetable",
        // the sea
        "beach", "sand", "sea_wave", "shell", "high_tide", "low_tide", "sea_rising", "barefoot", "bay_guide", "follow", "follow_me", "danger", "quicksand", "slowly", "crossing",
        "mont", "footprints", "wind",
        // letters and the radio
        "sentence", "alphabet", "first_one", "last_one", "order", "tired", "disappointed", "radio", "song", "singer", "sing", "listen", "louder", "avenue", "understood",
        "will_find", "field", "message",
        // the trap and the concert
        "plan_paper", "hide", "wait_for", "opposite", "ready_man", "i_will", "concert", "guitar", "microphone", "audience", "timid", "invite", "surprise", "will_sing", "blue_hat",
        "stage_sheet", "detective_badge"
    )
    private val PREFIXES = arrayOf("sign:", "compass:")

    fun samples(): List<String> = NAMES.sorted() + listOf("sign:?", "compass:N")
    fun knows(name: String): Boolean {
        if (NAMES.contains(name)) return true
        for (pf in PREFIXES) if (name.startsWith(pf) && name.length > pf.length) return true
        return false
    }

    private fun self(k: Icons.K, name: String, a: Float, b: Float, s: Float) { Icons.draw(k.p, name, k.x + a * k.s, k.y + b * k.s, s * k.s) }

    private fun compass(k: Icons.K, d: String) {
        k.oval(0.06f, 0.06f, 0.88f, 0.88f, C.INK); k.oval(0.11f, 0.11f, 0.78f, 0.78f, C.WHITE)
        val at = mapOf("N" to floatArrayOf(0.5f, 0.24f), "S" to floatArrayOf(0.5f, 0.76f), "E" to floatArrayOf(0.76f, 0.5f), "O" to floatArrayOf(0.24f, 0.5f))
        val c = floatArrayOf(0.5f, 0.5f)
        val t = at[d] ?: c
        val dx = (t[0] - 0.5f); val dy = (t[1] - 0.5f)
        k.poly(C.RED, 0.5f + dx * 0.72f, 0.5f + dy * 0.72f, 0.5f - dy * 0.24f - dx * 0.2f, 0.5f + dx * 0.24f - dy * 0.2f, 0.5f + dy * 0.24f - dx * 0.2f, 0.5f - dx * 0.24f - dy * 0.2f)
        for ((n, xy) in at) k.text(n, xy[0] + (xy[0] - 0.5f) * 0.16f, xy[1] + (xy[1] - 0.5f) * 0.16f, if (n == d) 0.22f else 0.13f, if (n == d) C.RED else C.GREY)
    }

    private fun crepe(k: Icons.K, y: Float) {
        k.oval(0.10f, y, 0.80f, 0.34f, CREPE_D); k.oval(0.12f, y - 0.02f, 0.76f, 0.32f, CREPE)
        for ((x, dy) in listOf(0.26f to 0.08f, 0.48f to 0.04f, 0.64f to 0.12f, 0.40f to 0.18f)) k.oval(x, y + dy, 0.10f, 0.05f, CREPE_D)
    }

    private fun paper(k: Icons.K, x: Float, y: Float, w: Float, h: Float) {
        k.rect(x, y, w, h, C.INK2); k.rect(x + 0.015f, y + 0.015f, w - 0.03f, h - 0.03f, 0xFFF4F1E6.toInt())
        k.rect(x + w * 0.10f, y + h * 0.08f, w * 0.80f, h * 0.14f, C.INK)
        k.rect(x + w * 0.10f, y + h * 0.30f, w * 0.38f, h * 0.32f, SILVER_D)
        for (i in 0 until 4) k.line(x + w * 0.56f, y + h * (0.34f + i * 0.09f), x + w * 0.90f, y + h * (0.34f + i * 0.09f), 0.018f, C.GREY)
        for (i in 0 until 3) k.line(x + w * 0.10f, y + h * (0.72f + i * 0.09f), x + w * 0.90f, y + h * (0.72f + i * 0.09f), 0.018f, C.GREY)
    }

    private fun statue(k: Icons.K, cx: Float, foot: Float, h: Float) {
        val c = 0xFFDDE1EA.toInt(); val d = 0xFF8A8FA0.toInt()
        k.rect(cx - h * 0.22f, foot - h * 0.18f, h * 0.44f, h * 0.18f, STONE_D)
        for (pass in 0 until 2) {
            val e = if (pass == 0) h * 0.02f else 0f; val col = if (pass == 0) d else c
            k.line(cx + h * 0.13f, foot - h * 0.70f, cx + h * 0.24f, foot - h * 0.46f, h * 0.07f + e * 2f, col)
            k.poly(col, cx - h * 0.16f - e, foot - h * 0.76f - e, cx + h * 0.16f + e, foot - h * 0.76f - e, cx + h * 0.12f + e, foot - h * 0.18f, cx - h * 0.12f - e, foot - h * 0.18f)
            k.oval(cx - h * 0.10f - e, foot - h - e, h * 0.20f + e * 2f, h * 0.22f + e * 2f, col)
        }
        k.line(cx - h * 0.08f, foot - h * 0.60f, cx - h * 0.04f, foot - h * 0.24f, h * 0.025f, d); k.line(cx + h * 0.05f, foot - h * 0.64f, cx + h * 0.04f, foot - h * 0.30f, h * 0.02f, d)
    }

    private fun bike(k: Icons.K, c: Int) {
        k.ring(0.04f, 0.46f, 0.36f, 0.36f, 0.18f, 0.05f, C.INK); k.ring(0.60f, 0.46f, 0.36f, 0.36f, 0.18f, 0.05f, C.INK)
        k.line(0.22f, 0.64f, 0.44f, 0.38f, 0.05f, c); k.line(0.44f, 0.38f, 0.78f, 0.64f, 0.05f, c); k.line(0.22f, 0.64f, 0.52f, 0.64f, 0.05f, c); k.line(0.52f, 0.64f, 0.66f, 0.36f, 0.05f, c); k.line(0.44f, 0.38f, 0.66f, 0.36f, 0.04f, c)
        k.line(0.44f, 0.38f, 0.41f, 0.28f, 0.04f, C.INK); k.rect(0.34f, 0.25f, 0.16f, 0.05f, C.INK); k.line(0.66f, 0.36f, 0.70f, 0.24f, 0.04f, C.INK); k.rect(0.66f, 0.22f, 0.14f, 0.04f, C.INK); k.line(0.78f, 0.64f, 0.66f, 0.36f, 0.04f, c)
    }

    private fun light(k: Icons.K, green: Boolean) {
        k.rr(0.30f, 0.04f, 0.40f, 0.76f, 0.08f, C.INK); k.rect(0.46f, 0.80f, 0.08f, 0.18f, C.INK2)
        k.oval(0.38f, 0.09f, 0.24f, 0.20f, if (green) 0xFF5A2A2A.toInt() else C.RED); k.oval(0.38f, 0.32f, 0.24f, 0.20f, 0xFF5A4A1A.toInt()); k.oval(0.38f, 0.55f, 0.24f, 0.20f, if (green) 0xFF43C97E.toInt() else 0xFF1D4A30.toInt())
    }

    private fun goldMirror(k: Icons.K, x: Float, y: Float, w: Float, h: Float) {
        k.rr(x, y, w, h, 0.10f, GOLD_D); k.rr(x + 0.03f, y + 0.03f, w - 0.06f, h - 0.06f, 0.08f, GOLD); k.rr(x + 0.07f, y + 0.07f, w - 0.14f, h - 0.14f, 0.06f, 0xFFD3ECFB.toInt())
        k.line(x + w * 0.28f, y + h * 0.40f, x + w * 0.50f, y + h * 0.20f, 0.03f, C.WHITE); k.line(x + w * 0.30f, y + h * 0.60f, x + w * 0.66f, y + h * 0.28f, 0.02f, C.WHITE)
    }

    private fun trainFront(k: Icons.K, c: Int) {
        k.rr(0.18f, 0.08f, 0.64f, 0.70f, 0.14f, C.INK); k.rr(0.21f, 0.11f, 0.58f, 0.64f, 0.12f, c); k.rr(0.28f, 0.20f, 0.44f, 0.24f, 0.04f, C.SKY); k.rect(0.21f, 0.52f, 0.58f, 0.06f, C.WHITE)
        k.oval(0.28f, 0.62f, 0.09f, 0.09f, 0xFFFFE9A0.toInt()); k.oval(0.63f, 0.62f, 0.09f, 0.09f, 0xFFFFE9A0.toInt()); k.line(0.26f, 0.96f, 0.36f, 0.78f, 0.04f, SILVER_D); k.line(0.74f, 0.96f, 0.64f, 0.78f, 0.04f, SILVER_D); for (i in 0 until 2) k.line(0.26f - i * 0.03f + 0.02f, 0.84f + i * 0.08f, 0.74f + i * 0.03f - 0.02f, 0.84f + i * 0.08f, 0.035f, WOOD_D)
    }

    private fun ticket(k: Icons.K, x: Float, y: Float, w: Float, c: Int) {
        k.rr(x, y, w, w * 0.56f, 0.04f, c); k.oval(x - 0.05f, y + w * 0.20f, 0.10f, 0.12f, C.PAPER); k.oval(x + w - 0.05f, y + w * 0.20f, 0.10f, 0.12f, C.PAPER)
    }

    private fun wave(k: Icons.K, y: Float, c: Int) { for (i in 0 until 4) k.oval(i * 0.24f, y - 0.07f, 0.28f, 0.14f, c); k.rect(0f, y, 1f, 0.96f - y, c) }

    private fun mont(k: Icons.K, base: Float, h: Float) {
        k.poly(0xFF7A8C6A.toInt(), 0.14f, base, 0.30f, base - h * 0.34f, 0.70f, base - h * 0.34f, 0.86f, base); k.rect(0.22f, base - h * 0.14f, 0.56f, h * 0.14f, STONE_D)
        k.poly(STONE, 0.32f, base - h * 0.30f, 0.36f, base - h * 0.60f, 0.64f, base - h * 0.60f, 0.68f, base - h * 0.30f); k.poly(0xFF66758C.toInt(), 0.34f, base - h * 0.60f, 0.5f, base - h * 0.76f, 0.66f, base - h * 0.60f)
        k.poly(0xFF66758C.toInt(), 0.46f, base - h * 0.70f, 0.5f, base - h * 1.04f, 0.54f, base - h * 0.70f); for (i in 0 until 3) k.rect(0.40f + i * 0.08f, base - h * 0.52f, 0.03f, h * 0.10f, C.INK2)
    }

    private fun guitar(k: Icons.K) {
        k.line(0.40f, 0.62f, 0.84f, 0.14f, 0.09f, WOOD_D); k.poly(C.INK, 0.80f, 0.10f, 0.88f, 0.02f, 0.98f, 0.12f, 0.90f, 0.20f); k.oval(0.06f, 0.46f, 0.46f, 0.46f, WOOD_D); k.oval(0.28f, 0.34f, 0.34f, 0.34f, WOOD_D); k.oval(0.09f, 0.49f, 0.40f, 0.40f, WOOD); k.oval(0.31f, 0.37f, 0.28f, 0.28f, WOOD); k.oval(0.28f, 0.50f, 0.16f, 0.16f, C.INK); k.line(0.20f, 0.80f, 0.86f, 0.12f, 0.015f, C.WHITE)
    }

    private fun mic(k: Icons.K) { k.oval(0.32f, 0.04f, 0.36f, 0.40f, SILVER_D); for (i in 0 until 3) k.line(0.34f, 0.14f + i * 0.09f, 0.66f, 0.14f + i * 0.09f, 0.02f, SILVER); k.poly(C.INK, 0.36f, 0.42f, 0.64f, 0.42f, 0.58f, 0.92f, 0.42f, 0.92f); k.oval(0.46f, 0.52f, 0.08f, 0.08f, C.GREEN) }

    private fun note(k: Icons.K, x: Float, y: Float, s: Float, c: Int) { k.oval(x, y + s * 0.66f, s * 0.42f, s * 0.32f, c); k.rect(x + s * 0.34f, y, s * 0.08f, s * 0.82f, c); k.poly(c, x + s * 0.34f, y, x + s * 0.80f, y + s * 0.16f, x + s * 0.80f, y + s * 0.38f, x + s * 0.34f, y + s * 0.22f) }

    private fun bubble(k: Icons.K, x: Float, y: Float, w: Float, h: Float) { k.rr(x, y, w, h, 0.08f, C.INK); k.rr(x + 0.02f, y + 0.02f, w - 0.04f, h - 0.04f, 0.07f, C.WHITE) }

    private fun hatMan(k: Icons.K, cx: Float, foot: Float, h: Float) {
        person(k, cx, foot, h, C.INK, C.INK); k.rr(cx - h * 0.19f, foot - h * 0.72f, h * 0.38f, h * 0.56f, 0.03f, C.INK); k.oval(cx - h * 0.24f, foot - h * 0.96f, h * 0.48f, h * 0.10f, shade(BLUE, 0.8f)); k.rr(cx - h * 0.14f, foot - h * 1.08f, h * 0.28f, h * 0.17f, h * 0.05f, BLUE)
    }

    internal fun draw(k: Icons.K, name: String): Boolean {
        val colon = name.indexOf(':')
        if (colon > 0) {
            val arg = name.substring(colon + 1)
            when (name.substring(0, colon)) {
                "sign" -> { k.rr(0.06f, 0.10f, 0.88f, 0.60f, 0.06f, C.INK); k.rr(0.09f, 0.13f, 0.82f, 0.54f, 0.05f, C.MUSTARD); k.text(arg, 0.5f, 0.41f, 0.34f, C.INK); k.rect(0.46f, 0.70f, 0.08f, 0.26f, C.INK2) }
                "compass" -> compass(k, arg)
                else -> return false
            }
            return true
        }
        when (name) {
            // ---- the crêperie ----
            "banana" -> { k.arc(0.42f, 0.16f, 0.56f, 20f, 110f, 0.20f, YELLOW); k.arc(0.42f, 0.16f, 0.64f, 24f, 106f, 0.03f, GOLD_D); k.oval(0.88f, 0.30f, 0.10f, 0.10f, WOOD_D); k.oval(0.18f, 0.62f, 0.09f, 0.12f, WOOD_D) }
            "strawberry" -> { k.poly(C.RED, 0.16f, 0.36f, 0.34f, 0.26f, 0.66f, 0.26f, 0.84f, 0.36f, 0.72f, 0.70f, 0.5f, 0.94f, 0.28f, 0.70f); k.poly(C.GREEN, 0.5f, 0.38f, 0.20f, 0.30f, 0.38f, 0.22f, 0.5f, 0.08f, 0.62f, 0.22f, 0.80f, 0.30f); for ((x, y) in listOf(0.32f to 0.48f, 0.48f to 0.54f, 0.64f to 0.48f, 0.40f to 0.66f, 0.56f to 0.68f, 0.48f to 0.80f)) k.oval(x, y, 0.035f, 0.05f, YELLOW) }
            "apple" -> { k.oval(0.12f, 0.26f, 0.46f, 0.64f, C.RED); k.oval(0.42f, 0.26f, 0.46f, 0.64f, C.RED); k.rect(0.30f, 0.32f, 0.40f, 0.52f, C.RED); k.line(0.5f, 0.32f, 0.54f, 0.10f, 0.04f, WOOD_D); k.oval(0.54f, 0.08f, 0.26f, 0.14f, C.GREEN); k.oval(0.22f, 0.36f, 0.12f, 0.18f, 0xFFF0A09C.toInt()) }
            "pear" -> { val c = 0xFFB9CC4A.toInt(); k.oval(0.16f, 0.40f, 0.68f, 0.54f, c); k.oval(0.32f, 0.14f, 0.36f, 0.48f, c); k.poly(c, 0.33f, 0.34f, 0.67f, 0.34f, 0.80f, 0.56f, 0.20f, 0.56f); k.line(0.5f, 0.16f, 0.54f, 0.02f, 0.04f, WOOD_D); k.oval(0.28f, 0.56f, 0.12f, 0.18f, 0xFFDCE88A.toInt()) }
            "lemon" -> { k.oval(0.10f, 0.24f, 0.80f, 0.56f, YELLOW); k.oval(0.02f, 0.44f, 0.18f, 0.16f, YELLOW); k.oval(0.80f, 0.44f, 0.18f, 0.16f, YELLOW); k.oval(0.24f, 0.32f, 0.24f, 0.12f, C.WHITE); k.oval(0.56f, 0.10f, 0.24f, 0.14f, C.GREEN) }
            "cherry" -> { k.line(0.32f, 0.62f, 0.56f, 0.10f, 0.035f, C.GREEN_D); k.line(0.70f, 0.60f, 0.56f, 0.10f, 0.035f, C.GREEN_D); k.oval(0.54f, 0.06f, 0.30f, 0.14f, C.GREEN); k.oval(0.12f, 0.54f, 0.38f, 0.38f, 0xFFB5202F.toInt()); k.oval(0.52f, 0.50f, 0.38f, 0.38f, 0xFFB5202F.toInt()); k.oval(0.20f, 0.60f, 0.10f, 0.08f, C.WHITE); k.oval(0.60f, 0.56f, 0.10f, 0.08f, C.WHITE) }
            "spread" -> { k.rr(0.20f, 0.24f, 0.60f, 0.70f, 0.08f, CHOC); k.rr(0.16f, 0.08f, 0.68f, 0.18f, 0.04f, C.WHITE); k.ring(0.16f, 0.08f, 0.68f, 0.18f, 0.04f, 0.015f, C.GREY); k.rect(0.20f, 0.40f, 0.60f, 0.34f, CREAM); k.oval(0.34f, 0.47f, 0.18f, 0.18f, WOOD); k.oval(0.50f, 0.49f, 0.16f, 0.16f, WOOD_D) }
            "will_have" -> { bubble(k, 0.24f, 0.06f, 0.72f, 0.50f); Icons.draw(k.p, "crepe", k.x + 0.40f * k.s, k.y + 0.10f * k.s, 0.40f * k.s); person(k, 0.18f, 0.96f, 0.62f, PURPLE) }
            "cost" -> { k.poly(GOLD, 0.08f, 0.40f, 0.34f, 0.14f, 0.88f, 0.14f, 0.88f, 0.66f, 0.34f, 0.66f); k.oval(0.22f, 0.35f, 0.10f, 0.10f, C.WHITE); k.text("? €", 0.60f, 0.41f, 0.30f, C.INK) }
            "too_dear" -> { k.poly(GOLD, 0.08f, 0.34f, 0.34f, 0.08f, 0.90f, 0.08f, 0.90f, 0.60f, 0.34f, 0.60f); k.text("€€€", 0.60f, 0.35f, 0.22f, C.INK); k.ring(0.24f, 0.02f, 0.70f, 0.66f, 0.33f, 0.05f, C.RED); sub(k, "cross", 0.34f, 0.66f, 0.30f, C.RED) }
            "free_gift" -> { k.poly(C.GREEN, 0.06f, 0.40f, 0.32f, 0.12f, 0.92f, 0.12f, 0.92f, 0.70f, 0.32f, 0.70f); k.oval(0.20f, 0.35f, 0.10f, 0.10f, C.WHITE); k.text("0 €", 0.62f, 0.42f, 0.32f, C.WHITE) }
            "big_bill" -> { k.poly(C.WHITE, 0.20f, 0.02f, 0.80f, 0.02f, 0.80f, 0.94f, 0.70f, 0.88f, 0.60f, 0.94f, 0.50f, 0.88f, 0.40f, 0.94f, 0.30f, 0.88f, 0.20f, 0.94f); k.ring(0.20f, 0.02f, 0.60f, 0.88f, 0.01f, 0.015f, C.GREY); for (i in 0 until 5) { k.line(0.28f, 0.16f + i * 0.10f, 0.54f, 0.16f + i * 0.10f, 0.025f, C.GREY); k.line(0.62f, 0.16f + i * 0.10f, 0.72f, 0.16f + i * 0.10f, 0.025f, C.GREY) }; k.text("€€€", 0.5f, 0.75f, 0.20f, C.RED) }
            "work" -> { k.rr(0.08f, 0.32f, 0.84f, 0.56f, 0.06f, WOOD); k.rr(0.34f, 0.16f, 0.32f, 0.20f, 0.05f, WOOD_D); k.rr(0.39f, 0.21f, 0.22f, 0.14f, 0.03f, C.PAPER); k.rect(0.08f, 0.54f, 0.84f, 0.05f, WOOD_D); k.rect(0.44f, 0.50f, 0.12f, 0.13f, GOLD) }
            "investigation" -> { k.rr(0.10f, 0.12f, 0.64f, 0.80f, 0.03f, 0xFFE0C080.toInt()); k.rr(0.10f, 0.06f, 0.28f, 0.10f, 0.03f, 0xFFE0C080.toInt()); k.rect(0.18f, 0.22f, 0.48f, 0.60f, C.WHITE); k.text("?", 0.40f, 0.50f, 0.40f, C.RED); sub(k, "loupe", 0.46f, 0.42f, 0.52f) }
            "searching" -> { sub(k, "loupe", 0.10f, 0.04f, 0.66f); for (i in 0 until 3) k.oval(0.40f + i * 0.18f, 0.84f - (i % 2) * 0.06f, 0.10f, 0.05f, C.GREY) }
            "blue_hat_man" -> hatMan(k, 0.5f, 0.98f, 0.88f)
            "blue_hat" -> { k.oval(0.04f, 0.56f, 0.92f, 0.24f, shade(BLUE, 0.8f)); k.rr(0.22f, 0.20f, 0.56f, 0.48f, 0.14f, BLUE); k.rect(0.22f, 0.52f, 0.56f, 0.10f, C.INK) }
            "crepe_pan" -> { crepe(k, 0.14f); k.oval(0.06f, 0.56f, 0.66f, 0.26f, C.INK); k.oval(0.11f, 0.58f, 0.56f, 0.18f, 0xFF3A3D52.toInt()); k.line(0.70f, 0.66f, 0.98f, 0.56f, 0.08f, WOOD_D); Draw.arrow(k.p, k.x + 0.90f * k.s, k.y + 0.24f * k.s, 0.22f * k.s, "up", C.GREEN) }
            "crepe_message" -> { k.oval(0.02f, 0.30f, 0.96f, 0.54f, C.GREY_L); k.oval(0.08f, 0.33f, 0.84f, 0.44f, C.WHITE); k.text("CH… !", 0.5f, 0.55f, 0.24f, CHOC) }
            "dog" -> { val c = 0xFFC98A4A.toInt(); k.oval(0.16f, 0.46f, 0.56f, 0.34f, c); k.oval(0.56f, 0.20f, 0.34f, 0.36f, c); k.oval(0.52f, 0.22f, 0.12f, 0.28f, WOOD_D); k.oval(0.80f, 0.36f, 0.16f, 0.14f, c); k.oval(0.90f, 0.38f, 0.07f, 0.06f, C.INK); k.oval(0.72f, 0.30f, 0.05f, 0.06f, C.INK); k.poly(C.RED, 0.82f, 0.48f, 0.90f, 0.48f, 0.87f, 0.60f); for (x in listOf(0.22f, 0.34f, 0.54f, 0.64f)) k.rect(x, 0.72f, 0.07f, 0.20f, c); k.line(0.18f, 0.54f, 0.04f, 0.34f, 0.07f, c) }

            // ---- the newspaper and the bike ----
            "newspaper" -> { paper(k, 0.16f, 0.08f, 0.70f, 0.86f) }
            "headline" -> { paper(k, 0.16f, 0.08f, 0.70f, 0.86f); k.ring(0.10f, 0.08f, 0.82f, 0.26f, 0.10f, 0.05f, C.RED) }
            "front_page" -> { paper(k, 0.24f, 0.04f, 0.66f, 0.80f); paper(k, 0.14f, 0.12f, 0.66f, 0.82f); k.oval(0.62f, 0.62f, 0.34f, 0.34f, C.RED); k.text("1", 0.79f, 0.80f, 0.26f, C.WHITE) }
            "statue" -> statue(k, 0.5f, 0.96f, 0.90f)
            "vanished" -> { k.rect(0.30f, 0.78f, 0.40f, 0.16f, STONE_D); for (i in 0 until 7) { val a = Math.toRadians((i * 51).toDouble()); k.oval(0.5f + 0.22f * Math.cos(a).toFloat() - 0.03f, 0.44f + 0.30f * Math.sin(a).toFloat() - 0.03f, 0.06f, 0.06f, C.GREY) }; k.text("?", 0.5f, 0.44f, 0.40f, C.RED) }
            "last_night" -> { sub(k, "moon", 0.30f, 0.10f, 0.66f); Draw.arrow(k.p, k.x + 0.18f * k.s, k.y + 0.56f * k.s, 0.32f * k.s, "left", C.RED) }
            "helmet" -> { k.poly(BLUE, 0.08f, 0.66f, 0.14f, 0.36f, 0.34f, 0.18f, 0.64f, 0.18f, 0.86f, 0.36f, 0.94f, 0.66f); k.rect(0.08f, 0.62f, 0.86f, 0.07f, shade(BLUE)); for (i in 0 until 3) k.rr(0.26f + i * 0.17f, 0.28f, 0.09f, 0.28f, 0.04f, C.WHITE); k.line(0.24f, 0.68f, 0.44f, 0.92f, 0.04f, C.INK); k.line(0.70f, 0.68f, 0.44f, 0.92f, 0.04f, C.INK) }
            "bike_bell" -> { k.oval(0.18f, 0.24f, 0.60f, 0.56f, SILVER_D); k.oval(0.22f, 0.27f, 0.52f, 0.46f, SILVER); k.oval(0.32f, 0.33f, 0.14f, 0.12f, C.WHITE); k.line(0.72f, 0.60f, 0.92f, 0.48f, 0.07f, C.INK); for (i in 0 until 2) k.arc(0.48f, 0.5f, 0.42f + i * 0.08f, 220f, 300f, 0.035f, C.RED) }
            "bike_lane" -> { k.rect(0f, 0f, 1f, 1f, ROAD); k.rect(0.22f, 0f, 0.56f, 1f, 0xFF5E9E6A.toInt()); k.rect(0.20f, 0f, 0.03f, 1f, C.WHITE); k.rect(0.77f, 0f, 0.03f, 1f, C.WHITE); bike(Icons.K(k.p, k.x + 0.25f * k.s, k.y + 0.28f * k.s, k.s * 0.50f), C.WHITE) }
            "pavement" -> { k.rect(0f, 0f, 0.62f, 1f, STONE); for (i in 0 until 4) k.line(0f, 0.25f * i, 0.62f, 0.25f * i, 0.012f, STONE_D); k.line(0.31f, 0f, 0.31f, 1f, 0.012f, STONE_D); k.rect(0.62f, 0f, 0.07f, 1f, SILVER); k.rect(0.69f, 0f, 0.31f, 1f, ROAD); person(k, 0.30f, 0.86f, 0.66f, C.RED) }
            "red_light" -> light(k, false)
            "green_light" -> light(k, true)
            "brake" -> { bike(Icons.K(k.p, k.x + 0.02f * k.s, k.y + 0.14f * k.s, k.s * 0.66f), BLUE); k.poly(C.RED, 0.76f, 0.16f, 0.90f, 0.16f, 0.98f, 0.26f, 0.98f, 0.40f, 0.90f, 0.50f, 0.76f, 0.50f, 0.68f, 0.40f, 0.68f, 0.26f); k.text("STOP", 0.83f, 0.335f, 0.10f, C.WHITE); for (i in 0 until 2) k.line(0.08f, 0.80f + i * 0.08f, 0.50f, 0.80f + i * 0.08f, 0.03f, C.GREY) }
            "will_turn" -> { bike(Icons.K(k.p, k.x, k.y + 0.30f * k.s, k.s * 0.62f), BLUE); k.arc(0.62f, 0.42f, 0.24f, 180f, 270f, 0.07f, C.GREEN); k.poly(C.GREEN, 0.60f, 0.06f, 0.82f, 0.18f, 0.60f, 0.30f) }
            "bike_sign" -> { k.poly(C.RED, 0.04f, 0.10f, 0.96f, 0.10f, 0.5f, 0.94f); k.poly(C.WHITE, 0.14f, 0.16f, 0.86f, 0.16f, 0.5f, 0.82f); bike(Icons.K(k.p, k.x + 0.30f * k.s, k.y + 0.10f * k.s, k.s * 0.40f), GOLD_D); Draw.arrow(k.p, k.x + 0.5f * k.s, k.y + 0.58f * k.s, 0.18f * k.s, "right", GOLD_D) }
            "closet" -> { k.rr(0.12f, 0.04f, 0.76f, 0.92f, 0.03f, WOOD_D); k.rect(0.18f, 0.10f, 0.30f, 0.80f, WOOD); k.rect(0.52f, 0.10f, 0.30f, 0.80f, 0xFF3D2714.toInt()); statue(k, 0.67f, 0.88f, 0.60f); k.oval(0.42f, 0.48f, 0.04f, 0.06f, GOLD) }
            "bike_blue" -> bike(k, BLUE)

            // ---- the palace ----
            "palace" -> { k.rect(0.02f, 0.42f, 0.96f, 0.46f, 0xFFF0DDB0.toInt()); k.poly(0xFF66758C.toInt(), 0.32f, 0.36f, 0.38f, 0.18f, 0.62f, 0.18f, 0.68f, 0.36f); k.rect(0.30f, 0.34f, 0.40f, 0.10f, GOLD); k.rect(0.02f, 0.38f, 0.96f, 0.05f, 0xFF66758C.toInt()); for (i in 0 until 7) k.rr(0.07f + i * 0.13f, 0.50f, 0.07f, 0.28f, 0.03f, C.SKY); k.rect(0f, 0.88f, 1f, 0.08f, LAWN); starShape(k, 0.5f, 0.26f, 0.07f, GOLD) }
            "hall" -> { k.poly(0xFFE9DDBF.toInt(), 0f, 0f, 1f, 0f, 0.66f, 0.34f, 0.34f, 0.34f); k.poly(WOOD, 0f, 1f, 1f, 1f, 0.66f, 0.62f, 0.34f, 0.62f); k.poly(CREAM, 0f, 0f, 0.34f, 0.34f, 0.34f, 0.62f, 0f, 1f); k.poly(CREAM, 1f, 0f, 0.66f, 0.34f, 0.66f, 0.62f, 1f, 1f); k.rect(0.34f, 0.34f, 0.32f, 0.28f, C.SKY); k.poly(GOLD, 0.06f, 0.22f, 0.14f, 0.28f, 0.14f, 0.78f, 0.06f, 0.88f); k.poly(GOLD, 0.94f, 0.22f, 0.86f, 0.28f, 0.86f, 0.78f, 0.94f, 0.88f); k.line(0.5f, 0f, 0.5f, 0.14f, 0.02f, GOLD_D); k.oval(0.38f, 0.12f, 0.24f, 0.12f, GOLD) }
            "ceiling" -> { k.poly(0xFF9FC4E8.toInt(), 0.02f, 0.06f, 0.98f, 0.06f, 0.78f, 0.48f, 0.22f, 0.48f); k.line(0.02f, 0.06f, 0.98f, 0.06f, 0.04f, GOLD); k.line(0.22f, 0.48f, 0.78f, 0.48f, 0.04f, GOLD); k.line(0.02f, 0.06f, 0.22f, 0.48f, 0.04f, GOLD); k.line(0.98f, 0.06f, 0.78f, 0.48f, 0.04f, GOLD); k.oval(0.34f, 0.16f, 0.20f, 0.12f, C.WHITE); k.oval(0.48f, 0.24f, 0.22f, 0.12f, C.WHITE); person(k, 0.5f, 0.98f, 0.34f, C.RED); Draw.arrow(k.p, k.x + 0.76f * k.s, k.y + 0.72f * k.s, 0.24f * k.s, "up", C.RED) }
            "gardens" -> { k.rect(0f, 0.10f, 1f, 0.84f, LAWN); k.rect(0.44f, 0.10f, 0.12f, 0.84f, CREAM); k.rect(0f, 0.46f, 1f, 0.12f, CREAM); k.oval(0.36f, 0.38f, 0.28f, 0.28f, STONE); k.oval(0.40f, 0.42f, 0.20f, 0.20f, SEA); for ((x, y) in listOf(0.08f to 0.16f, 0.66f to 0.16f, 0.08f to 0.64f, 0.66f to 0.64f)) { k.rect(x, y, 0.26f, 0.24f, 0xFF2F6B4A.toInt()); k.rect(x + 0.05f, y + 0.05f, 0.16f, 0.14f, 0xFFF59BBB.toInt()) } }
            "broken" -> { goldMirror(k, 0.16f, 0.04f, 0.68f, 0.90f); k.line(0.5f, 0.44f, 0.28f, 0.16f, 0.025f, C.INK); k.line(0.5f, 0.44f, 0.72f, 0.20f, 0.025f, C.INK); k.line(0.5f, 0.44f, 0.30f, 0.76f, 0.025f, C.INK); k.line(0.5f, 0.44f, 0.70f, 0.80f, 0.025f, C.INK); k.line(0.5f, 0.44f, 0.76f, 0.48f, 0.025f, C.INK) }
            "dirty" -> { k.poly(C.WHITE, 0.28f, 0.16f, 0.72f, 0.16f, 0.74f, 0.90f, 0.26f, 0.90f); k.poly(C.WHITE, 0.28f, 0.16f, 0.06f, 0.40f, 0.18f, 0.50f, 0.32f, 0.36f); k.poly(C.WHITE, 0.72f, 0.16f, 0.94f, 0.40f, 0.82f, 0.50f, 0.68f, 0.36f); for ((x, y) in listOf(0.34f to 0.34f, 0.52f to 0.50f, 0.34f to 0.66f, 0.60f to 0.72f)) { k.oval(x, y, 0.14f, 0.11f, CHOC); k.oval(x + 0.11f, y + 0.08f, 0.06f, 0.05f, CHOC) } }
            "clean" -> { k.poly(C.WHITE, 0.28f, 0.16f, 0.72f, 0.16f, 0.74f, 0.90f, 0.26f, 0.90f); k.poly(C.WHITE, 0.28f, 0.16f, 0.06f, 0.40f, 0.18f, 0.50f, 0.32f, 0.36f); k.poly(C.WHITE, 0.72f, 0.16f, 0.94f, 0.40f, 0.82f, 0.50f, 0.68f, 0.36f); starShape(k, 0.40f, 0.44f, 0.09f, GOLD); starShape(k, 0.60f, 0.62f, 0.12f, GOLD); starShape(k, 0.88f, 0.16f, 0.09f, GOLD) }
            "soap" -> { k.rr(0.10f, 0.46f, 0.70f, 0.38f, 0.14f, 0xFFF59BBB.toInt()); k.rr(0.18f, 0.52f, 0.54f, 0.14f, 0.07f, 0xFFFBC3D6.toInt()); for ((x, y, r) in listOf(Triple(0.60f, 0.24f, 0.22f), Triple(0.36f, 0.16f, 0.16f), Triple(0.80f, 0.12f, 0.14f), Triple(0.20f, 0.30f, 0.12f))) { k.oval(x, y, r, r, 0xFFBFE3F7.toInt()); k.oval(x + r * 0.2f, y + r * 0.2f, r * 0.25f, r * 0.25f, C.WHITE) } }
            "sponge" -> { k.rr(0.08f, 0.32f, 0.84f, 0.46f, 0.08f, YELLOW); k.rect(0.08f, 0.64f, 0.84f, 0.14f, C.GREEN); for ((x, y) in listOf(0.18f to 0.40f, 0.36f to 0.50f, 0.54f to 0.38f, 0.72f to 0.48f, 0.28f to 0.56f)) k.oval(x, y, 0.09f, 0.07f, GOLD_D); for (i in 0 until 3) k.oval(0.24f + i * 0.22f, 0.82f, 0.08f, 0.12f, SEA) }
            "cleaning" -> { goldMirror(k, 0.10f, 0.02f, 0.56f, 0.86f); self(k, "sponge", 0.44f, 0.42f, 0.50f) }
            "wipe" -> { k.text("ABC", 0.34f, 0.40f, 0.34f, C.GREY); k.poly(C.WHITE, 0.46f, 0.18f, 0.98f, 0.18f, 0.98f, 0.62f, 0.52f, 0.62f); self(k, "sponge", 0.42f, 0.34f, 0.50f) }
            "backwards" -> { k.poly(C.INK, 0.62f, 0.16f, 0.72f, 0.16f, 0.72f, 0.84f, 0.62f, 0.84f); k.poly(C.INK, 0.72f, 0.16f, 0.72f, 0.26f, 0.36f, 0.26f, 0.36f, 0.16f); k.poly(C.INK, 0.66f, 0.44f, 0.66f, 0.54f, 0.40f, 0.54f, 0.40f, 0.44f); k.poly(C.INK, 0.72f, 0.74f, 0.72f, 0.84f, 0.36f, 0.84f, 0.36f, 0.74f); Draw.arrow(k.p, k.x + 0.16f * k.s, k.y + 0.5f * k.s, 0.24f * k.s, "left", C.RED) }
            "going_to_clean" -> { person(k, 0.24f, 0.96f, 0.80f, C.GREEN); self(k, "sponge", 0.36f, 0.34f, 0.32f); goldMirror(k, 0.66f, 0.10f, 0.32f, 0.70f) }
            "throne" -> { k.rr(0.26f, 0.06f, 0.48f, 0.60f, 0.10f, GOLD); k.rr(0.32f, 0.14f, 0.36f, 0.44f, 0.06f, C.RED); k.rect(0.18f, 0.56f, 0.64f, 0.16f, C.RED_D); k.rect(0.18f, 0.44f, 0.08f, 0.50f, GOLD_D); k.rect(0.74f, 0.44f, 0.08f, 0.50f, GOLD_D); starShape(k, 0.5f, 0.10f, 0.08f, C.RED) }
            "sun_king" -> { for (i in 0 until 12) { val a = Math.toRadians((i * 30).toDouble()); k.line(0.5f, 0.5f, 0.5f + 0.46f * Math.cos(a).toFloat(), 0.5f + 0.46f * Math.sin(a).toFloat(), 0.06f, GOLD_D) }; k.oval(0.22f, 0.22f, 0.56f, 0.56f, GOLD); k.oval(0.37f, 0.40f, 0.07f, 0.08f, C.INK); k.oval(0.56f, 0.40f, 0.07f, 0.08f, C.INK); k.arc(0.5f, 0.52f, 0.13f, 20f, 160f, 0.03f, C.INK) }
            "gold_mirror" -> goldMirror(k, 0.16f, 0.04f, 0.68f, 0.90f)

            // ---- the map of France ----
            "north" -> compass(k, "N")
            "south" -> compass(k, "S")
            "east" -> compass(k, "E")
            "west" -> compass(k, "O")
            "sea" -> { k.rect(0f, 0.06f, 1f, 0.40f, C.SKY); k.oval(0.66f, 0.12f, 0.20f, 0.20f, C.MUSTARD); wave(Icons.K(k.p, k.x, k.y, k.s), 0.46f, SEA); for (i in 0 until 3) k.arc(0.22f + i * 0.28f, 0.66f, 0.10f, 200f, 340f, 0.03f, C.WHITE); k.poly(C.WHITE, 0.30f, 0.20f, 0.30f, 0.44f, 0.14f, 0.44f); k.rect(0.12f, 0.45f, 0.26f, 0.05f, C.RED) }
            "mountain" -> { k.poly(0xFF7F8AA0.toInt(), 0.02f, 0.92f, 0.36f, 0.20f, 0.68f, 0.92f); k.poly(0xFF97A2B8.toInt(), 0.36f, 0.92f, 0.68f, 0.34f, 0.98f, 0.92f); k.poly(C.WHITE, 0.36f, 0.20f, 0.25f, 0.44f, 0.33f, 0.40f, 0.38f, 0.48f, 0.44f, 0.40f, 0.47f, 0.44f); k.poly(C.WHITE, 0.68f, 0.34f, 0.60f, 0.50f, 0.68f, 0.48f, 0.77f, 0.51f) }
            "city" -> { val cs = intArrayOf(0xFF8FA0B8.toInt(), 0xFFC9BFA8.toInt(), 0xFF7F8AA0.toInt(), 0xFFB9A98A.toInt()); for (i in 0 until 4) { val h = 0.50f + (i * 7 % 4) * 0.12f; k.rect(0.04f + i * 0.235f, 0.94f - h, 0.215f, h, cs[i]); for (r in 0 until 4) for (c in 0 until 2) if (0.94f - h + 0.08f + r * 0.14f < 0.84f) k.rect(0.08f + i * 0.235f + c * 0.08f, 0.94f - h + 0.06f + r * 0.14f, 0.05f, 0.07f, 0xFFFFE9A0.toInt()) } }
            "village" -> { k.rect(0f, 0.74f, 1f, 0.22f, LAWN); for ((x, w) in listOf(0.06f to 0.26f, 0.68f to 0.26f)) { k.rect(x, 0.56f, w, 0.26f, CREAM); k.poly(0xFFC96A3A.toInt(), x - 0.03f, 0.57f, x + w / 2f, 0.40f, x + w + 0.03f, 0.57f) }; k.rect(0.40f, 0.42f, 0.20f, 0.40f, STONE); k.poly(0xFF66758C.toInt(), 0.38f, 0.43f, 0.5f, 0.08f, 0.62f, 0.43f); k.rect(0.46f, 0.66f, 0.08f, 0.16f, WOOD_D) }
            "will_visit" -> { person(k, 0.22f, 0.96f, 0.72f, C.RED); sub(k, "suitcase", 0.30f, 0.62f, 0.32f); self(k, "france", 0.52f, 0.04f, 0.46f); Draw.arrow(k.p, k.x + 0.42f * k.s, k.y + 0.40f * k.s, 0.20f * k.s, "right", C.GREEN) }
            "france" -> { k.poly(SEA_D, 0.49f, 0.02f, 0.62f, 0.10f, 0.78f, 0.20f, 0.96f, 0.26f, 0.88f, 0.42f, 0.86f, 0.58f, 0.92f, 0.72f, 0.80f, 0.84f, 0.62f, 0.82f, 0.60f, 0.94f, 0.26f, 0.84f, 0.32f, 0.58f, 0.24f, 0.42f, 0.02f, 0.34f, 0.04f, 0.24f, 0.24f, 0.26f, 0.26f, 0.14f, 0.40f, 0.16f); k.poly(0xFFBFD9A0.toInt(), 0.49f, 0.05f, 0.61f, 0.13f, 0.77f, 0.23f, 0.92f, 0.28f, 0.85f, 0.41f, 0.83f, 0.58f, 0.88f, 0.71f, 0.79f, 0.81f, 0.60f, 0.79f, 0.58f, 0.90f, 0.29f, 0.82f, 0.35f, 0.57f, 0.26f, 0.40f, 0.06f, 0.32f, 0.07f, 0.27f, 0.27f, 0.29f, 0.29f, 0.17f, 0.42f, 0.19f) }
            "romans" -> { k.poly(C.RED, 0.10f, 0.30f, 0.22f, 0.06f, 0.5f, 0.0f, 0.78f, 0.06f, 0.90f, 0.30f, 0.70f, 0.20f, 0.30f, 0.20f); k.oval(0.28f, 0.22f, 0.44f, 0.46f, SKIN); k.poly(SILVER_D, 0.20f, 0.42f, 0.24f, 0.22f, 0.38f, 0.12f, 0.62f, 0.12f, 0.76f, 0.22f, 0.80f, 0.42f); k.poly(SILVER, 0.24f, 0.36f, 0.28f, 0.22f, 0.40f, 0.15f, 0.60f, 0.15f, 0.72f, 0.22f, 0.76f, 0.36f); k.poly(SILVER_D, 0.20f, 0.40f, 0.31f, 0.40f, 0.36f, 0.64f, 0.24f, 0.58f); k.poly(SILVER_D, 0.80f, 0.40f, 0.69f, 0.40f, 0.64f, 0.64f, 0.76f, 0.58f)
                k.oval(0.39f, 0.45f, 0.06f, 0.07f, C.INK); k.oval(0.55f, 0.45f, 0.06f, 0.07f, C.INK); k.rect(0.45f, 0.59f, 0.10f, 0.025f, C.RED_D); k.rr(0.18f, 0.70f, 0.64f, 0.26f, 0.08f, C.RED); k.rr(0.32f, 0.70f, 0.36f, 0.26f, 0.05f, SILVER) }
            "stone" -> { k.poly(STONE_D, 0.08f, 0.80f, 0.14f, 0.40f, 0.36f, 0.20f, 0.70f, 0.24f, 0.92f, 0.52f, 0.88f, 0.82f); k.poly(STONE, 0.14f, 0.74f, 0.19f, 0.43f, 0.38f, 0.26f, 0.67f, 0.29f, 0.84f, 0.52f, 0.80f, 0.74f); k.line(0.40f, 0.36f, 0.52f, 0.50f, 0.025f, STONE_D); k.line(0.52f, 0.50f, 0.48f, 0.62f, 0.025f, STONE_D) }
            "build" -> { for (r in 0 until 3) for (c in 0 until (3 - r)) k.rect(0.10f + c * 0.25f + r * 0.12f, 0.72f - r * 0.22f, 0.23f, 0.20f, if ((r + c) % 2 == 0) STONE else STONE_D); k.line(0.80f, 0.92f, 0.80f, 0.40f, 0.05f, WOOD_D); k.rect(0.68f, 0.30f, 0.26f, 0.13f, SILVER_D); Draw.arrow(k.p, k.x + 0.52f * k.s, k.y + 0.14f * k.s, 0.22f * k.s, "up", C.GREEN) }
            "old" -> { person(k, 0.42f, 0.96f, 0.82f, C.INK2, 0xFFE4E7EF.toInt()); k.oval(0.31f, 0.27f, 0.22f, 0.14f, C.WHITE); k.line(0.72f, 0.96f, 0.72f, 0.50f, 0.045f, WOOD_D); k.arc(0.65f, 0.50f, 0.07f, 180f, 360f, 0.045f, WOOD_D) }
            "solid" -> { for (r in 0 until 3) for (c in 0 until 3) k.rect(0.10f + c * 0.27f, 0.20f + r * 0.24f, 0.25f, 0.22f, if ((r + c) % 2 == 0) STONE else STONE_D); k.oval(0.56f, 0.56f, 0.38f, 0.38f, C.GREEN); sub(k, "check", 0.64f, 0.64f, 0.22f, C.WHITE) }
            "long_ago" -> { k.poly(WOOD_D, 0.18f, 0.06f, 0.82f, 0.06f, 0.82f, 0.13f, 0.18f, 0.13f); k.poly(WOOD_D, 0.18f, 0.87f, 0.82f, 0.87f, 0.82f, 0.94f, 0.18f, 0.94f); k.poly(0xFFD3ECFB.toInt(), 0.24f, 0.13f, 0.76f, 0.13f, 0.54f, 0.50f, 0.76f, 0.87f, 0.24f, 0.87f, 0.46f, 0.50f); k.poly(SAND, 0.34f, 0.28f, 0.66f, 0.28f, 0.52f, 0.50f, 0.48f, 0.50f); k.poly(SAND, 0.28f, 0.85f, 0.5f, 0.64f, 0.72f, 0.85f) }
            "canoe" -> { k.rect(0f, 0.62f, 1f, 0.32f, SEA); k.poly(C.RED, 0.04f, 0.48f, 0.18f, 0.54f, 0.82f, 0.54f, 0.96f, 0.48f, 0.84f, 0.74f, 0.16f, 0.74f); person(k, 0.46f, 0.72f, 0.46f, C.MUSTARD); k.line(0.30f, 0.18f, 0.72f, 0.76f, 0.035f, WOOD_D); k.oval(0.67f, 0.70f, 0.12f, 0.18f, WOOD) }
            "bank" -> { k.rect(0f, 0.06f, 0.52f, 0.88f, LAWN); k.poly(SAND, 0.44f, 0.06f, 0.60f, 0.06f, 0.54f, 0.40f, 0.62f, 0.70f, 0.54f, 0.94f, 0.42f, 0.94f); k.poly(SEA, 0.58f, 0.06f, 1f, 0.06f, 1f, 0.94f, 0.54f, 0.94f, 0.62f, 0.70f, 0.54f, 0.40f); sub(k, "tree", 0.02f, 0.16f, 0.40f); for (i in 0 until 3) k.line(0.70f, 0.26f + i * 0.22f, 0.88f, 0.26f + i * 0.22f, 0.03f, 0xFF9CCBE6.toInt()) }
            "roman_bridge" -> { k.rect(0f, 0.80f, 1f, 0.16f, SEA); k.rect(0.02f, 0.14f, 0.96f, 0.68f, STONE); for (i in 0 until 8) k.rr(0.05f + i * 0.115f, 0.19f, 0.07f, 0.12f, 0.03f, C.SKY); for (i in 0 until 4) k.rr(0.06f + i * 0.23f, 0.36f, 0.17f, 0.20f, 0.08f, C.SKY); for (i in 0 until 3) k.rr(0.07f + i * 0.30f, 0.60f, 0.24f, 0.30f, 0.10f, if (i == 1) SEA else C.SKY) }

            // ---- the train and the cathedral ----
            "train" -> trainFront(k, BLUE)
            "platform" -> { k.rect(0f, 0.60f, 0.52f, 0.36f, STONE); k.rect(0.46f, 0.60f, 0.06f, 0.36f, YELLOW); k.line(0.64f, 0.60f, 0.64f, 0.96f, 0.04f, SILVER_D); k.line(0.88f, 0.60f, 0.88f, 0.96f, 0.04f, SILVER_D); for (i in 0 until 4) k.line(0.58f, 0.64f + i * 0.09f, 0.94f, 0.64f + i * 0.09f, 0.03f, WOOD_D); k.rr(0.18f, 0.06f, 0.64f, 0.34f, 0.04f, 0xFF1D2B53.toInt()); k.text("VOIE 3", 0.5f, 0.23f, 0.17f, C.WHITE) }
            "one_way" -> { ticket(k, 0.08f, 0.20f, 0.84f, 0xFFF2C9A0.toInt()); Draw.arrow(k.p, k.x + 0.5f * k.s, k.y + 0.44f * k.s, 0.36f * k.s, "right", C.RED) }
            "return_ticket" -> { ticket(k, 0.08f, 0.20f, 0.84f, 0xFFF2C9A0.toInt()); Draw.arrow(k.p, k.x + 0.5f * k.s, k.y + 0.34f * k.s, 0.24f * k.s, "right", C.RED); Draw.arrow(k.p, k.x + 0.5f * k.s, k.y + 0.55f * k.s, 0.24f * k.s, "left", BLUE) }
            "next_train" -> { trainFront(Icons.K(k.p, k.x, k.y + 0.22f * k.s, k.s * 0.74f), BLUE); sub(k, "clock:8", 0.56f, 0.02f, 0.42f) }
            "direct" -> { k.line(0.10f, 0.50f, 0.80f, 0.50f, 0.08f, C.GREEN); k.oval(0.02f, 0.41f, 0.18f, 0.18f, C.INK); k.oval(0.80f, 0.41f, 0.18f, 0.18f, C.INK); k.arc(0.5f, 0.46f, 0.30f, 200f, 340f, 0.04f, C.GREEN); k.poly(C.GREEN, 0.72f, 0.26f, 0.86f, 0.38f, 0.70f, 0.42f) }
            "late" -> { k.oval(0.10f, 0.10f, 0.72f, 0.72f, C.INK); k.oval(0.16f, 0.16f, 0.60f, 0.60f, C.WHITE); k.line(0.46f, 0.46f, 0.46f, 0.24f, 0.05f, C.INK); k.line(0.46f, 0.46f, 0.62f, 0.56f, 0.05f, C.INK); k.oval(0.56f, 0.56f, 0.40f, 0.40f, C.RED); k.text("+20", 0.76f, 0.765f, 0.17f, C.WHITE) }
            "train_leaving" -> { k.rr(0.16f, 0.30f, 0.80f, 0.42f, 0.12f, BLUE); for (i in 0 until 3) k.rr(0.26f + i * 0.17f, 0.38f, 0.13f, 0.14f, 0.02f, C.SKY); k.rr(0.78f, 0.38f, 0.14f, 0.14f, 0.05f, C.SKY); k.rect(0.16f, 0.58f, 0.80f, 0.05f, C.WHITE); for (x in listOf(0.28f, 0.44f, 0.68f, 0.84f)) k.oval(x - 0.05f, 0.68f, 0.10f, 0.10f, C.INK); for (i in 0 until 3) k.line(0f, 0.40f + i * 0.12f, 0.12f, 0.40f + i * 0.12f, 0.03f, C.GREY); k.line(0f, 0.80f, 1f, 0.80f, 0.03f, SILVER_D) }
            "stained_glass" -> { k.rr(0.18f, 0.04f, 0.64f, 0.92f, 0.30f, C.INK); val cs = intArrayOf(0xFF2F5FC8.toInt(), C.RED, 0xFF2F5FC8.toInt(), GOLD, C.GREEN, 0xFF2F5FC8.toInt()); for (r in 0 until 6) for (c in 0 until 3) k.rect(0.25f + c * 0.175f, 0.16f + r * 0.125f, 0.15f, 0.10f, cs[(r * 2 + c) % 6]); k.oval(0.38f, 0.06f, 0.24f, 0.10f, 0xFF2F5FC8.toInt()) }
            "statue_hand" -> { statue(k, 0.40f, 0.96f, 0.90f); k.rect(0.58f, 0.46f, 0.26f, 0.18f, C.WHITE); k.ring(0.58f, 0.46f, 0.26f, 0.18f, 0.01f, 0.015f, C.INK); k.line(0.62f, 0.52f, 0.80f, 0.52f, 0.015f, C.INK); k.line(0.62f, 0.58f, 0.74f, 0.58f, 0.015f, C.INK) }
            "hand_part" -> { k.rr(0.28f, 0.40f, 0.44f, 0.40f, 0.10f, SKIN); for (i in 0 until 4) k.rr(0.28f + i * 0.113f, 0.12f + (if (i == 0 || i == 3) 0.08f else 0f), 0.10f, 0.42f, 0.05f, SKIN); k.rr(0.12f, 0.42f, 0.24f, 0.11f, 0.05f, SKIN); k.rect(0.30f, 0.78f, 0.40f, 0.18f, BLUE) }
            "labyrinth" -> { k.oval(0.04f, 0.04f, 0.92f, 0.92f, STONE); val g = 0xFF6B6252.toInt(); for (i in 0 until 4) k.arc(0.5f, 0.5f, 0.42f - i * 0.10f, if (i % 2 == 0) 100f else 280f, if (i % 2 == 0) 430f else 610f, 0.035f, g); k.oval(0.43f, 0.43f, 0.14f, 0.14f, C.RED) }
            "keep_watch" -> { sub(k, "guardian", 0.0f, 0.10f, 0.62f); k.oval(0.52f, 0.28f, 0.46f, 0.28f, C.INK); k.oval(0.545f, 0.305f, 0.41f, 0.23f, C.WHITE); k.oval(0.67f, 0.32f, 0.18f, 0.20f, BLUE); k.oval(0.72f, 0.38f, 0.08f, 0.08f, C.INK) }
            "careful" -> { sub(k, "warning", 0.10f, 0.02f, 0.80f); k.oval(0.24f, 0.80f, 0.20f, 0.12f, C.INK); k.oval(0.56f, 0.80f, 0.20f, 0.12f, C.INK); k.oval(0.31f, 0.82f, 0.07f, 0.08f, C.WHITE); k.oval(0.63f, 0.82f, 0.07f, 0.08f, C.WHITE) }
            "word" -> { k.rr(0.06f, 0.30f, 0.88f, 0.40f, 0.05f, C.WHITE); k.ring(0.06f, 0.30f, 0.88f, 0.40f, 0.05f, 0.03f, C.INK); k.text("mot", 0.5f, 0.50f, 0.32f, C.INK) }
            "chartres" -> { for (x in listOf(0.16f, 0.62f)) { k.rect(x, 0.42f, 0.22f, 0.50f, STONE); k.poly(0xFF66758C.toInt(), x - 0.02f, 0.43f, x + 0.11f, if (x < 0.5f) 0.10f else 0.02f, x + 0.24f, 0.43f) }; k.rect(0.38f, 0.50f, 0.24f, 0.42f, STONE); k.oval(0.41f, 0.54f, 0.18f, 0.18f, 0xFF2F5FC8.toInt()); k.rr(0.44f, 0.76f, 0.12f, 0.18f, 0.05f, WOOD_D) }
            "shell_grey", "shell" -> { val c = if (name == "shell") 0xFFF3B9A0.toInt() else 0xFFB9C0CC.toInt(); k.poly(shade(c, 0.8f), 0.5f, 0.92f, 0.06f, 0.44f, 0.20f, 0.20f, 0.5f, 0.10f, 0.80f, 0.20f, 0.94f, 0.44f); k.poly(c, 0.5f, 0.86f, 0.11f, 0.44f, 0.23f, 0.24f, 0.5f, 0.15f, 0.77f, 0.24f, 0.89f, 0.44f); for (i in 0 until 5) k.line(0.5f, 0.84f, 0.20f + i * 0.15f, 0.26f, 0.018f, shade(c, 0.75f)); k.rect(0.40f, 0.84f, 0.20f, 0.08f, shade(c, 0.8f)) }
            "guitar_string" -> { for (i in 0 until 3) k.ring(0.16f + i * 0.05f, 0.18f + i * 0.05f, 0.62f - i * 0.10f, 0.62f - i * 0.10f, 0.31f - i * 0.05f, 0.02f, SILVER_D); k.line(0.76f, 0.40f, 0.96f, 0.10f, 0.02f, SILVER_D); k.oval(0.92f, 0.05f, 0.07f, 0.07f, GOLD) }
            "music_sheet" -> { k.rect(0.16f, 0.06f, 0.68f, 0.88f, C.WHITE); k.ring(0.16f, 0.06f, 0.68f, 0.88f, 0.01f, 0.015f, C.GREY); for (r in 0 until 3) for (i in 0 until 4) k.line(0.22f, 0.18f + r * 0.27f + i * 0.04f, 0.78f, 0.18f + r * 0.27f + i * 0.04f, 0.01f, C.GREY); note(k, 0.30f, 0.12f, 0.20f, C.INK); note(k, 0.54f, 0.40f, 0.20f, C.INK); note(k, 0.34f, 0.66f, 0.20f, C.INK) }
            "timetable" -> { k.rr(0.06f, 0.10f, 0.88f, 0.76f, 0.04f, C.WHITE); k.ring(0.06f, 0.10f, 0.88f, 0.76f, 0.04f, 0.02f, C.INK2); k.rect(0.06f, 0.10f, 0.88f, 0.16f, BLUE); for (i in 0 until 4) { k.line(0.12f, 0.37f + i * 0.12f, 0.46f, 0.37f + i * 0.12f, 0.025f, if (i == 2) C.RED else C.GREY); k.line(0.60f, 0.37f + i * 0.12f, 0.86f, 0.37f + i * 0.12f, 0.025f, C.INK2) }; k.line(0.10f, 0.66f, 0.50f, 0.66f, 0.02f, C.RED) }

            // ---- the sea ----
            "beach" -> { k.rect(0f, 0.04f, 1f, 0.36f, C.SKY); k.rect(0f, 0.38f, 1f, 0.22f, SEA); k.rect(0f, 0.58f, 1f, 0.38f, SAND); k.poly(C.RED, 0.22f, 0.56f, 0.46f, 0.32f, 0.72f, 0.54f); k.poly(C.WHITE, 0.38f, 0.54f, 0.46f, 0.32f, 0.56f, 0.54f); k.line(0.46f, 0.36f, 0.50f, 0.88f, 0.03f, WOOD_D) }
            "sand" -> { k.poly(SAND_D, 0.04f, 0.88f, 0.34f, 0.42f, 0.62f, 0.42f, 0.96f, 0.88f); k.poly(SAND, 0.10f, 0.86f, 0.36f, 0.47f, 0.60f, 0.47f, 0.90f, 0.86f); for ((x, y) in listOf(0.40f to 0.58f, 0.54f to 0.66f, 0.34f to 0.74f, 0.66f to 0.78f, 0.48f to 0.80f)) k.oval(x, y, 0.03f, 0.03f, SAND_D); k.poly(C.RED, 0.62f, 0.08f, 0.86f, 0.18f, 0.74f, 0.50f, 0.54f, 0.40f); k.line(0.74f, 0.14f, 0.82f, 0.0f, 0.04f, C.RED_D) }
            "sea_wave" -> { k.rect(0f, 0.72f, 1f, 0.24f, SEA_D); k.poly(SEA, 0f, 0.74f, 0.10f, 0.40f, 0.34f, 0.14f, 0.66f, 0.12f, 0.88f, 0.32f, 0.70f, 0.28f, 0.56f, 0.38f, 0.54f, 0.58f, 0.70f, 0.74f); k.oval(0.60f, 0.08f, 0.18f, 0.14f, C.WHITE); k.oval(0.74f, 0.16f, 0.18f, 0.14f, C.WHITE); k.oval(0.80f, 0.28f, 0.12f, 0.10f, C.WHITE) }
            "high_tide" -> { mont(k, 0.62f, 0.52f); wave(k, 0.60f, SEA); Draw.arrow(k.p, k.x + 0.88f * k.s, k.y + 0.32f * k.s, 0.22f * k.s, "up", C.RED) }
            "low_tide" -> { mont(k, 0.66f, 0.54f); k.rect(0f, 0.64f, 1f, 0.20f, SAND); wave(k, 0.88f, SEA); Draw.arrow(k.p, k.x + 0.88f * k.s, k.y + 0.32f * k.s, 0.22f * k.s, "down", C.RED) }
            "sea_rising" -> { k.rect(0f, 0.40f, 1f, 0.30f, SAND); wave(k, 0.62f, SEA); person(k, 0.34f, 0.62f, 0.50f, C.RED); Draw.arrow(k.p, k.x + 0.74f * k.s, k.y + 0.34f * k.s, 0.32f * k.s, "up", SEA_D) }
            "barefoot" -> { for (s in 0 until 2) { val x = 0.12f + s * 0.42f; k.oval(x, 0.34f, 0.28f, 0.34f, SKIN); k.oval(x + 0.04f, 0.58f, 0.20f, 0.28f, SKIN); for (i in 0 until 5) k.oval(x + 0.01f + i * 0.055f, 0.24f + (if (s == 0) (4 - i) else i) * 0.018f, 0.07f, 0.09f, SKIN) } }
            "bay_guide" -> { person(k, 0.44f, 0.96f, 0.84f, C.MUSTARD, WOOD_D, SKIN); k.rr(0.31f, 0.06f, 0.28f, 0.09f, 0.03f, C.RED); k.line(0.76f, 0.96f, 0.76f, 0.22f, 0.04f, WOOD_D) }
            "follow" -> { person(k, 0.72f, 0.84f, 0.62f, C.MUSTARD); person(k, 0.24f, 0.84f, 0.54f, C.RED); for (i in 0 until 2) k.oval(0.40f + i * 0.10f, 0.84f, 0.07f, 0.04f, C.GREY); Draw.arrow(k.p, k.x + 0.48f * k.s, k.y + 0.30f * k.s, 0.24f * k.s, "right", C.GREEN) }
            "follow_me" -> { bubble(k, 0.36f, 0.02f, 0.60f, 0.40f); Draw.arrow(k.p, k.x + 0.66f * k.s, k.y + 0.22f * k.s, 0.26f * k.s, "right", C.GREEN); person(k, 0.30f, 0.96f, 0.70f, C.MUSTARD) }
            "danger" -> { k.poly(C.RED, 0.5f, 0.06f, 0.96f, 0.88f, 0.04f, 0.88f); k.poly(C.WHITE, 0.5f, 0.22f, 0.83f, 0.80f, 0.17f, 0.80f); k.rr(0.455f, 0.38f, 0.09f, 0.24f, 0.04f, C.INK); k.oval(0.45f, 0.66f, 0.10f, 0.10f, C.INK) }
            "quicksand" -> { k.rect(0f, 0.44f, 1f, 0.52f, SAND); k.oval(0.10f, 0.54f, 0.80f, 0.34f, SAND_D); k.oval(0.20f, 0.60f, 0.60f, 0.22f, 0xFFB89A60.toInt()); for (x in listOf(0.28f, 0.56f)) { k.rect(x + 0.02f, 0.10f, 0.12f, 0.20f, BLUE); k.rr(x, 0.28f, 0.16f, 0.42f, 0.04f, C.RED) }; k.oval(0.24f, 0.66f, 0.24f, 0.08f, SAND_D); k.oval(0.52f, 0.66f, 0.24f, 0.08f, SAND_D); Draw.arrow(k.p, k.x + 0.88f * k.s, k.y + 0.26f * k.s, 0.20f * k.s, "down", C.RED) }
            "slowly" -> { Icons.draw(k.p, "slow", k.x + 0.08f * k.s, k.y + 0.12f * k.s, 0.84f * k.s, 0xFF7A8C4A.toInt()) }
            "crossing" -> { k.rect(0f, 0.26f, 1f, 0.48f, SAND); k.rect(0f, 0.20f, 0.16f, 0.60f, LAWN); k.rect(0.84f, 0.20f, 0.16f, 0.60f, LAWN); for (i in 0 until 5) k.oval(0.20f + i * 0.11f, 0.50f + (i % 2) * 0.06f, 0.07f, 0.045f, SAND_D); Draw.arrow(k.p, k.x + 0.62f * k.s, k.y + 0.40f * k.s, 0.30f * k.s, "right", C.RED) }
            "mont" -> { k.rect(0f, 0.76f, 1f, 0.20f, SAND); mont(k, 0.80f, 0.74f) }
            "footprints" -> { for (i in 0 until 4) { val x = 0.10f + i * 0.21f; val y = 0.66f - i * 0.14f + (i % 2) * 0.12f; k.oval(x, y, 0.17f, 0.10f, SAND_D); k.oval(x + 0.13f, y - 0.02f, 0.06f, 0.05f, SAND_D) } }
            "wind" -> { for (i in 0 until 3) { k.line(0.06f, 0.30f + i * 0.20f, 0.62f + i * 0.04f, 0.30f + i * 0.20f, 0.06f, 0xFF7FB8D9.toInt()); k.arc(0.62f + i * 0.04f, 0.21f + i * 0.20f, 0.09f, -90f, 90f, 0.06f, 0xFF7FB8D9.toInt()) } }

            // ---- letters and the radio ----
            "sentence" -> { for (i in 0 until 3) { k.rr(0.04f + i * 0.32f, 0.36f, 0.28f, 0.24f, 0.03f, C.WHITE); k.ring(0.04f + i * 0.32f, 0.36f, 0.28f, 0.24f, 0.03f, 0.02f, C.INK) }; k.text("Le", 0.18f, 0.48f, 0.17f, C.INK); k.text("chat", 0.50f, 0.48f, 0.13f, C.INK); k.text("dort.", 0.82f, 0.48f, 0.12f, C.INK) }
            "alphabet" -> { val cs = intArrayOf(C.RED, BLUE, C.GREEN); for (i in 0 until 3) { k.rr(0.04f + i * 0.32f, 0.30f, 0.28f, 0.34f, 0.04f, cs[i]); k.text("ABC"[i].toString(), 0.18f + i * 0.32f, 0.475f, 0.25f, C.WHITE) } }
            "first_one" -> { for (i in 0 until 4) { k.rr(0.04f + i * 0.24f, 0.36f, 0.20f, 0.28f, 0.03f, if (i == 0) C.RED else C.GREY_L); k.text("CHAT"[i].toString(), 0.14f + i * 0.24f, 0.505f, 0.19f, if (i == 0) C.WHITE else C.GREY) }; Draw.arrow(k.p, k.x + 0.14f * k.s, k.y + 0.20f * k.s, 0.20f * k.s, "down", C.RED) }
            "last_one" -> { for (i in 0 until 4) { k.rr(0.04f + i * 0.24f, 0.36f, 0.20f, 0.28f, 0.03f, if (i == 3) C.RED else C.GREY_L); k.text("CHAT"[i].toString(), 0.14f + i * 0.24f, 0.505f, 0.19f, if (i == 3) C.WHITE else C.GREY) }; Draw.arrow(k.p, k.x + 0.86f * k.s, k.y + 0.20f * k.s, 0.20f * k.s, "down", C.RED) }
            "order" -> { for (i in 0 until 3) { k.oval(0.06f, 0.08f + i * 0.31f, 0.22f, 0.22f, C.RED); k.text("${i + 1}", 0.17f, 0.19f + i * 0.31f, 0.16f, C.WHITE); k.line(0.38f, 0.19f + i * 0.31f, 0.92f, 0.19f + i * 0.31f, 0.05f, C.INK2) } }
            "tired" -> { k.oval(0.18f, 0.20f, 0.60f, 0.66f, SKIN); k.rr(0.18f, 0.16f, 0.60f, 0.24f, 0.12f, WOOD_D); k.line(0.28f, 0.54f, 0.42f, 0.54f, 0.04f, C.INK); k.line(0.54f, 0.54f, 0.68f, 0.54f, 0.04f, C.INK); k.oval(0.42f, 0.66f, 0.12f, 0.10f, C.RED_D); k.text("z", 0.82f, 0.28f, 0.20f, BLUE); k.text("z", 0.92f, 0.12f, 0.26f, BLUE) }
            "disappointed" -> sub(k, "feel:sad", 0f, 0f, 1f)
            "radio" -> { k.line(0.70f, 0.28f, 0.90f, 0.02f, 0.03f, SILVER_D); k.rr(0.06f, 0.26f, 0.88f, 0.62f, 0.08f, C.RED); k.oval(0.13f, 0.36f, 0.40f, 0.40f, C.INK); k.oval(0.20f, 0.43f, 0.26f, 0.26f, SILVER_D); k.rect(0.60f, 0.38f, 0.26f, 0.14f, CREAM); k.oval(0.62f, 0.60f, 0.10f, 0.10f, GOLD); k.oval(0.76f, 0.60f, 0.10f, 0.10f, GOLD) }
            "song" -> { note(k, 0.08f, 0.24f, 0.56f, C.INK); note(k, 0.50f, 0.06f, 0.44f, C.RED) }
            "singer" -> { person(k, 0.44f, 0.96f, 0.86f, PURPLE, C.INK); mic(Icons.K(k.p, k.x + 0.52f * k.s, k.y + 0.26f * k.s, k.s * 0.30f)); note(k, 0.74f, 0.06f, 0.24f, C.RED) }
            "sing" -> { k.oval(0.10f, 0.22f, 0.56f, 0.64f, SKIN); k.rr(0.10f, 0.18f, 0.56f, 0.22f, 0.11f, WOOD_D); k.arc(0.26f, 0.52f, 0.05f, 180f, 360f, 0.03f, C.INK); k.arc(0.50f, 0.52f, 0.05f, 180f, 360f, 0.03f, C.INK); k.oval(0.28f, 0.60f, 0.20f, 0.18f, C.RED_D); note(k, 0.70f, 0.12f, 0.28f, BLUE); note(k, 0.72f, 0.50f, 0.22f, C.RED) }
            "listen" -> { k.arc(0.5f, 0.46f, 0.34f, 180f, 360f, 0.07f, C.INK); k.rr(0.08f, 0.44f, 0.18f, 0.34f, 0.07f, C.RED); k.rr(0.74f, 0.44f, 0.18f, 0.34f, 0.07f, C.RED); note(k, 0.40f, 0.40f, 0.30f, C.INK) }
            "louder" -> { Icons.draw(k.p, "speaker", k.x, k.y + 0.10f * k.s, 0.76f * k.s, C.INK); k.rect(0.80f, 0.20f, 0.06f, 0.20f, C.GREEN); k.rect(0.73f, 0.27f, 0.20f, 0.06f, C.GREEN) }
            "avenue" -> { k.rect(0f, 0f, 1f, 0.42f, C.SKY); k.rect(0f, 0.40f, 1f, 0.56f, STONE); k.poly(ROAD, 0.42f, 0.40f, 0.58f, 0.40f, 0.94f, 0.96f, 0.06f, 0.96f); k.line(0.5f, 0.46f, 0.5f, 0.56f, 0.02f, C.WHITE); k.line(0.5f, 0.66f, 0.5f, 0.86f, 0.03f, C.WHITE); sub(k, "arc", 0.36f, 0.12f, 0.28f); sub(k, "tree", -0.04f, 0.18f, 0.38f); sub(k, "tree", 0.66f, 0.18f, 0.38f) }
            "understood" -> { k.oval(0.24f, 0.06f, 0.52f, 0.56f, YELLOW); k.rect(0.38f, 0.58f, 0.24f, 0.16f, SILVER_D); k.rect(0.42f, 0.74f, 0.16f, 0.08f, C.INK); k.line(0.42f, 0.52f, 0.46f, 0.32f, 0.025f, GOLD_D); k.line(0.58f, 0.52f, 0.54f, 0.32f, 0.025f, GOLD_D); for ((x0, y0, x1, y1) in listOf(listOf(0.12f, 0.12f, 0.02f, 0.04f), listOf(0.88f, 0.12f, 0.98f, 0.04f), listOf(0.10f, 0.36f, 0f, 0.36f), listOf(0.90f, 0.36f, 1f, 0.36f))) k.line(x0, y0, x1, y1, 0.04f, C.MUSTARD) }
            "will_find" -> { person(k, 0.26f, 0.96f, 0.70f, C.RED); sub(k, "loupe", 0.36f, 0.30f, 0.40f); starShape(k, 0.82f, 0.22f, 0.15f, GOLD); Draw.arrow(k.p, k.x + 0.56f * k.s, k.y + 0.20f * k.s, 0.20f * k.s, "right", C.GREEN) }
            "field" -> { k.rect(0f, 0.04f, 1f, 0.40f, C.SKY); k.oval(0.70f, 0.08f, 0.20f, 0.20f, C.MUSTARD); k.rect(0f, 0.44f, 1f, 0.52f, 0xFFE0C050.toInt()); for (i in 0 until 6) k.line(0.5f, 0.44f, 0.02f + i * 0.192f, 0.95f, 0.02f, 0xFFB99A30.toInt()) }
            "message" -> { k.rr(0.10f, 0.14f, 0.80f, 0.66f, 0.03f, C.WHITE); k.ring(0.10f, 0.14f, 0.80f, 0.66f, 0.03f, 0.02f, C.INK2); for (i in 0 until 3) k.line(0.20f, 0.32f + i * 0.14f, 0.80f - i * 0.12f, 0.32f + i * 0.14f, 0.03f, BLUE); k.text("!", 0.80f, 0.66f, 0.22f, C.RED) }

            // ---- the trap and the concert ----
            "plan_paper" -> { k.rr(0.06f, 0.10f, 0.88f, 0.78f, 0.03f, CREAM); k.ring(0.06f, 0.10f, 0.88f, 0.78f, 0.03f, 0.02f, WOOD_D); k.line(0.18f, 0.76f, 0.36f, 0.46f, 0.03f, BLUE); k.line(0.36f, 0.46f, 0.60f, 0.60f, 0.03f, BLUE); k.line(0.60f, 0.60f, 0.76f, 0.28f, 0.03f, BLUE); k.oval(0.13f, 0.70f, 0.10f, 0.10f, C.GREEN); sub(k, "cross", 0.67f, 0.17f, 0.18f, C.RED) }
            "hide" -> { person(k, 0.62f, 0.90f, 0.70f, C.RED); k.rr(0.10f, 0.36f, 0.50f, 0.56f, 0.10f, 0xFF2F6B4A.toInt()); for ((x, y) in listOf(0.16f to 0.44f, 0.36f to 0.52f, 0.22f to 0.68f, 0.42f to 0.74f)) k.oval(x, y, 0.14f, 0.12f, 0xFF3A7A5A.toInt()) }
            "wait_for" -> { person(k, 0.36f, 0.96f, 0.82f, BLUE); sub(k, "clock:?", 0.54f, 0.04f, 0.44f) }
            "opposite" -> { k.rect(0.40f, 0f, 0.20f, 1f, ROAD); for (i in 0 until 4) k.rect(0.485f, 0.06f + i * 0.25f, 0.03f, 0.12f, C.WHITE); k.rect(0.02f, 0.30f, 0.32f, 0.44f, C.RED); k.poly(C.RED_D, 0f, 0.31f, 0.18f, 0.12f, 0.36f, 0.31f); k.rect(0.66f, 0.30f, 0.32f, 0.44f, BLUE); k.poly(shade(BLUE), 0.64f, 0.31f, 0.82f, 0.12f, 1f, 0.31f) }
            "ready_man" -> { person(k, 0.40f, 0.96f, 0.84f, BLUE); sub(k, "check", 0.58f, 0.10f, 0.38f, C.GREEN) }
            "i_will" -> { person(k, 0.24f, 0.96f, 0.74f, C.RED); person(k, 0.76f, 0.96f, 0.74f, BLUE); Draw.arrow(k.p, k.x + 0.38f * k.s, k.y + 0.14f * k.s, 0.22f * k.s, "right", C.RED); Draw.arrow(k.p, k.x + 0.90f * k.s, k.y + 0.14f * k.s, 0.18f * k.s, "right", BLUE) }
            "concert" -> { k.rect(0f, 0f, 1f, 0.70f, C.NIGHT); k.poly(0x55FFE9A0, 0.18f, 0f, 0.26f, 0f, 0.64f, 0.70f, 0.30f, 0.70f); k.poly(0x55FFE9A0, 0.74f, 0f, 0.82f, 0f, 0.70f, 0.70f, 0.36f, 0.70f); k.rect(0f, 0.66f, 1f, 0.08f, WOOD_D); person(k, 0.5f, 0.66f, 0.46f, C.RED); for (i in 0 until 6) k.oval(0.02f + i * 0.165f, 0.80f, 0.14f, 0.16f, C.INK2) }
            "guitar" -> guitar(k)
            "microphone" -> mic(k)
            "audience" -> { val cs = intArrayOf(C.RED, GOLD, C.GREEN, BLUE, PURPLE); for (r in 0 until 2) for (i in 0 until (4 + r)) { val x = (if (r == 0) 0.14f else 0.02f) + i * 0.20f; k.oval(x + 0.02f, 0.24f + r * 0.30f, 0.14f, 0.16f, SKIN); k.rr(x, 0.40f + r * 0.30f, 0.18f, 0.24f, 0.05f, cs[(i + r * 2) % 5]) } }
            "timid" -> sub(k, "feel:shy", 0f, 0f, 1f)
            "invite" -> { k.rr(0.10f, 0.18f, 0.80f, 0.56f, 0.03f, CREAM); k.ring(0.10f, 0.18f, 0.80f, 0.56f, 0.03f, 0.025f, GOLD_D); k.text("Venez !", 0.5f, 0.46f, 0.19f, C.RED); starShape(k, 0.80f, 0.76f, 0.12f, GOLD) }
            "surprise" -> { k.rr(0.20f, 0.50f, 0.60f, 0.44f, 0.03f, BLUE); k.poly(shade(BLUE, 0.8f), 0.14f, 0.50f, 0.04f, 0.30f, 0.56f, 0.38f, 0.60f, 0.50f); starShape(k, 0.5f, 0.22f, 0.14f, GOLD); starShape(k, 0.78f, 0.34f, 0.08f, C.RED); starShape(k, 0.30f, 0.12f, 0.07f, C.GREEN); k.rect(0.45f, 0.50f, 0.10f, 0.44f, GOLD) }
            "will_sing" -> { hatMan(k, 0.30f, 0.98f, 0.76f); mic(Icons.K(k.p, k.x + 0.46f * k.s, k.y + 0.32f * k.s, k.s * 0.30f)); note(k, 0.72f, 0.08f, 0.26f, C.RED) }
            "stage_sheet" -> { k.poly(0xFFE4E7EF.toInt(), 0.04f, 0.90f, 0.12f, 0.40f, 0.30f, 0.24f, 0.52f, 0.34f, 0.72f, 0.16f, 0.90f, 0.40f, 0.96f, 0.90f); k.line(0.30f, 0.26f, 0.26f, 0.88f, 0.02f, SILVER); k.line(0.52f, 0.36f, 0.54f, 0.88f, 0.02f, SILVER); k.line(0.72f, 0.18f, 0.78f, 0.88f, 0.02f, SILVER); k.text("?", 0.5f, 0.64f, 0.34f, C.RED) }
            "detective_badge" -> { starShape(k, 0.5f, 0.52f, 0.48f, GOLD_D); starShape(k, 0.5f, 0.52f, 0.41f, GOLD); k.oval(0.32f, 0.36f, 0.36f, 0.36f, C.WHITE); k.text("RITZ", 0.5f, 0.54f, 0.14f, C.INK) }
            else -> return false
        }
        return true
    }
}
