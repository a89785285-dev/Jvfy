from pathlib import Path
import re

root = Path("BlockMaster")
game = root / "app/src/main/java/com/example/blockmaster/GameView.kt"
source = game.read_text(encoding="utf-8")

# Insert the exact two-square diagonal footprint into the existing piece pool.
marker = "private val shapes = listOf("
assert source.count(marker) == 1, "Could not identify the existing piece pool."
shape_end = source.find("\\n    )", source.index(marker))
assert shape_end > 0, "Could not find the end of the existing piece pool."
shape_block = source[source.index(marker):shape_end]
if 'listOf("10", "01")' not in shape_block:
    source = source.replace(marker, marker + '\\n        listOf("10", "01"),', 1)

# Reserve palette index 5 for a permanent blue color, leaving all five old palettes intact.
for fn, color in [("cubeL", "0xFF2588E8.toInt()"), ("cubeD", "0xFF1457B8.toInt()")]:
    pattern = rf"(?m)^(\\s*private fun {fn}\\(i: Int\\) = )(.*)$"
    source, count = re.subn(pattern, lambda m: m.group(1) + f"if (i == 5) {color} else (" + m.group(2) + ")", source, count=1)
    assert count == 1, f"Could not safely extend {fn} color function."

# Allocate one extra paint pair and initialize it with the existing paint routine.
source, count = re.subn(r"arrayOfNulls<Paint>\\(5\\)", "arrayOfNulls<Paint>(6)", source)
assert count == 2, f"Expected two paint arrays, found {count}."
paint_start = source.index("private fun cubePaints()")
paint_end = source.find("\\n    }", paint_start)
assert paint_end > paint_start, "Could not locate cube paint initialization."
block = source[paint_start:paint_end]
block, count = re.subn(r"for \\(i in 0\\.\\.4\\)", "for (i in 0..5)", block, count=1)
assert count == 1, "Could not extend cube paint initialization loop."
source = source[:paint_start] + block + source[paint_end:]

# Give only this shape the reserved blue index; every old shape keeps its random palette.
old_tray = "t = Array(3) { Piece(pool.random(), (0..4).random()) }"
new_tray = """t = Array(3) {
                val shape = pool.random()
                Piece(shape, if (shape == listOf("10", "01")) 5 else (0..4).random())
            }"""
assert source.count(old_tray) == 1, "Could not identify the original tray generator."
source = source.replace(old_tray, new_tray, 1)

# The original app already has a persistent save/resume format. Keep its keys and data layout intact.
assert "fun saveNow()" in source and "private fun resume(): Boolean" in source
assert 'putString("save"' in source and 'prefs.getString("save", null)' in source
game.write_text(source, encoding="utf-8")

activity = root / "app/src/main/java/com/example/blockmaster/MainActivity.kt"
activity_source = activity.read_text(encoding="utf-8")
assert "game.saveNow()" in activity_source and "override fun onPause()" in activity_source
if "override fun onStop()" not in activity_source:
    pos = activity_source.rfind("}")
    assert pos >= 0, "Could not safely add the Activity stop hook."
    activity_source = activity_source[:pos] + """    override fun onStop() {
        game.saveNow()
        super.onStop()
    }
""" + activity_source[pos:]
activity.write_text(activity_source, encoding="utf-8")

gradle = root / "app/build.gradle.kts"
gradle_source = gradle.read_text(encoding="utf-8")
code = re.search(r"versionCode\\s*=\\s*(\\d+)", gradle_source)
name = re.search(r'versionName\\s*=\\s*"([^"]+)"', gradle_source)
assert code and name, "Could not identify app version fields."
gradle_source = gradle_source[:code.start(1)] + "3" + gradle_source[code.end(1):]
name = re.search(r'versionName\\s*=\\s*"([^"]+)"', gradle_source)
gradle_source = gradle_source[:name.start(1)] + "1.2" + gradle_source[name.end(1):]
gradle.write_text(gradle_source, encoding="utf-8")

print("PATCH_OK: diagonal blue piece added; original save data format preserved; onPause/onStop persistence; v1.2/code3.")
