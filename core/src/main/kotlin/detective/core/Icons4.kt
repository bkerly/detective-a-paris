package detective.core

/**
 * Pictures for the words of chapter 4 (the park, letters, Christmas, the
 * market, spy gear, cakes and roofs, the family, the cake of kings). Drawn in
 * code on a unit square, like the other icon files. Chapter 5 is in Icons5.
 */
object Icons4 {
    private val SKIN = 0xFFF2C9A0.toInt()
    private val SKIN_D = 0xFFD9A77A.toInt()
    private val WOOD = 0xFFB07A3F.toInt()
    private val WOOD_D = 0xFF7A5226.toInt()
    private val GOLD = 0xFFF2C14E.toInt()
    private val GOLD_D = 0xFFC98A14.toInt()
    private val SILVER = 0xFFC9CED8.toInt()
    private val SILVER_D = 0xFF8A8FA0.toInt()
    private val BLUE = 0xFF3F6DB5.toInt()
    private val PURPLE = 0xFF7C3F8C.toInt()
    private val FIR = 0xFF2F6B4A.toInt()
    private val FIR_L = 0xFF3F8A60.toInt()
    private val LAWN = 0xFF8FBF7A.toInt()
    private val SNOW = 0xFFEAF1F8.toInt()
    private val CHOC = 0xFF6B4226.toInt()
    private val CHOC_D = 0xFF4A2C18.toInt()
    private val CREAM = 0xFFFBF1DC.toInt()
    private val STONE = 0xFFB9B4A8.toInt()
    private val ZINC = 0xFF8FA0B8.toInt()
    private val ZINC_D = 0xFF66758C.toInt()
    private val PASTRY = 0xFFE0A552.toInt()
    private val PASTRY_D = 0xFFB97A2C.toInt()
    private val SEA = 0xFF4F9AC8.toInt()
    private val YELLOW_POST = 0xFFF7C531.toInt()

    private val NAMES = hashSetOf(
        // the park and the tree
        "park", "bench", "fountain", "merry_go_round", "urgent", "coins_change", "pay_coins", "free_door", "busy_door", "fir", "heard", "fir_star",
        "fir_dressed", "gold_paper", "button_gift",
        // letters
        "envelope", "stamp", "address", "santa", "halo", "toy", "post_office", "postwoman", "mailbox", "send", "walnut", "sack_letters", "seal",
        // the man in red
        "beard", "sack", "boots", "belt", "santa_hat", "gloves", "gloves_green", "saw", "dept_store", "shop_window", "toy_dept", "escalator", "floor3",
        "yesterday", "was_at", "books_dept", "food_dept",
        // the market
        "bauble", "bauble_blue", "garland", "xmas_star", "candle", "ribbon", "ribbon_blue", "hang", "list", "cheaper", "take_it", "bought", "gingerbread",
        "chestnuts", "santon", "lantern", "stolen_lantern", "snow", "sledge", "xmas_market",
        // spy gear
        "spy", "binoculars", "photo_camera", "disguise", "have_you", "stationer", "writing_paper", "pen", "invisible_ink", "lamp_light", "took", "chose",
        "bakery",
        // the cake and the roofs
        "cake", "log_cake", "chocolate", "cream", "small_bell", "trap", "he_took", "roof", "chimney", "window_pane", "ladder", "hear", "went_there",
        "gold_crown", "paw",
        // the family
        "family", "mother", "father", "brother", "sister", "children", "together", "first_xmas", "gave_back", "share", "xmas_eve", "fig", "date_fruit",
        "orange", "nougat", "nuts", "shoes_tree", "give_back2",
        // the cake of kings
        "merry_xmas", "happy_new_year", "good_health", "january", "december", "new_year_day", "you_too", "kings_cake", "slice", "charm", "paper_crown",
        "for_whom", "found_it", "won", "under_table", "rotate"
    )

    fun samples(): List<String> = NAMES.sorted() + Icons5.samples()
    fun knows(name: String): Boolean = NAMES.contains(name) || Icons5.knows(name)

    // ---------- helpers, also used by Icons5 ----------

    internal fun sub(k: Icons.K, name: String, a: Float, b: Float, s: Float, ink: Int = C.INK) = Icons.draw(k.p, name, k.x + a * k.s, k.y + b * k.s, s * k.s, ink)

    internal fun shade(c: Int, f: Float = 0.75f): Int {
        val r = (((c shr 16) and 255) * f).toInt().coerceAtMost(255)
        val g = (((c shr 8) and 255) * f).toInt().coerceAtMost(255)
        val b = ((c and 255) * f).toInt().coerceAtMost(255)
        return (0xFF shl 24) or (r shl 16) or (g shl 8) or b
    }

    internal fun person(k: Icons.K, cx: Float, footY: Float, h: Float, c: Int, hair: Int = WOOD_D, legs: Int = C.INK) {
        val head = h * 0.26f
        k.oval(cx - head / 2f, footY - h, head, head, SKIN)
        k.rr(cx - head / 2f, footY - h - head * 0.05f, head, head * 0.38f, head * 0.2f, hair)
        k.rr(cx - h * 0.17f, footY - h * 0.72f, h * 0.34f, h * 0.44f, 0.03f, c)
        k.rect(cx - h * 0.13f, footY - h * 0.30f, h * 0.10f, h * 0.30f, legs)
        k.rect(cx + h * 0.03f, footY - h * 0.30f, h * 0.10f, h * 0.30f, legs)
    }

    internal fun woman(k: Icons.K, cx: Float, footY: Float, h: Float, dress: Int, hair: Int = WOOD_D) {
        val head = h * 0.24f
        k.oval(cx - head * 0.65f, footY - h - head * 0.08f, head * 1.3f, head * 1.25f, hair)
        k.oval(cx - head / 2f, footY - h, head, head, SKIN)
        k.poly(dress, cx - h * 0.12f, footY - h * 0.74f, cx + h * 0.12f, footY - h * 0.74f, cx + h * 0.26f, footY - h * 0.12f, cx - h * 0.26f, footY - h * 0.12f)
        k.rect(cx - h * 0.10f, footY - h * 0.12f, h * 0.06f, h * 0.12f, SKIN_D)
        k.rect(cx + h * 0.04f, footY - h * 0.12f, h * 0.06f, h * 0.12f, SKIN_D)
    }

    internal fun mouse(k: Icons.K, cx: Float, footY: Float, h: Float, c: Int) {
        val fur = 0xFF9A8F86.toInt()
        k.oval(cx - h * 0.34f, footY - h, h * 0.30f, h * 0.30f, fur); k.oval(cx + h * 0.04f, footY - h, h * 0.30f, h * 0.30f, fur)
        k.oval(cx - h * 0.28f, footY - h * 0.94f, h * 0.18f, h * 0.18f, 0xFFF2A0B0.toInt()); k.oval(cx + h * 0.10f, footY - h * 0.94f, h * 0.18f, h * 0.18f, 0xFFF2A0B0.toInt())
        k.rr(cx - h * 0.20f, footY - h * 0.48f, h * 0.40f, h * 0.48f, 0.05f, c)
        k.oval(cx - h * 0.24f, footY - h * 0.84f, h * 0.48f, h * 0.44f, fur)
        k.oval(cx - h * 0.13f, footY - h * 0.68f, h * 0.07f, h * 0.08f, C.INK); k.oval(cx + h * 0.06f, footY - h * 0.68f, h * 0.07f, h * 0.08f, C.INK)
        k.oval(cx - h * 0.04f, footY - h * 0.56f, h * 0.08f, h * 0.06f, 0xFFF2A0B0.toInt())
    }

    /** A man in a red coat and a white beard. [glove] is the colour of his gloves; [bag] draws his sack. */
    internal fun santa(k: Icons.K, cx: Float, footY: Float, h: Float, glove: Int, bag: Boolean = false, scarf: Int = 0, boots: Int = C.INK, hat: Int = C.RED) {
        if (bag) k.oval(cx + h * 0.02f, footY - h * 0.74f, h * 0.44f, h * 0.52f, WOOD)
        k.rect(cx - h * 0.15f, footY - h * 0.20f, h * 0.12f, h * 0.20f, boots); k.rect(cx + h * 0.03f, footY - h * 0.20f, h * 0.12f, h * 0.20f, boots)
        k.rr(cx - h * 0.22f, footY - h * 0.66f, h * 0.44f, h * 0.50f, h * 0.08f, C.RED)
        k.rect(cx - h * 0.22f, footY - h * 0.20f, h * 0.44f, h * 0.06f, C.WHITE)
        k.rect(cx - h * 0.22f, footY - h * 0.40f, h * 0.44f, h * 0.07f, C.INK); k.rect(cx - h * 0.05f, footY - h * 0.41f, h * 0.10f, h * 0.09f, GOLD)
        k.line(cx - h * 0.19f, footY - h * 0.58f, cx - h * 0.30f, footY - h * 0.36f, h * 0.11f, C.RED); k.line(cx + h * 0.19f, footY - h * 0.58f, cx + h * 0.30f, footY - h * 0.36f, h * 0.11f, C.RED)
        k.oval(cx - h * 0.38f, footY - h * 0.40f, h * 0.16f, h * 0.15f, glove); k.oval(cx + h * 0.22f, footY - h * 0.40f, h * 0.16f, h * 0.15f, glove)
        k.oval(cx - h * 0.14f, footY - h * 0.92f, h * 0.28f, h * 0.28f, SKIN)
        k.oval(cx - h * 0.17f, footY - h * 0.80f, h * 0.34f, h * 0.30f, C.WHITE)
        k.oval(cx - h * 0.09f, footY - h * 0.84f, h * 0.18f, h * 0.09f, SKIN)
        k.oval(cx - h * 0.08f, footY - h * 0.85f, h * 0.045f, h * 0.05f, C.INK); k.oval(cx + h * 0.035f, footY - h * 0.85f, h * 0.045f, h * 0.05f, C.INK)
        if (scarf != 0) k.rr(cx - h * 0.18f, footY - h * 0.60f, h * 0.36f, h * 0.08f, h * 0.03f, scarf)
        k.poly(hat, cx - h * 0.16f, footY - h * 0.88f, cx + h * 0.16f, footY - h * 0.88f, cx + h * 0.10f, footY - h * 1.04f, cx + h * 0.22f, footY - h * 0.98f, cx + h * 0.02f, footY - h * 1.12f)
        k.rr(cx - h * 0.18f, footY - h * 0.93f, h * 0.36f, h * 0.08f, h * 0.04f, C.WHITE)
        k.oval(cx + h * 0.17f, footY - h * 1.03f, h * 0.11f, h * 0.11f, C.WHITE)
    }

    internal fun fir(k: Icons.K, cx: Float, foot: Float, h: Float, c: Int = FIR) {
        k.rect(cx - h * 0.05f, foot - h * 0.14f, h * 0.10f, h * 0.14f, WOOD_D)
        for (i in 0 until 3) {
            val top = foot - h + i * h * 0.24f
            val w = h * (0.20f + i * 0.09f)
            k.poly(c, cx, top, cx + w, top + h * 0.38f, cx - w, top + h * 0.38f)
            k.poly(shade(c, 1.2f), cx, top, cx + w * 0.2f, top + h * 0.38f, cx - w, top + h * 0.38f)
        }
    }

    private fun bubbleTo(k: Icons.K, x: Float, y: Float, w: Float, h: Float) {
        k.rr(x, y, w, h, 0.08f, C.INK); k.rr(x + 0.02f, y + 0.02f, w - 0.04f, h - 0.04f, 0.07f, C.WHITE)
    }

    private fun eye(k: Icons.K, cx: Float, cy: Float, w: Float) {
        k.oval(cx - w / 2f, cy - w * 0.32f, w, w * 0.64f, C.INK); k.oval(cx - w * 0.44f, cy - w * 0.26f, w * 0.88f, w * 0.52f, C.WHITE)
        k.oval(cx - w * 0.20f, cy - w * 0.20f, w * 0.40f, w * 0.40f, BLUE); k.oval(cx - w * 0.10f, cy - w * 0.10f, w * 0.20f, w * 0.20f, C.INK)
    }

    private fun ear(k: Icons.K, x: Float, y: Float, s: Float) {
        k.oval(x, y, s * 0.70f, s, SKIN); k.oval(x + s * 0.12f, y + s * 0.16f, s * 0.42f, s * 0.56f, SKIN_D); k.oval(x + s * 0.20f, y + s * 0.28f, s * 0.22f, s * 0.30f, SKIN)
    }

    private fun waves(k: Icons.K, cx: Float, cy: Float, c: Int, dir: Float = 0f) {
        for (i in 0 until 3) k.arc(cx, cy, 0.10f + i * 0.09f, dir - 40f, dir + 40f, 0.04f, c)
    }

    internal fun calendar(k: Icons.K, x: Float, y: Float, w: Float, top: Int, big: String, size: Float = 0.42f) {
        k.rr(x, y, w, w, w * 0.10f, C.INK2); k.rr(x + w * 0.05f, y + w * 0.05f, w * 0.90f, w * 0.90f, w * 0.06f, C.WHITE)
        k.rr(x + w * 0.05f, y + w * 0.05f, w * 0.90f, w * 0.24f, w * 0.06f, top)
        k.text(big, x + w / 2f, y + w * 0.62f, w * size, C.INK)
    }

    private fun glove(k: Icons.K, x: Float, y: Float, s: Float, c: Int, flip: Boolean) {
        val m = if (flip) -1f else 1f
        k.rr(x, y + s * 0.10f, s * 0.56f, s * 0.66f, s * 0.20f, c)
        val tx = if (flip) x - s * 0.10f else x + s * 0.44f
        k.rr(tx, y + s * 0.34f, s * 0.22f, s * 0.30f, s * 0.10f, c)
        k.rr(x - s * 0.02f, y + s * 0.74f, s * 0.60f, s * 0.20f, s * 0.05f, shade(c, 0.75f))
        k.line(x + s * 0.28f, y + s * 0.20f, x + s * 0.28f + m * 0.01f, y + s * 0.46f, s * 0.03f, shade(c, 0.8f))
    }

    private fun bauble(k: Icons.K, cx: Float, cy: Float, r: Float, c: Int) {
        k.rect(cx - r * 0.18f, cy - r * 1.22f, r * 0.36f, r * 0.30f, GOLD_D)
        k.oval(cx - r, cy - r, r * 2f, r * 2f, c); k.oval(cx - r * 0.55f, cy - r * 0.60f, r * 0.5f, r * 0.4f, 0xAAFFFFFF.toInt())
    }

    internal fun starShape(k: Icons.K, cx: Float, cy: Float, r: Float, c: Int) {
        val pts = FloatArray(20)
        for (i in 0 until 10) {
            val rr = if (i % 2 == 0) r else r * 0.45f
            val a = Math.toRadians((-90 + i * 36).toDouble())
            pts[i * 2] = cx + rr * Math.cos(a).toFloat(); pts[i * 2 + 1] = cy + rr * Math.sin(a).toFloat()
        }
        k.poly(c, *pts)
    }

    private fun lantern(k: Icons.K, x: Float, y: Float, s: Float, lit: Boolean) {
        k.arc(x + s * 0.5f, y + s * 0.16f, s * 0.14f, 180f, 360f, s * 0.05f, C.INK)
        k.poly(C.INK, x + s * 0.22f, y + s * 0.30f, x + s * 0.5f, y + s * 0.14f, x + s * 0.78f, y + s * 0.30f)
        k.rect(x + s * 0.26f, y + s * 0.30f, s * 0.48f, s * 0.50f, C.INK); k.rect(x + s * 0.32f, y + s * 0.35f, s * 0.36f, s * 0.40f, if (lit) 0xFFFFE9A0.toInt() else 0xFF4A5068.toInt())
        if (lit) { k.rect(x + s * 0.46f, y + s * 0.56f, s * 0.08f, s * 0.19f, C.WHITE); k.oval(x + s * 0.44f, y + s * 0.42f, s * 0.12f, s * 0.16f, 0xFFF08A3C.toInt()) }
        k.rect(x + s * 0.20f, y + s * 0.80f, s * 0.60f, s * 0.08f, C.INK)
    }

    private fun bell(k: Icons.K, cx: Float, y: Float, s: Float) {
        k.oval(cx - s * 0.10f, y + s * 0.80f, s * 0.20f, s * 0.18f, GOLD_D)
        k.poly(GOLD, cx - s * 0.40f, y + s * 0.84f, cx - s * 0.26f, y + s * 0.40f, cx - s * 0.12f, y + s * 0.18f, cx + s * 0.12f, y + s * 0.18f, cx + s * 0.26f, y + s * 0.40f, cx + s * 0.40f, y + s * 0.84f)
        k.rect(cx - s * 0.42f, y + s * 0.78f, s * 0.84f, s * 0.08f, GOLD_D); k.oval(cx - s * 0.08f, y + s * 0.06f, s * 0.16f, s * 0.16f, GOLD_D)
        k.line(cx - s * 0.14f, y + s * 0.34f, cx - s * 0.20f, y + s * 0.66f, s * 0.05f, 0xFFFFE9A0.toInt())
    }

    private fun logCake(k: Icons.K, x: Float, y: Float, w: Float) {
        val h = w * 0.40f
        k.rr(x + w * 0.10f, y, w * 0.82f, h, h * 0.4f, CHOC); for (i in 0 until 3) k.line(x + w * 0.30f, y + h * (0.24f + i * 0.24f), x + w * 0.84f, y + h * (0.20f + i * 0.24f), w * 0.02f, CHOC_D)
        k.oval(x, y, h, h, 0xFF8A5A3A.toInt()); k.oval(x + h * 0.12f, y + h * 0.12f, h * 0.76f, h * 0.76f, CREAM); k.arc(x + h * 0.5f, y + h * 0.5f, h * 0.24f, 0f, 300f, w * 0.03f, CHOC); k.oval(x + h * 0.42f, y + h * 0.42f, h * 0.16f, h * 0.16f, CHOC)
        k.oval(x + w * 0.58f, y - h * 0.16f, w * 0.12f, w * 0.09f, C.RED); k.rect(x + w * 0.62f, y - h * 0.02f, w * 0.04f, h * 0.10f, CREAM)
    }

    private fun crown(k: Icons.K, x: Float, y: Float, w: Float, c: Int) {
        k.poly(c, x, y + w * 0.60f, x, y + w * 0.10f, x + w * 0.25f, y + w * 0.34f, x + w * 0.5f, y, x + w * 0.75f, y + w * 0.34f, x + w, y + w * 0.10f, x + w, y + w * 0.60f)
        k.rect(x, y + w * 0.54f, w, w * 0.14f, shade(c, 0.8f)); k.oval(x + w * 0.44f, y + w * 0.32f, w * 0.12f, w * 0.14f, C.RED); k.oval(x + w * 0.16f, y + w * 0.38f, w * 0.09f, w * 0.10f, BLUE); k.oval(x + w * 0.75f, y + w * 0.38f, w * 0.09f, w * 0.10f, BLUE)
    }

    private fun galette(k: Icons.K, cut: Boolean) {
        k.oval(0.06f, 0.52f, 0.88f, 0.36f, C.GREY_L)
        k.oval(0.12f, 0.36f, 0.76f, 0.44f, PASTRY_D); k.oval(0.12f, 0.30f, 0.76f, 0.44f, PASTRY)
        for (i in 0 until 6) { val a = Math.toRadians((i * 60 + 15).toDouble()); k.line(0.5f, 0.52f, 0.5f + 0.34f * Math.cos(a).toFloat(), 0.52f + 0.19f * Math.sin(a).toFloat(), 0.02f, PASTRY_D) }
        if (cut) k.poly(C.GREY_L, 0.5f, 0.52f, 0.88f, 0.50f, 0.78f, 0.74f)
    }

    private fun page(k: Icons.K, x: Float, y: Float, w: Float, h: Float, lines: Int) {
        k.rr(x, y, w, h, 0.02f, C.INK2); k.rr(x + 0.015f, y + 0.015f, w - 0.03f, h - 0.03f, 0.015f, C.WHITE)
        for (i in 0 until lines) k.line(x + w * 0.16f, y + h * (0.22f + i * 0.60f / Math.max(1, lines - 1)), x + w * 0.84f, y + h * (0.22f + i * 0.60f / Math.max(1, lines - 1)), 0.02f, C.GREY)
    }

    private fun tag(k: Icons.K, x: Float, y: Float, w: Float, t: String, c: Int) { k.rr(x, y, w, w * 0.5f, 0.04f, c); k.text(t, x + w / 2f, y + w * 0.26f, w * 0.32f, C.WHITE) }

    // ---------- drawing ----------

    internal fun draw(k: Icons.K, name: String): Boolean {
        when (name) {
            // ---- the park and the tree ----
            "park" -> { k.rect(0f, 0.50f, 1f, 0.46f, LAWN); k.poly(CREAM, 0.42f, 0.50f, 0.58f, 0.50f, 0.84f, 0.96f, 0.16f, 0.96f); sub(k, "tree", -0.02f, 0.06f, 0.44f); sub(k, "tree", 0.58f, 0.06f, 0.44f); k.oval(0.40f, 0.44f, 0.20f, 0.10f, SEA) }
            "bench" -> { for (i in 0 until 2) k.rr(0.08f, 0.28f + i * 0.13f, 0.84f, 0.09f, 0.02f, FIR_L); k.rr(0.04f, 0.56f, 0.92f, 0.10f, 0.02f, FIR); for (x in listOf(0.14f, 0.80f)) { k.rect(x, 0.28f, 0.05f, 0.62f, C.INK) } }
            "fountain" -> { k.oval(0.06f, 0.62f, 0.88f, 0.30f, STONE); k.oval(0.12f, 0.64f, 0.76f, 0.22f, SEA); k.rect(0.46f, 0.36f, 0.08f, 0.36f, STONE); k.oval(0.30f, 0.32f, 0.40f, 0.12f, STONE)
                for (s in listOf(-1f, 1f)) { k.arc(0.5f + s * 0.14f, 0.30f, 0.14f, if (s < 0) 180f else 0f, if (s < 0) 360f else -180f, 0.035f, C.SKY); k.line(0.5f + s * 0.28f, 0.30f, 0.5f + s * 0.30f, 0.62f, 0.03f, C.SKY) }; k.line(0.5f, 0.34f, 0.5f, 0.10f, 0.04f, C.SKY) }
            "merry_go_round" -> { k.poly(C.RED, 0.5f, 0.04f, 0.96f, 0.32f, 0.04f, 0.32f); k.poly(C.WHITE, 0.5f, 0.04f, 0.64f, 0.32f, 0.36f, 0.32f); k.rect(0.04f, 0.32f, 0.92f, 0.07f, GOLD)
                for (x in listOf(0.18f, 0.5f, 0.82f)) k.rect(x - 0.012f, 0.38f, 0.024f, 0.46f, GOLD_D); for (x in listOf(0.18f, 0.82f)) { k.oval(x - 0.12f, 0.56f, 0.24f, 0.14f, C.WHITE); k.oval(x + 0.04f, 0.46f, 0.12f, 0.12f, C.WHITE); k.rect(x - 0.08f, 0.66f, 0.03f, 0.10f, C.WHITE); k.rect(x + 0.05f, 0.66f, 0.03f, 0.10f, C.WHITE) }
                k.rr(0.02f, 0.82f, 0.96f, 0.10f, 0.04f, BLUE) }
            "urgent" -> { sub(k, "wc", 0.40f, 0.20f, 0.58f); person(k, 0.24f, 0.94f, 0.74f, C.RED); k.text("!!", 0.24f, 0.10f, 0.24f, C.RED); for (i in 0 until 2) k.line(0.02f, 0.50f + i * 0.14f, 0.10f, 0.50f + i * 0.14f, 0.03f, C.GREY) }
            "coins_change" -> { for ((x, y) in listOf(0.06f to 0.46f, 0.34f to 0.56f, 0.24f to 0.20f)) { k.oval(x, y, 0.36f, 0.36f, GOLD_D); k.oval(x + 0.04f, y + 0.04f, 0.28f, 0.28f, GOLD) }; k.oval(0.62f, 0.34f, 0.30f, 0.30f, SILVER_D); k.oval(0.655f, 0.375f, 0.23f, 0.23f, SILVER) }
            "pay_coins" -> { k.rr(0.10f, 0.60f, 0.62f, 0.18f, 0.08f, SKIN); k.rect(0f, 0.62f, 0.14f, 0.20f, BLUE); for (i in 0 until 3) k.rr(0.56f, 0.56f - 0f + i * 0.05f, 0.18f, 0.08f, 0.04f, SKIN); k.oval(0.34f, 0.24f, 0.32f, 0.32f, GOLD_D); k.oval(0.38f, 0.28f, 0.24f, 0.24f, GOLD); k.text("2", 0.5f, 0.41f, 0.18f, C.INK) }
            "free_door" -> { k.rr(0.20f, 0.06f, 0.60f, 0.88f, 0.03f, WOOD); k.rr(0.27f, 0.14f, 0.46f, 0.34f, 0.02f, WOOD_D); k.oval(0.34f, 0.56f, 0.32f, 0.32f, C.GREEN); sub(k, "check", 0.40f, 0.62f, 0.20f, C.WHITE) }
            "busy_door" -> { k.rr(0.20f, 0.06f, 0.60f, 0.88f, 0.03f, WOOD); k.rr(0.27f, 0.14f, 0.46f, 0.34f, 0.02f, WOOD_D); k.oval(0.34f, 0.56f, 0.32f, 0.32f, C.RED); k.rect(0.40f, 0.69f, 0.20f, 0.06f, C.WHITE) }
            "fir" -> fir(k, 0.5f, 0.96f, 0.92f)
            "fir_star" -> { fir(k, 0.5f, 0.98f, 0.82f); starShape(k, 0.5f, 0.14f, 0.13f, GOLD) }
            "fir_dressed" -> { fir(k, 0.5f, 0.98f, 0.82f); starShape(k, 0.5f, 0.14f, 0.13f, GOLD); for ((x, y) in listOf(0.42f to 0.42f, 0.58f to 0.52f, 0.36f to 0.64f, 0.52f to 0.72f, 0.66f to 0.76f, 0.30f to 0.80f)) bauble(k, x, y, 0.04f, if (x > 0.5f) C.RED else GOLD) }
            "heard" -> { ear(k, 0.42f, 0.18f, 0.60f); waves(k, 0.0f, 0.48f, C.RED) }
            "gold_paper" -> { k.poly(GOLD_D, 0.12f, 0.20f, 0.84f, 0.14f, 0.90f, 0.78f, 0.18f, 0.88f); k.poly(GOLD, 0.15f, 0.22f, 0.81f, 0.17f, 0.86f, 0.75f, 0.20f, 0.84f); k.line(0.49f, 0.18f, 0.53f, 0.80f, 0.015f, GOLD_D); k.line(0.18f, 0.52f, 0.84f, 0.46f, 0.015f, GOLD_D) }
            "button_gift" -> { draw(k, "gold_paper"); k.oval(0.30f, 0.28f, 0.42f, 0.42f, C.RED_D); k.oval(0.33f, 0.31f, 0.36f, 0.36f, C.RED); for ((x, y) in listOf(0.44f to 0.43f, 0.54f to 0.43f, 0.44f to 0.53f, 0.54f to 0.53f)) k.oval(x, y, 0.045f, 0.045f, C.INK) }

            // ---- letters ----
            "envelope" -> { k.rr(0.06f, 0.22f, 0.88f, 0.58f, 0.03f, CREAM); k.ring(0.06f, 0.22f, 0.88f, 0.58f, 0.03f, 0.025f, C.INK2); k.line(0.08f, 0.25f, 0.5f, 0.56f, 0.025f, C.INK2); k.line(0.92f, 0.25f, 0.5f, 0.56f, 0.025f, C.INK2) }
            "stamp" -> { k.rect(0.20f, 0.12f, 0.60f, 0.74f, C.WHITE); for (i in 0 until 6) { k.oval(0.16f, 0.14f + i * 0.125f, 0.07f, 0.07f, C.PAPER); k.oval(0.77f, 0.14f + i * 0.125f, 0.07f, 0.07f, C.PAPER) }; k.ring(0.20f, 0.12f, 0.60f, 0.74f, 0.01f, 0.012f, C.GREY)
                k.rect(0.27f, 0.20f, 0.46f, 0.46f, C.RED); starShape(k, 0.5f, 0.43f, 0.16f, C.WHITE); k.text("1 €", 0.5f, 0.76f, 0.13f, C.INK) }
            "address" -> { k.rr(0.04f, 0.20f, 0.92f, 0.62f, 0.03f, CREAM); k.ring(0.04f, 0.20f, 0.92f, 0.62f, 0.03f, 0.025f, C.INK2); k.rect(0.76f, 0.26f, 0.13f, 0.15f, C.RED); for (i in 0 until 3) k.line(0.34f, 0.46f + i * 0.11f, 0.74f - i * 0.06f, 0.46f + i * 0.11f, 0.03f, C.INK) }
            "santa" -> santa(k, 0.44f, 0.98f, 0.84f, C.WHITE, true)
            "halo" -> { person(k, 0.5f, 0.94f, 0.66f, C.SKY); k.ring(0.32f, 0.08f, 0.36f, 0.12f, 0.06f, 0.035f, GOLD) }
            "toy" -> { k.oval(0.24f, 0.34f, 0.44f, 0.44f, WOOD); k.oval(0.30f, 0.10f, 0.32f, 0.32f, WOOD); k.oval(0.26f, 0.06f, 0.12f, 0.12f, WOOD_D); k.oval(0.54f, 0.06f, 0.12f, 0.12f, WOOD_D); k.oval(0.37f, 0.22f, 0.04f, 0.05f, C.INK); k.oval(0.50f, 0.22f, 0.04f, 0.05f, C.INK); k.oval(0.42f, 0.28f, 0.08f, 0.06f, C.INK)
                k.oval(0.34f, 0.44f, 0.24f, 0.24f, CREAM); k.oval(0.18f, 0.72f, 0.22f, 0.20f, WOOD_D); k.oval(0.52f, 0.72f, 0.22f, 0.20f, WOOD_D); k.oval(0.72f, 0.62f, 0.26f, 0.26f, C.RED); k.oval(0.78f, 0.62f, 0.14f, 0.26f, GOLD) }
            "post_office" -> { k.rect(0.08f, 0.34f, 0.84f, 0.58f, CREAM); k.rect(0.04f, 0.18f, 0.92f, 0.18f, YELLOW_POST); k.text("LA POSTE", 0.5f, 0.275f, 0.135f, 0xFF1D3F8C.toInt()); k.rect(0.16f, 0.46f, 0.26f, 0.24f, C.SKY); k.rect(0.54f, 0.46f, 0.26f, 0.46f, BLUE) }
            "postwoman" -> { woman(k, 0.46f, 0.96f, 0.88f, 0xFF1D3F8C.toInt()); k.rr(0.32f, 0.06f, 0.28f, 0.09f, 0.03f, YELLOW_POST); k.rr(0.60f, 0.44f, 0.30f, 0.24f, 0.03f, YELLOW_POST); k.line(0.40f, 0.34f, 0.70f, 0.46f, 0.03f, C.INK); k.rect(0.66f, 0.38f, 0.16f, 0.10f, C.WHITE) }
            "mailbox" -> { k.rect(0.46f, 0.66f, 0.08f, 0.30f, C.INK2); k.rr(0.18f, 0.12f, 0.64f, 0.56f, 0.06f, YELLOW_POST); k.rect(0.28f, 0.24f, 0.44f, 0.07f, C.INK); k.text("LETTRES", 0.5f, 0.44f, 0.12f, 0xFF1D3F8C.toInt()); k.rect(0.60f, 0.14f, 0.18f, 0.12f, C.WHITE) }
            "send" -> { draw(Icons.K(k.p, k.x + 0.22f * k.s, k.y + 0.10f * k.s, k.s * 0.72f), "envelope"); for (i in 0 until 3) k.line(0.02f, 0.34f + i * 0.13f, 0.20f - i * 0.03f, 0.34f + i * 0.13f, 0.035f, C.GREY); Draw.arrow(k.p, k.x + 0.62f * k.s, k.y + 0.84f * k.s, 0.26f * k.s, "right", C.GREEN) }
            "walnut" -> { k.oval(0.14f, 0.16f, 0.72f, 0.70f, WOOD_D); k.oval(0.18f, 0.20f, 0.64f, 0.62f, WOOD); k.line(0.5f, 0.18f, 0.5f, 0.84f, 0.03f, WOOD_D); for (s in listOf(-1f, 1f)) { k.arc(0.5f + s * 0.16f, 0.36f, 0.08f, 0f, 180f, 0.025f, WOOD_D); k.arc(0.5f + s * 0.14f, 0.60f, 0.09f, 180f, 360f, 0.025f, WOOD_D) } }
            "sack_letters" -> { k.poly(WOOD_D, 0.16f, 0.94f, 0.10f, 0.52f, 0.30f, 0.34f, 0.70f, 0.34f, 0.90f, 0.52f, 0.84f, 0.94f); k.poly(WOOD, 0.20f, 0.91f, 0.14f, 0.54f, 0.31f, 0.38f, 0.69f, 0.38f, 0.86f, 0.54f, 0.80f, 0.91f); for ((x, y) in listOf(0.26f to 0.14f, 0.46f to 0.08f, 0.56f to 0.20f)) { k.rr(x, y, 0.28f, 0.20f, 0.02f, C.WHITE); k.ring(x, y, 0.28f, 0.20f, 0.02f, 0.015f, C.INK2) } }
            "seal" -> { draw(k, "envelope"); k.oval(0.38f, 0.42f, 0.24f, 0.24f, C.RED_D); k.oval(0.41f, 0.45f, 0.18f, 0.18f, C.RED); starShape(k, 0.5f, 0.54f, 0.06f, C.RED_D) }

            // ---- the man in red ----
            "beard" -> { k.oval(0.26f, 0.08f, 0.48f, 0.52f, SKIN); k.oval(0.18f, 0.34f, 0.64f, 0.58f, C.GREY_L); k.oval(0.20f, 0.35f, 0.60f, 0.55f, C.WHITE); k.oval(0.34f, 0.28f, 0.32f, 0.18f, SKIN); k.oval(0.36f, 0.24f, 0.06f, 0.08f, C.INK); k.oval(0.58f, 0.24f, 0.06f, 0.08f, C.INK); k.oval(0.42f, 0.46f, 0.16f, 0.07f, C.RED) }
            "sack" -> { k.poly(WOOD_D, 0.18f, 0.94f, 0.08f, 0.56f, 0.36f, 0.24f, 0.64f, 0.24f, 0.92f, 0.56f, 0.82f, 0.94f); k.poly(WOOD, 0.21f, 0.91f, 0.12f, 0.57f, 0.38f, 0.27f, 0.62f, 0.27f, 0.88f, 0.57f, 0.79f, 0.91f); k.poly(WOOD_D, 0.36f, 0.24f, 0.28f, 0.08f, 0.5f, 0.14f, 0.72f, 0.08f, 0.64f, 0.24f); k.rect(0.34f, 0.22f, 0.32f, 0.05f, GOLD); sub(k, "gift", 0.34f, 0.50f, 0.32f) }
            "boots" -> { for (i in 0 until 2) { val x = 0.10f + i * 0.44f; k.rr(x, 0.14f, 0.22f, 0.62f, 0.04f, C.INK); k.rr(x, 0.66f, 0.38f, 0.22f, 0.08f, C.INK); k.rect(x, 0.86f, 0.38f, 0.05f, WOOD_D); k.rr(x - 0.02f, 0.10f, 0.26f, 0.12f, 0.04f, C.WHITE); k.ring(x - 0.02f, 0.10f, 0.26f, 0.12f, 0.04f, 0.012f, C.GREY) } }
            "belt" -> { k.rr(0.02f, 0.38f, 0.96f, 0.22f, 0.03f, C.INK); k.ring(0.32f, 0.30f, 0.36f, 0.38f, 0.04f, 0.06f, GOLD); k.rect(0.48f, 0.46f, 0.22f, 0.05f, GOLD) }
            "santa_hat" -> { k.poly(C.RED, 0.14f, 0.70f, 0.24f, 0.36f, 0.46f, 0.14f, 0.70f, 0.22f, 0.92f, 0.52f, 0.76f, 0.46f, 0.86f, 0.70f); k.rr(0.08f, 0.66f, 0.84f, 0.20f, 0.10f, C.WHITE); k.ring(0.08f, 0.66f, 0.84f, 0.20f, 0.10f, 0.015f, C.GREY); k.oval(0.80f, 0.46f, 0.18f, 0.18f, C.WHITE); k.ring(0.80f, 0.46f, 0.18f, 0.18f, 0.09f, 0.015f, C.GREY) }
            "gloves" -> { glove(k, 0.06f, 0.10f, 0.72f, C.RED, false); glove(k, 0.54f, 0.16f, 0.72f, C.RED, true) }
            "gloves_green" -> { glove(k, 0.06f, 0.10f, 0.72f, C.GREEN, false); glove(k, 0.54f, 0.16f, 0.72f, C.GREEN, true) }
            "saw" -> { eye(k, 0.28f, 0.42f, 0.48f); eye(k, 0.74f, 0.42f, 0.48f); k.text("!", 0.5f, 0.82f, 0.30f, C.RED) }
            "dept_store" -> { k.rect(0.06f, 0.30f, 0.88f, 0.64f, CREAM); k.oval(0.30f, 0.06f, 0.40f, 0.44f, 0xFF7FB0A8.toInt()); k.rect(0.06f, 0.30f, 0.88f, 0.05f, STONE); for (r in 0 until 3) for (c in 0 until 5) k.rect(0.12f + c * 0.16f, 0.40f + r * 0.18f, 0.11f, 0.12f, if ((r + c) % 2 == 0) 0xFFFFE9A0.toInt() else C.SKY); k.rect(0.48f, 0f, 0.03f, 0.08f, GOLD_D) }
            "shop_window" -> { k.rect(0.04f, 0.20f, 0.92f, 0.70f, WOOD_D); k.rect(0.10f, 0.28f, 0.80f, 0.54f, 0xFF22305A.toInt()); fir(k, 0.32f, 0.80f, 0.42f); draw(Icons.K(k.p, k.x + 0.50f * k.s, k.y + 0.44f * k.s, k.s * 0.36f), "toy"); for (i in 0 until 5) k.poly(if (i % 2 == 0) C.RED else C.WHITE, 0.04f + i * 0.184f, 0.12f, 0.224f + i * 0.184f, 0.12f, 0.224f + i * 0.184f, 0.24f, 0.04f + i * 0.184f, 0.24f) }
            "toy_dept" -> { k.rect(0.04f, 0.44f, 0.92f, 0.06f, WOOD_D); k.rect(0.04f, 0.90f, 0.92f, 0.06f, WOOD_D); draw(Icons.K(k.p, k.x + 0.06f * k.s, k.y + 0.02f * k.s, k.s * 0.42f), "toy"); k.oval(0.58f, 0.12f, 0.30f, 0.30f, C.RED); k.rect(0.12f, 0.64f, 0.26f, 0.26f, BLUE); k.text("A", 0.25f, 0.77f, 0.20f, C.WHITE); k.poly(C.GREEN, 0.54f, 0.78f, 0.60f, 0.66f, 0.80f, 0.66f, 0.90f, 0.78f, 0.90f, 0.86f, 0.54f, 0.86f); k.oval(0.58f, 0.82f, 0.10f, 0.10f, C.INK); k.oval(0.76f, 0.82f, 0.10f, 0.10f, C.INK) }
            "books_dept" -> { k.rect(0.04f, 0.46f, 0.92f, 0.06f, WOOD_D); k.rect(0.04f, 0.90f, 0.92f, 0.06f, WOOD_D); val cs = intArrayOf(C.RED, BLUE, C.GREEN, GOLD, PURPLE); for (r in 0 until 2) for (i in 0 until 7) k.rect(0.08f + i * 0.12f, (if (r == 0) 0.12f else 0.58f) + (i % 3) * 0.03f, 0.09f, 0.34f - (i % 3) * 0.03f, cs[(i + r) % 5]) }
            "food_dept" -> { sub(k, "cheese", 0.02f, 0.10f, 0.46f); sub(k, "croissant", 0.50f, 0.08f, 0.46f); draw(Icons.K(k.p, k.x + 0.08f * k.s, k.y + 0.50f * k.s, k.s * 0.42f), "orange"); sub(k, "juice", 0.52f, 0.50f, 0.42f) }
            "escalator" -> { k.poly(SILVER_D, 0.02f, 0.92f, 0.26f, 0.92f, 0.96f, 0.30f, 0.96f, 0.16f, 0.74f, 0.16f, 0.02f, 0.80f); for (i in 0 until 6) { k.rect(0.12f + i * 0.12f, 0.78f - i * 0.107f, 0.12f, 0.03f, C.WHITE); k.rect(0.12f + i * 0.12f, 0.78f - i * 0.107f, 0.02f, 0.11f, C.WHITE) }; k.line(0.04f, 0.62f, 0.72f, 0.02f, 0.06f, C.INK); Draw.arrow(k.p, k.x + 0.80f * k.s, k.y + 0.74f * k.s, 0.26f * k.s, "up", C.GREEN) }
            "floor3" -> { for (i in 0 until 4) { k.rect(0.10f, 0.74f - i * 0.21f, 0.56f, 0.19f, if (i == 3) GOLD else CREAM); k.ring(0.10f, 0.74f - i * 0.21f, 0.56f, 0.19f, 0.01f, 0.015f, C.INK2); for (c in 0 until 3) k.rect(0.16f + c * 0.17f, 0.78f - i * 0.21f, 0.09f, 0.10f, C.SKY) }; k.text("3", 0.83f, 0.20f, 0.34f, C.RED) }
            "yesterday" -> { calendar(k, 0.30f, 0.14f, 0.66f, C.GREY, ""); k.line(0.44f, 0.48f, 0.82f, 0.72f, 0.05f, C.GREY); k.line(0.82f, 0.48f, 0.44f, 0.72f, 0.05f, C.GREY); Draw.arrow(k.p, k.x + 0.18f * k.s, k.y + 0.54f * k.s, 0.32f * k.s, "left", C.RED) }
            "was_at" -> { k.oval(0.30f, 0.76f, 0.40f, 0.14f, 0x55000000); person(k, 0.5f, 0.84f, 0.64f, C.alpha(BLUE, 0.45f), C.alpha(WOOD_D, 0.5f), C.alpha(C.INK, 0.4f)); k.poly(C.RED, 0.78f, 0.46f, 0.68f, 0.22f, 0.88f, 0.22f); k.oval(0.67f, 0.06f, 0.22f, 0.22f, C.RED); k.oval(0.74f, 0.13f, 0.08f, 0.08f, C.WHITE); Draw.arrow(k.p, k.x + 0.14f * k.s, k.y + 0.50f * k.s, 0.22f * k.s, "left", C.GREY) }

            // ---- the market ----
            "bauble" -> bauble(k, 0.5f, 0.56f, 0.36f, C.RED)
            "bauble_blue" -> bauble(k, 0.5f, 0.56f, 0.36f, BLUE)
            "garland" -> { val cs = intArrayOf(C.RED, GOLD, BLUE, C.GREEN); k.arc(0.5f, 0.02f, 0.52f, 25f, 155f, 0.07f, FIR); for (i in 0 until 6) { val a = Math.toRadians((30 + i * 24).toDouble()); k.oval(0.5f + 0.52f * Math.cos(a).toFloat() - 0.05f, 0.02f + 0.52f * Math.sin(a).toFloat() + 0.02f, 0.10f, 0.13f, cs[i % 4]) }; k.arc(0.5f, 0.36f, 0.52f, 25f, 155f, 0.07f, FIR_L); for (i in 0 until 6) { val a = Math.toRadians((30 + i * 24).toDouble()); k.oval(0.5f + 0.52f * Math.cos(a).toFloat() - 0.05f, 0.36f + 0.52f * Math.sin(a).toFloat() + 0.02f, 0.10f, 0.13f, cs[(i + 2) % 4]) } }
            "xmas_star" -> { starShape(k, 0.5f, 0.52f, 0.46f, GOLD_D); starShape(k, 0.5f, 0.52f, 0.40f, GOLD) }
            "candle" -> { k.rect(0.38f, 0.36f, 0.24f, 0.52f, CREAM); k.ring(0.38f, 0.36f, 0.24f, 0.52f, 0.01f, 0.015f, C.GREY); k.oval(0.36f, 0.32f, 0.28f, 0.10f, CREAM); k.line(0.5f, 0.36f, 0.5f, 0.28f, 0.025f, C.INK); k.oval(0.42f, 0.06f, 0.16f, 0.26f, 0xFFF08A3C.toInt()); k.oval(0.46f, 0.14f, 0.08f, 0.16f, 0xFFFFE9A0.toInt()); k.oval(0.22f, 0.84f, 0.56f, 0.12f, GOLD_D) }
            "ribbon", "ribbon_blue" -> { val c = if (name == "ribbon") C.RED else BLUE; k.poly(c, 0.46f, 0.44f, 0.08f, 0.16f, 0.06f, 0.62f); k.poly(c, 0.54f, 0.44f, 0.92f, 0.16f, 0.94f, 0.62f); k.poly(shade(c), 0.44f, 0.50f, 0.56f, 0.50f, 0.76f, 0.94f, 0.62f, 0.86f, 0.54f, 0.96f); k.poly(shade(c), 0.44f, 0.50f, 0.54f, 0.50f, 0.40f, 0.96f, 0.34f, 0.84f, 0.22f, 0.92f); k.oval(0.41f, 0.35f, 0.18f, 0.18f, shade(c, 0.85f)) }
            "hang" -> { fir(k, 0.36f, 0.96f, 0.90f); bauble(k, 0.72f, 0.52f, 0.12f, C.RED); k.line(0.72f, 0.38f, 0.60f, 0.30f, 0.02f, C.INK); Draw.arrow(k.p, k.x + 0.76f * k.s, k.y + 0.80f * k.s, 0.24f * k.s, "up", C.GREEN) }
            "list" -> { page(k, 0.18f, 0.06f, 0.64f, 0.88f, 0); for (i in 0 until 4) { k.line(0.42f, 0.24f + i * 0.17f, 0.72f, 0.24f + i * 0.17f, 0.03f, C.GREY); if (i < 2) sub(k, "check", 0.24f, 0.17f + i * 0.17f, 0.14f, C.GREEN) else k.ring(0.25f, 0.19f + i * 0.17f, 0.10f, 0.10f, 0.01f, 0.02f, C.GREY) } }
            "cheaper" -> { tag(k, 0.04f, 0.10f, 0.56f, "10 €", C.RED); k.line(0.04f, 0.38f, 0.60f, 0.10f, 0.04f, C.INK); tag(k, 0.38f, 0.60f, 0.58f, "6 €", C.GREEN); Draw.arrow(k.p, k.x + 0.24f * k.s, k.y + 0.66f * k.s, 0.30f * k.s, "down", C.GREEN) }
            "take_it" -> { sub(k, "gift", 0.26f, 0.04f, 0.48f); k.rr(0.14f, 0.54f, 0.72f, 0.18f, 0.08f, SKIN); for (i in 0 until 4) k.rr(0.24f + i * 0.13f, 0.46f, 0.10f, 0.14f, 0.05f, SKIN); k.rect(0.32f, 0.70f, 0.36f, 0.26f, BLUE) }
            "bought" -> { k.poly(CREAM, 0.16f, 0.34f, 0.72f, 0.34f, 0.78f, 0.94f, 0.10f, 0.94f); k.arc(0.44f, 0.36f, 0.16f, 180f, 360f, 0.04f, WOOD_D); starShape(k, 0.44f, 0.66f, 0.13f, C.RED); k.oval(0.58f, 0.06f, 0.38f, 0.38f, C.GREEN); sub(k, "check", 0.66f, 0.14f, 0.22f, C.WHITE) }
            "gingerbread" -> { val g = 0xFFB5733A.toInt(); k.oval(0.32f, 0.06f, 0.36f, 0.36f, g); k.rr(0.30f, 0.36f, 0.40f, 0.36f, 0.12f, g); k.line(0.34f, 0.46f, 0.12f, 0.40f, 0.14f, g); k.line(0.66f, 0.46f, 0.88f, 0.40f, 0.14f, g); k.line(0.40f, 0.68f, 0.30f, 0.90f, 0.15f, g); k.line(0.60f, 0.68f, 0.70f, 0.90f, 0.15f, g)
                k.oval(0.41f, 0.18f, 0.05f, 0.06f, C.INK); k.oval(0.54f, 0.18f, 0.05f, 0.06f, C.INK); k.arc(0.5f, 0.27f, 0.07f, 20f, 160f, 0.025f, C.WHITE); for (i in 0 until 3) k.oval(0.475f, 0.42f + i * 0.09f, 0.05f, 0.05f, C.WHITE) }
            "chestnuts" -> { k.poly(CREAM, 0.20f, 0.36f, 0.80f, 0.36f, 0.5f, 0.98f); k.ring(0.20f, 0.35f, 0.60f, 0.02f, 0.01f, 0.015f, C.GREY); for ((x, y) in listOf(0.20f to 0.22f, 0.40f to 0.16f, 0.58f to 0.22f, 0.30f to 0.32f, 0.50f to 0.32f)) { k.oval(x, y, 0.22f, 0.20f, CHOC); k.oval(x + 0.05f, y + 0.11f, 0.12f, 0.07f, 0xFFC9A46A.toInt()) }; for (i in 0 until 2) k.arc(0.38f + i * 0.22f, 0.08f, 0.05f, 180f, 360f, 0.02f, C.GREY) }
            "santon" -> { woman(k, 0.5f, 0.86f, 0.76f, C.RED, C.WHITE); k.poly(0xFFF2B233.toInt(), 0.40f, 0.36f, 0.60f, 0.36f, 0.64f, 0.72f, 0.36f, 0.72f); k.rr(0.26f, 0.84f, 0.48f, 0.10f, 0.03f, FIR_L); k.oval(0.60f, 0.46f, 0.22f, 0.12f, WOOD); k.oval(0.64f, 0.42f, 0.06f, 0.06f, C.RED); k.oval(0.71f, 0.42f, 0.06f, 0.06f, GOLD) }
            "lantern" -> lantern(k, 0.04f, 0.04f, 0.92f, true)
            "stolen_lantern" -> { lantern(k, 0.14f, 0.12f, 0.70f, false); k.ring(0.06f, 0.06f, 0.88f, 0.88f, 0.44f, 0.05f, C.RED); k.line(0.19f, 0.19f, 0.81f, 0.81f, 0.05f, C.RED) }
            "snow" -> { k.rr(0.04f, 0.04f, 0.92f, 0.92f, 0.14f, 0xFF5F8FD6.toInt()); for (i in 0 until 3) { val a = Math.toRadians((i * 60).toDouble()); val dx = 0.36f * Math.cos(a).toFloat(); val dy = 0.36f * Math.sin(a).toFloat(); k.line(0.5f - dx, 0.5f - dy, 0.5f + dx, 0.5f + dy, 0.05f, C.WHITE) }; for (i in 0 until 6) { val a = Math.toRadians((i * 60).toDouble()); k.oval(0.5f + 0.24f * Math.cos(a).toFloat() - 0.05f, 0.5f + 0.24f * Math.sin(a).toFloat() - 0.05f, 0.10f, 0.10f, C.WHITE) } }
            "sledge" -> { k.rr(0.08f, 0.50f, 0.80f, 0.10f, 0.03f, C.RED); for (x in listOf(0.22f, 0.66f)) k.rect(x, 0.58f, 0.05f, 0.18f, WOOD_D); k.line(0.06f, 0.78f, 0.86f, 0.78f, 0.05f, WOOD_D); k.arc(0.86f, 0.66f, 0.12f, -90f, 90f, 0.05f, WOOD_D); sub(k, "gift", 0.20f, 0.18f, 0.32f); bauble(k, 0.64f, 0.40f, 0.10f, C.RED) }
            "xmas_market" -> { k.poly(SNOW, 0.02f, 0.34f, 0.5f, 0.04f, 0.98f, 0.34f); k.poly(WOOD_D, 0.08f, 0.36f, 0.5f, 0.12f, 0.92f, 0.36f); k.rect(0.10f, 0.36f, 0.80f, 0.56f, WOOD); k.rect(0.18f, 0.44f, 0.64f, 0.24f, 0xFF3D2714.toInt()); k.rect(0.12f, 0.68f, 0.76f, 0.07f, C.RED); for (i in 0 until 3) bauble(k, 0.28f + i * 0.22f, 0.58f, 0.06f, if (i == 1) GOLD else C.RED); for (i in 0 until 6) k.oval(0.14f + i * 0.13f, 0.35f, 0.06f, 0.06f, if (i % 2 == 0) GOLD else C.GREEN) }

            // ---- spy gear ----
            "spy" -> { person(k, 0.5f, 0.98f, 0.84f, C.INK2, C.INK); k.oval(0.24f, 0.14f, 0.52f, 0.10f, C.INK); k.rr(0.34f, 0.02f, 0.32f, 0.16f, 0.05f, C.INK); k.rr(0.38f, 0.24f, 0.24f, 0.05f, 0.02f, C.INK); k.poly(C.INK2, 0.34f, 0.38f, 0.44f, 0.36f, 0.42f, 0.50f); k.poly(C.INK2, 0.66f, 0.38f, 0.56f, 0.36f, 0.58f, 0.50f) }
            "binoculars" -> { for (x in listOf(0.08f, 0.54f)) { k.rr(x, 0.30f, 0.38f, 0.56f, 0.08f, C.INK); k.oval(x + 0.03f, 0.62f, 0.32f, 0.26f, C.SKY); k.rr(x + 0.08f, 0.12f, 0.22f, 0.22f, 0.04f, C.INK2) }; k.rect(0.42f, 0.42f, 0.16f, 0.16f, C.INK2) }
            "photo_camera" -> { k.rr(0.06f, 0.26f, 0.88f, 0.58f, 0.07f, C.INK); k.rr(0.34f, 0.14f, 0.32f, 0.16f, 0.03f, C.INK); k.oval(0.30f, 0.34f, 0.42f, 0.42f, SILVER_D); k.oval(0.36f, 0.40f, 0.30f, 0.30f, C.SKY); k.oval(0.42f, 0.44f, 0.10f, 0.08f, C.WHITE); k.rect(0.76f, 0.34f, 0.10f, 0.08f, GOLD) }
            "disguise" -> { for (x in listOf(0.10f, 0.54f)) k.ring(x, 0.18f, 0.36f, 0.28f, 0.14f, 0.05f, C.INK); k.rect(0.44f, 0.28f, 0.12f, 0.05f, C.INK); k.oval(0.40f, 0.34f, 0.20f, 0.26f, SKIN); k.poly(C.INK, 0.5f, 0.58f, 0.26f, 0.60f, 0.08f, 0.78f, 0.30f, 0.76f, 0.5f, 0.68f, 0.70f, 0.76f, 0.92f, 0.78f, 0.74f, 0.60f) }
            "have_you" -> { bubbleTo(k, 0.06f, 0.10f, 0.70f, 0.58f); k.text("?", 0.40f, 0.40f, 0.44f, C.RED); person(k, 0.84f, 0.96f, 0.56f, C.GREEN) }
            "stationer" -> { k.rect(0.08f, 0.30f, 0.84f, 0.62f, CREAM); k.rect(0.04f, 0.14f, 0.92f, 0.18f, BLUE); k.text("PAPETERIE", 0.5f, 0.235f, 0.115f, C.WHITE); page(k, 0.16f, 0.42f, 0.28f, 0.38f, 4); k.line(0.62f, 0.82f, 0.80f, 0.44f, 0.07f, C.RED); k.poly(C.INK, 0.58f, 0.88f, 0.59f, 0.78f, 0.67f, 0.82f) }
            "writing_paper" -> { page(k, 0.26f, 0.06f, 0.62f, 0.80f, 0); page(k, 0.12f, 0.14f, 0.62f, 0.80f, 5) }
            "pen" -> { k.line(0.20f, 0.80f, 0.78f, 0.22f, 0.14f, BLUE); k.line(0.70f, 0.30f, 0.82f, 0.18f, 0.15f, C.INK); k.poly(GOLD, 0.10f, 0.92f, 0.15f, 0.74f, 0.27f, 0.86f) }
            "invisible_ink" -> { k.rr(0.24f, 0.36f, 0.52f, 0.54f, 0.08f, C.INK); k.rr(0.27f, 0.39f, 0.46f, 0.48f, 0.06f, 0xFFD3ECFB.toInt()); k.rect(0.36f, 0.20f, 0.28f, 0.18f, C.INK2); k.rr(0.32f, 0.10f, 0.36f, 0.12f, 0.03f, C.INK); k.text("?", 0.5f, 0.63f, 0.34f, 0xFF9AA8D8.toInt()) }
            "lamp_light" -> { k.poly(0xAAC9B5FF.toInt(), 0.44f, 0.40f, 0.98f, 0.14f, 0.98f, 0.86f, 0.44f, 0.58f); k.rr(0.04f, 0.40f, 0.30f, 0.18f, 0.04f, C.INK); k.poly(C.INK2, 0.32f, 0.38f, 0.46f, 0.32f, 0.46f, 0.66f, 0.32f, 0.60f); k.text("L", 0.80f, 0.50f, 0.26f, PURPLE) }
            "took" -> { k.rr(0.42f, 0.50f, 0.52f, 0.17f, 0.07f, SKIN); k.rect(0.82f, 0.46f, 0.18f, 0.26f, PURPLE); for (i in 0 until 3) k.rr(0.32f, 0.46f + i * 0.08f, 0.20f, 0.08f, 0.04f, SKIN); starShape(k, 0.26f, 0.46f, 0.22f, GOLD); Draw.arrow(k.p, k.x + 0.62f * k.s, k.y + 0.26f * k.s, 0.32f * k.s, "right", C.RED) }
            "chose" -> { sub(k, "gift", 0.02f, 0.30f, 0.36f); sub(k, "gift", 0.33f, 0.30f, 0.36f); sub(k, "gift", 0.64f, 0.30f, 0.36f); k.ring(0.30f, 0.24f, 0.42f, 0.48f, 0.12f, 0.05f, C.GREEN); sub(k, "check", 0.40f, 0.72f, 0.24f, C.GREEN) }
            "bakery" -> { k.rect(0.08f, 0.34f, 0.84f, 0.58f, CREAM); k.rect(0.04f, 0.16f, 0.92f, 0.20f, CHOC); k.text("BOULANGERIE", 0.5f, 0.265f, 0.105f, C.WHITE); k.rect(0.16f, 0.46f, 0.40f, 0.28f, 0xFFFFE9A0.toInt()); for (i in 0 until 3) k.line(0.22f + i * 0.11f, 0.70f, 0.28f + i * 0.11f, 0.50f, 0.06f, PASTRY); k.rect(0.66f, 0.46f, 0.18f, 0.46f, WOOD_D) }

            // ---- the cake and the roofs ----
            "cake" -> { k.oval(0.06f, 0.70f, 0.88f, 0.22f, C.GREY_L); k.rect(0.16f, 0.42f, 0.68f, 0.38f, 0xFFF3B9B5.toInt()); k.oval(0.16f, 0.70f, 0.68f, 0.18f, 0xFFF3B9B5.toInt()); k.rect(0.16f, 0.58f, 0.68f, 0.05f, C.WHITE); k.oval(0.16f, 0.32f, 0.68f, 0.20f, C.WHITE); for (i in 0 until 3) k.oval(0.28f + i * 0.17f, 0.24f, 0.10f, 0.12f, C.RED) }
            "log_cake" -> { k.oval(0.02f, 0.66f, 0.96f, 0.20f, C.GREY_L); logCake(k, 0.06f, 0.38f, 0.88f) }
            "chocolate" -> { k.rr(0.14f, 0.10f, 0.72f, 0.80f, 0.04f, CHOC_D); for (r in 0 until 4) for (c in 0 until 3) { k.rr(0.18f + c * 0.22f, 0.14f + r * 0.185f, 0.19f, 0.155f, 0.02f, CHOC); k.rect(0.20f + c * 0.22f, 0.15f + r * 0.185f, 0.14f, 0.02f, 0xFF8A5A3A.toInt()) } }
            "cream" -> { k.poly(SILVER, 0.14f, 0.50f, 0.86f, 0.50f, 0.72f, 0.92f, 0.28f, 0.92f); k.oval(0.14f, 0.40f, 0.72f, 0.20f, C.WHITE); k.oval(0.28f, 0.26f, 0.44f, 0.24f, C.WHITE); k.poly(C.WHITE, 0.40f, 0.32f, 0.60f, 0.32f, 0.54f, 0.10f); k.ring(0.14f, 0.40f, 0.72f, 0.20f, 0.10f, 0.012f, C.GREY_L) }
            "small_bell" -> { bell(k, 0.5f, 0.10f, 0.82f); k.poly(C.RED, 0.5f, 0.14f, 0.24f, 0.02f, 0.26f, 0.24f); k.poly(C.RED, 0.5f, 0.14f, 0.76f, 0.02f, 0.74f, 0.24f) }
            "trap" -> { k.rect(0.10f, 0.08f, 0.80f, 0.70f, WOOD_D); k.rect(0.16f, 0.14f, 0.68f, 0.58f, 0xFF22305A.toInt()); logCake(k, 0.24f, 0.50f, 0.48f); k.rect(0.06f, 0.74f, 0.88f, 0.08f, WOOD); k.line(0.72f, 0.58f, 0.80f, 0.30f, 0.02f, C.RED); bell(k, 0.76f, 0.16f, 0.22f) }
            "he_took" -> { mouse(k, 0.28f, 0.94f, 0.66f, PURPLE); logCake(k, 0.44f, 0.60f, 0.46f); Draw.arrow(k.p, k.x + 0.68f * k.s, k.y + 0.28f * k.s, 0.32f * k.s, "right", C.RED) }
            "roof" -> { k.poly(ZINC_D, 0.02f, 0.62f, 0.22f, 0.24f, 0.78f, 0.24f, 0.98f, 0.62f); k.poly(ZINC, 0.06f, 0.60f, 0.24f, 0.27f, 0.76f, 0.27f, 0.94f, 0.60f); for (i in 0 until 5) k.line(0.32f + i * 0.09f, 0.27f, 0.20f + i * 0.15f, 0.60f, 0.012f, ZINC_D); k.rect(0.40f, 0.34f, 0.20f, 0.22f, 0xFFFFE9A0.toInt()); k.ring(0.40f, 0.34f, 0.20f, 0.22f, 0.01f, 0.02f, C.WHITE); k.rect(0.08f, 0.62f, 0.84f, 0.32f, CREAM); for (i in 0 until 3) k.rect(0.18f + i * 0.25f, 0.70f, 0.13f, 0.18f, C.SKY); k.rect(0.70f, 0.08f, 0.12f, 0.18f, 0xFFB5733A.toInt()) }
            "chimney" -> { k.rect(0.18f, 0.44f, 0.64f, 0.50f, STONE); k.rect(0.14f, 0.40f, 0.72f, 0.08f, shade(STONE, 0.85f)); for (i in 0 until 3) { k.poly(0xFFC96A3A.toInt(), 0.24f + i * 0.20f, 0.40f, 0.26f + i * 0.20f, 0.20f, 0.36f + i * 0.20f, 0.20f, 0.38f + i * 0.20f, 0.40f); k.rect(0.25f + i * 0.20f, 0.18f, 0.12f, 0.04f, 0xFFA85228.toInt()) }; for (i in 0 until 3) k.oval(0.28f + i * 0.08f, 0.12f - i * 0.05f, 0.10f + i * 0.03f, 0.08f, C.GREY_L) }
            "window_pane" -> { k.rect(0.16f, 0.08f, 0.68f, 0.80f, C.WHITE); k.ring(0.16f, 0.08f, 0.68f, 0.80f, 0.01f, 0.02f, C.GREY); for (r in 0 until 2) for (c in 0 until 2) k.rect(0.22f + c * 0.30f, 0.14f + r * 0.36f, 0.26f, 0.32f, C.SKY); k.line(0.26f, 0.38f, 0.40f, 0.18f, 0.025f, C.WHITE); k.rect(0.10f, 0.86f, 0.80f, 0.08f, STONE) }
            "ladder" -> { k.line(0.28f, 0.96f, 0.40f, 0.04f, 0.06f, WOOD_D); k.line(0.64f, 0.96f, 0.76f, 0.04f, 0.06f, WOOD_D); for (i in 0 until 6) k.line(0.30f + i * 0.02f, 0.84f - i * 0.14f, 0.66f + i * 0.02f, 0.84f - i * 0.14f, 0.05f, WOOD) }
            "hear" -> { ear(k, 0.04f, 0.18f, 0.60f); waves(k, 0.98f, 0.48f, C.RED, 180f); bell(k, 0.80f, 0.60f, 0.30f) }
            "went_there" -> { person(k, 0.70f, 0.90f, 0.56f, C.GREY); for (i in 0 until 3) k.oval(0.10f + i * 0.16f, 0.86f - (i % 2) * 0.06f, 0.10f, 0.05f, C.GREY); Draw.arrow(k.p, k.x + 0.40f * k.s, k.y + 0.22f * k.s, 0.44f * k.s, "right", C.RED) }
            "gold_crown" -> crown(k, 0.12f, 0.20f, 0.76f, GOLD)
            "paw" -> { k.oval(0.30f, 0.48f, 0.40f, 0.36f, C.INK2); for ((x, y) in listOf(0.14f to 0.34f, 0.32f to 0.16f, 0.52f to 0.16f, 0.70f to 0.34f)) k.oval(x, y, 0.16f, 0.22f, C.INK2) }

            // ---- the family ----
            "family" -> { woman(k, 0.24f, 0.94f, 0.80f, PURPLE); person(k, 0.76f, 0.94f, 0.86f, BLUE); person(k, 0.42f, 0.94f, 0.46f, C.RED); woman(k, 0.58f, 0.94f, 0.40f, GOLD) }
            "mother" -> { woman(k, 0.40f, 0.96f, 0.90f, PURPLE); person(k, 0.76f, 0.96f, 0.44f, C.GREY_L, C.GREY, C.GREY) }
            "father" -> { person(k, 0.40f, 0.96f, 0.90f, BLUE); k.rr(0.31f, 0.21f, 0.18f, 0.04f, 0.02f, WOOD_D); person(k, 0.76f, 0.96f, 0.44f, C.GREY_L, C.GREY, C.GREY) }
            "brother" -> { person(k, 0.34f, 0.94f, 0.64f, C.RED); woman(k, 0.70f, 0.94f, 0.60f, C.GREY_L, C.GREY) }
            "sister" -> { woman(k, 0.34f, 0.94f, 0.64f, C.RED); person(k, 0.70f, 0.94f, 0.60f, C.GREY_L, C.GREY, C.GREY) }
            "children" -> { person(k, 0.20f, 0.92f, 0.52f, C.RED); woman(k, 0.5f, 0.92f, 0.58f, GOLD); person(k, 0.80f, 0.92f, 0.46f, C.GREEN, C.INK) }
            "together" -> { val cs = intArrayOf(C.RED, GOLD, C.GREEN, BLUE); for (i in 0 until 4) person(k, 0.17f + i * 0.22f, 0.76f, 0.50f, cs[i]); k.line(0.12f, 0.50f, 0.88f, 0.50f, 0.05f, SKIN); sub(k, "heart", 0.38f, 0.0f, 0.24f) }
            "first_xmas" -> { fir(k, 0.36f, 0.96f, 0.82f); starShape(k, 0.36f, 0.12f, 0.11f, GOLD); k.oval(0.60f, 0.38f, 0.38f, 0.38f, C.RED); k.text("1", 0.79f, 0.57f, 0.28f, C.WHITE) }
            "gave_back", "give_back2" -> { sub(k, "gift", 0.30f, 0.06f, 0.42f); k.rr(0.04f, 0.50f, 0.40f, 0.15f, 0.06f, 0xFF9A8F86.toInt()); k.rect(0f, 0.46f, 0.10f, 0.24f, PURPLE); k.rr(0.58f, 0.50f, 0.38f, 0.15f, 0.06f, SKIN); k.rect(0.90f, 0.46f, 0.10f, 0.24f, C.GREEN); Draw.arrow(k.p, k.x + 0.5f * k.s, k.y + 0.84f * k.s, 0.32f * k.s, "right", C.GREEN); if (name == "gave_back") sub(k, "check", 0.74f, 0.70f, 0.24f, C.GREEN) }
            "share" -> { k.oval(0.14f, 0.24f, 0.72f, 0.56f, PASTRY); k.rect(0.48f, 0.20f, 0.05f, 0.64f, C.PAPER); Draw.arrow(k.p, k.x + 0.10f * k.s, k.y + 0.14f * k.s, 0.24f * k.s, "left", C.GREEN); Draw.arrow(k.p, k.x + 0.90f * k.s, k.y + 0.14f * k.s, 0.24f * k.s, "right", C.GREEN) }
            "xmas_eve" -> { k.rr(0.02f, 0.02f, 0.96f, 0.60f, 0.06f, C.NIGHT); starShape(k, 0.22f, 0.20f, 0.08f, GOLD); k.oval(0.66f, 0.08f, 0.20f, 0.20f, 0xFFFDF3C4.toInt()); k.rect(0.04f, 0.62f, 0.92f, 0.08f, C.RED); k.rect(0.12f, 0.70f, 0.06f, 0.26f, WOOD_D); k.rect(0.82f, 0.70f, 0.06f, 0.26f, WOOD_D); draw(Icons.K(k.p, k.x + 0.36f * k.s, k.y + 0.30f * k.s, k.s * 0.30f), "candle"); k.oval(0.10f, 0.54f, 0.24f, 0.08f, C.WHITE); k.oval(0.68f, 0.54f, 0.24f, 0.08f, C.WHITE) }
            "fig" -> { k.poly(PURPLE, 0.5f, 0.12f, 0.80f, 0.56f, 0.70f, 0.86f, 0.30f, 0.86f, 0.20f, 0.56f); k.oval(0.18f, 0.40f, 0.64f, 0.52f, PURPLE); k.rect(0.47f, 0.04f, 0.06f, 0.14f, FIR); k.arc(0.5f, 0.64f, 0.20f, 100f, 200f, 0.03f, 0xFFA868B8.toInt()) }
            "date_fruit" -> { for ((x, y) in listOf(0.10f to 0.40f, 0.50f to 0.30f, 0.34f to 0.58f)) { k.oval(x, y, 0.44f, 0.26f, 0xFF7A3E1A.toInt()); k.oval(x + 0.08f, y + 0.05f, 0.20f, 0.06f, 0xFFB5733A.toInt()) }; k.line(0.56f, 0.32f, 0.70f, 0.08f, 0.03f, WOOD_D) }
            "orange" -> { k.oval(0.14f, 0.18f, 0.72f, 0.72f, 0xFFF08A3C.toInt()); k.oval(0.28f, 0.30f, 0.20f, 0.16f, 0xFFF9B37A.toInt()); k.poly(C.GREEN, 0.5f, 0.20f, 0.72f, 0.04f, 0.78f, 0.20f); k.rect(0.48f, 0.12f, 0.04f, 0.10f, WOOD_D) }
            "nougat" -> { k.rr(0.12f, 0.34f, 0.76f, 0.38f, 0.03f, C.GREY_L); k.rr(0.12f, 0.30f, 0.76f, 0.38f, 0.03f, C.WHITE); k.ring(0.12f, 0.30f, 0.76f, 0.38f, 0.03f, 0.012f, C.GREY); for ((x, y) in listOf(0.20f to 0.38f, 0.36f to 0.52f, 0.50f to 0.36f, 0.64f to 0.52f, 0.74f to 0.38f)) { k.oval(x, y, 0.10f, 0.08f, WOOD); k.oval(x + 0.06f, y + 0.08f, 0.05f, 0.04f, C.GREEN) } }
            "nuts" -> { draw(Icons.K(k.p, k.x, k.y + 0.10f * k.s, k.s * 0.56f), "walnut"); k.oval(0.54f, 0.40f, 0.40f, 0.44f, WOOD); k.oval(0.54f, 0.36f, 0.40f, 0.20f, 0xFFD9B98A.toInt()) }
            "shoes_tree" -> { fir(k, 0.5f, 0.78f, 0.74f); starShape(k, 0.5f, 0.07f, 0.07f, GOLD); val cs = intArrayOf(C.RED, BLUE, WOOD_D); for (i in 0 until 3) { k.rr(0.06f + i * 0.32f, 0.78f, 0.12f, 0.16f, 0.03f, cs[i]); k.rr(0.06f + i * 0.32f, 0.85f, 0.22f, 0.09f, 0.04f, cs[i]) } }

            // ---- the cake of kings ----
            "merry_xmas" -> { bubbleTo(k, 0.02f, 0.04f, 0.96f, 0.72f); fir(k, 0.30f, 0.70f, 0.58f); starShape(k, 0.68f, 0.36f, 0.16f, GOLD); k.poly(C.INK, 0.20f, 0.74f, 0.36f, 0.74f, 0.16f, 0.96f) }
            "happy_new_year" -> { bubbleTo(k, 0.02f, 0.04f, 0.96f, 0.72f); k.text("1", 0.24f, 0.42f, 0.40f, C.RED); k.text("JANV.", 0.66f, 0.30f, 0.17f, C.INK); starShape(k, 0.56f, 0.55f, 0.08f, GOLD); starShape(k, 0.80f, 0.55f, 0.08f, C.GREEN); k.poly(C.INK, 0.20f, 0.74f, 0.36f, 0.74f, 0.16f, 0.96f) }
            "good_health" -> { bubbleTo(k, 0.02f, 0.04f, 0.96f, 0.72f); sub(k, "heart", 0.20f, 0.12f, 0.50f); k.rect(0.71f, 0.28f, 0.20f, 0.07f, C.GREEN); k.rect(0.775f, 0.215f, 0.07f, 0.20f, C.GREEN); k.poly(C.INK, 0.20f, 0.74f, 0.36f, 0.74f, 0.16f, 0.96f) }
            "january" -> calendar(k, 0.08f, 0.08f, 0.84f, BLUE, "JANV.", 0.28f)
            "december" -> calendar(k, 0.08f, 0.08f, 0.84f, C.RED, "DÉC.", 0.30f)
            "new_year_day" -> { calendar(k, 0.08f, 0.08f, 0.84f, BLUE, "1", 0.50f); starShape(k, 0.80f, 0.82f, 0.13f, GOLD) }
            "you_too" -> { person(k, 0.22f, 0.94f, 0.66f, C.RED); person(k, 0.78f, 0.94f, 0.66f, BLUE); Draw.arrow(k.p, k.x + 0.5f * k.s, k.y + 0.36f * k.s, 0.24f * k.s, "right", C.GREEN); Draw.arrow(k.p, k.x + 0.5f * k.s, k.y + 0.62f * k.s, 0.24f * k.s, "left", C.GREEN) }
            "kings_cake" -> { galette(k, false); crown(k, 0.34f, 0.04f, 0.32f, GOLD) }
            "slice" -> { k.oval(0.06f, 0.58f, 0.88f, 0.30f, C.GREY_L); k.poly(PASTRY_D, 0.16f, 0.62f, 0.84f, 0.38f, 0.84f, 0.62f, 0.22f, 0.76f); k.poly(PASTRY, 0.16f, 0.56f, 0.70f, 0.22f, 0.84f, 0.40f, 0.20f, 0.64f); k.line(0.24f, 0.67f, 0.82f, 0.51f, 0.04f, CREAM) }
            "charm" -> { k.oval(0.18f, 0.78f, 0.64f, 0.14f, 0x33000000); mouse(k, 0.5f, 0.88f, 0.76f, C.WHITE); k.oval(0.60f, 0.08f, 0.10f, 0.10f, C.WHITE); starShape(k, 0.86f, 0.24f, 0.10f, GOLD) }
            "paper_crown" -> { k.poly(GOLD, 0.08f, 0.80f, 0.08f, 0.34f, 0.22f, 0.54f, 0.36f, 0.24f, 0.5f, 0.52f, 0.64f, 0.24f, 0.78f, 0.54f, 0.92f, 0.34f, 0.92f, 0.80f); k.rect(0.08f, 0.70f, 0.84f, 0.12f, GOLD_D); for (i in 0 until 4) k.oval(0.18f + i * 0.18f, 0.72f, 0.08f, 0.08f, if (i % 2 == 0) C.RED else BLUE) }
            "for_whom" -> { draw(Icons.K(k.p, k.x, k.y + 0.30f * k.s, k.s * 0.62f), "slice"); person(k, 0.80f, 0.92f, 0.60f, C.GREY_L, C.GREY, C.GREY); k.text("?", 0.80f, 0.16f, 0.32f, C.RED) }
            "found_it" -> { sub(k, "loupe", 0.0f, 0.10f, 0.72f); starShape(k, 0.32f, 0.40f, 0.14f, GOLD); sub(k, "check", 0.60f, 0.56f, 0.36f, C.GREEN) }
            "won" -> { person(k, 0.5f, 0.98f, 0.70f, C.RED); crown(k, 0.36f, 0.12f, 0.28f, GOLD); k.line(0.40f, 0.54f, 0.16f, 0.30f, 0.08f, C.RED); k.line(0.60f, 0.54f, 0.84f, 0.30f, 0.08f, C.RED); starShape(k, 0.14f, 0.16f, 0.09f, GOLD); starShape(k, 0.86f, 0.16f, 0.09f, GOLD) }
            "rotate" -> { k.arc(0.5f, 0.5f, 0.32f, -60f, 110f, 0.11f, C.INK); k.arc(0.5f, 0.5f, 0.32f, 110f, 220f, 0.11f, C.INK); k.poly(C.INK, 0.16f, 0.06f, 0.44f, 0.24f, 0.12f, 0.42f) }
            "under_table" -> { k.rect(0.04f, 0.26f, 0.92f, 0.10f, WOOD); k.rect(0.08f, 0.36f, 0.07f, 0.58f, WOOD_D); k.rect(0.85f, 0.36f, 0.07f, 0.58f, WOOD_D); person(k, 0.5f, 0.94f, 0.48f, C.RED); k.oval(0.34f, 0.14f, 0.32f, 0.12f, C.GREY_L); k.oval(0.38f, 0.10f, 0.24f, 0.12f, PASTRY) }
            else -> return Icons5.draw(k, name)
        }
        return true
    }
}
