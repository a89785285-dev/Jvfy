from pathlib import Path

root = Path("BlockMaster")
game = root / "app/src/main/java/com/example/blockmaster/GameView.kt"
source = game.read_text(encoding="utf-8")

shape_line = '        listOf("11", "11"), listOf("111", "111", "111"),'
assert source.count(shape_line) == 1, "Unexpected original shape list."
source = source.replace(shape_line,
    '        listOf("11", "11"), listOf("10", "01"), listOf("111", "111", "111"),', 1)

old_colors = '''    private fun cubeL(i: Int) = if (theme == 4) 0xFFF2A8B8.toInt() else lights[i]
    private fun cubeD(i: Int) = if (theme == 4) 0xFFD8608A.toInt() else darks[i]'''
new_colors = '''    private fun cubeL(i: Int) = if (i == 5) 0xFF2588E8.toInt() else if (theme == 4) 0xFFF2A8B8.toInt() else lights[i]
    private fun cubeD(i: Int) = if (i == 5) 0xFF1457B8.toInt() else if (theme == 4) 0xFFD8608A.toInt() else darks[i]'''
assert source.count(old_colors) == 1, "Unexpected cube color functions."
source = source.replace(old_colors, new_colors, 1)

old_arrays = '''    private val cubeBase = arrayOfNulls<Paint>(5)
    private val cubeFace = arrayOfNulls<Paint>(5)'''
new_arrays = '''    private val cubeBase = arrayOfNulls<Paint>(6)
    private val cubeFace = arrayOfNulls<Paint>(6)'''
assert source.count(old_arrays) == 1, "Unexpected paint arrays."
source = source.replace(old_arrays, new_arrays, 1)

assert source.count("        for (i in 0..4) {") == 1, "Unexpected paint initialization loop."
source = source.replace("        for (i in 0..4) {", "        for (i in 0..5) {", 1)

old_tray = "            t = Array(3) { Piece(pool.random(), (0..4).random()) }"
new_tray = '''            t = Array(3) {
                val shape = pool.random()
                Piece(shape, if (shape == listOf("10", "01")) 5 else (0..4).random())
            }'''
assert source.count(old_tray) == 1, "Unexpected tray generation code."
source = source.replace(old_tray, new_tray, 1)

# Keep the existing SharedPreferences save format so earlier saved progress remains readable.
assert 'fun saveNow()' in source and 'private fun resume(): Boolean' in source
assert 'putString("save"' in source and 'prefs.getString("save", null)' in source
game.write_text(source, encoding="utf-8")

activity = root / "app/src/main/java/com/example/blockmaster/MainActivity.kt"
activity_source = activity.read_text(encoding="utf-8")
assert "game.saveNow()" in activity_source and "override fun onPause()" in activity_source
if "override fun onStop()" not in activity_source:
    old = '''    override fun onPause() {
        super.onPause()
        game.saveNow()
    }
}'''
    new = '''    override fun onPause() {
        game.saveNow()
        super.onPause()
    }

    override fun onStop() {
        game.saveNow()
        super.onStop()
    }
}'''
    assert old in activity_source, "Unexpected Activity lifecycle; refusing to edit."
    activity_source = activity_source.replace(old, new, 1)
activity.write_text(activity_source, encoding="utf-8")

gradle = root / "app/build.gradle.kts"
gradle_source = gradle.read_text(encoding="utf-8")
assert 'versionCode = 1' in gradle_source and 'versionName = "1.0"' in gradle_source
gradle_source = gradle_source.replace("versionCode = 1", "versionCode = 3", 1)
gradle_source = gradle_source.replace('versionName = "1.0"', 'versionName = "1.2"', 1)
gradle.write_text(gradle_source, encoding="utf-8")

print("PATCH_OK: diagonal blue piece + preserved save/resume + lifecycle save + v1.2/code3")
