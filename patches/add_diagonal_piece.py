from pathlib import Path

root = Path("BlockMaster")
game = root / "app/src/main/java/com/example/blockmaster/GameView.kt"
text = game.read_text()

old_shapes = '''        listOf("11", "11"), listOf("111", "111", "111"), listOf("111", "111"), listOf("11", "11", "11"),'''
new_shapes = '''        listOf("11", "11"), listOf("10", "01"), listOf("111", "111", "111"), listOf("111", "111"), listOf("11", "11", "11"),'''
assert old_shapes in text, "Original shape list changed; refusing to patch an unexpected source."
text = text.replace(old_shapes, new_shapes, 1)

old_colors = '''    private fun cubeL(i: Int) = if (theme == 4) 0xFFF2A8B8.toInt() else lights[i]
    private fun cubeD(i: Int) = if (theme == 4) 0xFFD8608A.toInt() else darks[i]'''
new_colors = '''    private fun cubeL(i: Int) = if (i == 5) 0xFF2588E8.toInt() else if (theme == 4) 0xFFF2A8B8.toInt() else lights[i]
    private fun cubeD(i: Int) = if (i == 5) 0xFF1457B8.toInt() else if (theme == 4) 0xFFD8608A.toInt() else darks[i]'''
assert old_colors in text, "Original cube color functions changed; refusing to patch an unexpected source."
text = text.replace(old_colors, new_colors, 1)

old_arrays = '''    private val cubeBase = arrayOfNulls<Paint>(5)
    private val cubeFace = arrayOfNulls<Paint>(5)'''
new_arrays = '''    private val cubeBase = arrayOfNulls<Paint>(6)
    private val cubeFace = arrayOfNulls<Paint>(6)'''
assert old_arrays in text, "Original paint arrays changed; refusing to patch an unexpected source."
text = text.replace(old_arrays, new_arrays, 1)

old_loop = '''        for (i in 0..4) {
            cubeBase[i] = Paint'''
new_loop = '''        for (i in 0..5) {
            cubeBase[i] = Paint'''
assert old_loop in text, "Original cube paint initialization changed; refusing to patch an unexpected source."
text = text.replace(old_loop, new_loop, 1)

old_tray = '''        do {
            t = Array(3) { Piece(pool.random(), (0..4).random()) }
            k++
        } while (k < 30 && t.none { it != null && fits(it) })'''
new_tray = '''        do {
            t = Array(3) {
                val shape = pool.random()
                Piece(shape, if (shape == listOf("10", "01")) 5 else (0..4).random())
            }
            k++
        } while (k < 30 && t.none { it != null && fits(it) })'''
assert old_tray in text, "Original tray generation changed; refusing to patch an unexpected source."
text = text.replace(old_tray, new_tray, 1)
game.write_text(text)

gradle = root / "app/build.gradle.kts"
gradle_text = gradle.read_text()
assert 'versionCode = 1' in gradle_text and 'versionName = "1.0"' in gradle_text, "Unexpected app version; refusing to overwrite it."
gradle_text = gradle_text.replace("versionCode = 1", "versionCode = 2", 1)
gradle_text = gradle_text.replace('versionName = "1.0"', 'versionName = "1.1"', 1)
gradle.write_text(gradle_text)

print("Added the two-cell diagonal blue piece; bumped app version to 1.1 (versionCode 2).")
