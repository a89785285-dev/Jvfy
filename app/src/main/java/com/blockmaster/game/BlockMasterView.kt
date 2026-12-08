package com.blockmaster.game

import android.content.Context
import android.graphics.*
import android.view.MotionEvent
import android.view.View
import com.blockmaster.core.*
import kotlin.math.*

class BlockMasterView(context: Context) : View(context) {
    private val prefs = context.getSharedPreferences("block_master", Context.MODE_PRIVATE)
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val session = GameSession(initialCoins = prefs.getInt("coins", 52828))
    private var screen = Screen.HOME
    private var selected = -1
    private var dragging = -1
    private var dragX = 0f
    private var dragY = 0f
    private var world = 1
    private var stage = 1
    private var levelScore = 0
    private var levelLines = 0
    private var levelRows = 0
    private var levelColumns = 0
    private var message = ""
    private var messageUntil = 0L
    private var best = prefs.getInt("best", 76153)
    private var coinsAtStart = session.coins
    private val unlocked = IntArray(10) { i -> prefs.getInt("world_${i+1}", if(i==0) 1 else 0) }
    private val stageStars = HashMap<Int, Int>()
    private enum class Screen { HOME, CLASSIC, WORLDS, STAGES, LEVEL }

    private val bgTop = Color.rgb(48, 128, 246)
    private val bgBottom = Color.rgb(7, 35, 112)
    private val colors = mapOf("yellow" to Color.rgb(255,190,35), "orange" to Color.rgb(255,135,30),
        "sky" to Color.rgb(38,190,255), "purple" to Color.rgb(170,105,255),
        "green" to Color.rgb(55,220,135), "pink" to Color.rgb(255,90,170))

    init { isFocusable = true; session.setBest(best) }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val sx = width / 390f
        val sy = height / 844f
        canvas.save()
        canvas.scale(sx, sy)
        val bg = LinearGradient(0f,0f,0f,844f,bgTop,bgBottom,Shader.TileMode.CLAMP)
        paint.shader=bg; canvas.drawRect(0f,0f,390f,844f,paint); paint.shader=null
        when(screen) {
            Screen.HOME -> drawHome(canvas)
            Screen.CLASSIC -> drawGame(canvas,false)
            Screen.WORLDS -> drawWorlds(canvas)
            Screen.STAGES -> drawStages(canvas)
            Screen.LEVEL -> drawGame(canvas,true)
        }
        if(message.isNotEmpty() && System.currentTimeMillis()<messageUntil) {
            rounded(canvas,55f,390f,335f,445f,18f,Color.rgb(5,28,85),Color.WHITE,2f)
            text(canvas,message,195f,420f,18f,Color.WHITE,true,Paint.Align.CENTER)
            postInvalidateDelayed(150)
        }
        canvas.restore()
    }

    private fun rounded(c:Canvas,l:Float,t:Float,r:Float,b:Float,rad:Float,color:Int,stroke:Int?=null,sw:Float=1f) {
        paint.shader=null; paint.color=color; paint.style=Paint.Style.FILL
        c.drawRoundRect(l,t,r,b,rad,rad,paint)
        if(stroke!=null){paint.color=stroke;paint.style=Paint.Style.STROKE;paint.strokeWidth=sw;c.drawRoundRect(l,t,r,b,rad,rad,paint);paint.style=Paint.Style.FILL}
    }
    private fun text(c:Canvas,s:String,x:Float,y:Float,size:Float,color:Int,bold:Boolean=false,align:Paint.Align=Paint.Align.LEFT) {
        paint.shader=null;paint.color=color;paint.textSize=size;paint.typeface=if(bold) Typeface.create("sans-serif",Typeface.BOLD) else Typeface.create("sans-serif",Typeface.NORMAL);paint.textAlign=align;paint.style=Paint.Style.FILL;c.drawText(s,x,y,paint)
    }
    private fun button(c:Canvas,label:String,l:Float,t:Float,r:Float,b:Float,color:Int) {
        rounded(c,l,t+5,r,b+5,18f,Color.rgb(110,65,10))
        rounded(c,l,t,r,b,18f,color,Color.argb(180,255,255,255),2f)
        text(c,label,(l+r)/2,(t+b)/2+8,if(label.length>12)18f else 22f,Color.WHITE,true,Paint.Align.CENTER)
    }
    private fun drawHome(c:Canvas) {
        text(c,"♛",195f,285f,48f,Color.rgb(255,195,30),true,Paint.Align.CENTER)
        text(c,"BLOCK MASTER",195f,335f,32f,Color.WHITE,true,Paint.Align.CENTER)
        text(c,"P U Z Z L E",195f,365f,14f,Color.rgb(220,240,255),true,Paint.Align.CENTER)
        button(c,"∞  CLASSIC",46f,410f,344f,485f,Color.rgb(255,169,12))
        button(c,"LEVEL",46f,505f,344f,580f,Color.rgb(70,195,35))
        text(c,"Coins  ${session.coins}",195f,635f,19f,Color.WHITE,true,Paint.Align.CENTER)
    }
    private fun drawGame(c:Canvas,level:Boolean) {
        circleButton(c,"⌂",42f,92f); scoreCard(c,"SCORE",if(level) levelScore else session.score,76f,58f,202f,116f)
        scoreCard(c,if(level) "LEVEL $stage" else "♛ BEST",if(level) goalTarget() else best,214f,58f,318f,116f)
        circleButton(c,"☼",348f,92f)
        rounded(c,296f,132f,374f,160f,12f,Color.rgb(30,104,205),Color.argb(150,255,255,255),1f)
        text(c,"↻ Restart",335f,151f,13f,Color.WHITE,true,Paint.Align.CENTER)
        val boardLeft=18f;val boardTop=170f;val cell=43f;val gap=3f
        rounded(c,13f,165f,377f,518f,24f,Color.rgb(28,83,166),Color.rgb(125,184,255),3f)
        for(r in 0..7) for(col in 0..7) {
            val l=boardLeft+col*(cell+gap);val t=boardTop+r*(cell+gap)
            val color=session.board.colorAt(r,col)?.let{colors[it]?:Color.YELLOW}?:Color.rgb(10,38,105)
            rounded(c,l,t,l+cell,t+cell,8f,color,Color.argb(80,0,0,0),2f)
            if(session.board.colorAt(r,col)!=null) rounded(c,l+4,t+4,l+cell-4,t+cell-4,5f,lighten(color))
        }
        if(level) {
            text(c,"Goal: ${goalLabel()}",195f,560f,15f,Color.WHITE,true,Paint.Align.CENTER)
            text(c,"Progress: ${goalProgress()} / ${goalTargetValue()}",195f,584f,14f,Color.WHITE,false,Paint.Align.CENTER)
        }
        val trayTop=610f
        for(i in 0..2) {
            val l=17f+i*120f
            rounded(c,l,trayTop,l+112f,750f,22f,Color.argb(55,7,27,90))
            val p=session.pieces.getOrNull(i)
            if(p!=null) drawPiece(c,p,l+56f,trayTop+48f,18f, i==dragging)
        }
        rounded(c,17f,775f,75f,834f,18f,Color.rgb(55,111,210))
        text(c,"↶",46f,815f,30f,Color.WHITE,true,Paint.Align.CENTER)
        rounded(c,112f,775f,278f,834f,24f,Color.rgb(12,40,115))
        text(c,"🪙  ${session.coins}",195f,812f,20f,Color.WHITE,true,Paint.Align.CENTER)
        rounded(c,315f,775f,373f,834f,18f,Color.rgb(45,135,240))
        text(c,"⟳",344f,815f,30f,Color.WHITE,true,Paint.Align.CENTER)
        if(level) text(c,"HOME",195f,860f,12f,Color.WHITE,false,Paint.Align.CENTER)
    }
    private fun drawPiece(c:Canvas,p:Piece,cx:Float,cy:Float,size:Float,drag:Boolean) {
        val w=p.columns*size;val h=p.rows*size
        val ox=cx-w/2;val oy=cy-h/2
        for(cell in p.cells) {
            val l=ox+cell.column*size;val t=oy+cell.row*size
            val color=colors[p.color]?:Color.CYAN
            rounded(c,l,t,l+size-2,t+size-2,5f,color,Color.argb(120,255,255,255),1f)
            rounded(c,l+3,t+3,l+size-5,t+size-5,3f,lighten(color))
        }
    }
    private fun lighten(color:Int):Int = Color.rgb(min(255,Color.red(color)+35),min(255,Color.green(color)+35),min(255,Color.blue(color)+35))
    private fun circleButton(c:Canvas,label:String,x:Float,y:Float) {
        paint.color=Color.argb(100,220,240,255);c.drawCircle(x,y,24f,paint)
        text(c,label,x,y+9,27f,Color.WHITE,true,Paint.Align.CENTER)
    }
    private fun scoreCard(c:Canvas,label:String,value:Int,l:Float,t:Float,r:Float,b:Float) {
        rounded(c,l,t,r,b,17f,Color.rgb(24,65,143),Color.argb(130,150,200,255),2f)
        text(c,label,l+12,t+20,11f,Color.rgb(120,205,255),true)
        text(c,value.toString(),l+13,t+47,25f,Color.WHITE,true)
    }
    private fun drawWorlds(c:Canvas) {
        text(c,"LEVEL WORLDS",195f,65f,25f,Color.WHITE,true,Paint.Align.CENTER)
        text(c,"Choose your world",195f,92f,14f,Color.WHITE,false,Paint.Align.CENTER)
        for(i in 0 until 10) {
            val col=i%2;val row=i/2;val l=24f+col*177f;val t=125f+row*132f
            val open=unlocked[i]>0
            rounded(c,l,t,l+160,t+105,18f,if(open) Color.rgb(43,145,210) else Color.rgb(30,55,105),Color.argb(160,255,255,255),2f)
            text(c,if(open) "WORLD ${i+1}" else "🔒 WORLD ${i+1}",l+80,t+42,18f,Color.WHITE,true,Paint.Align.CENTER)
            text(c,if(open) "Stage ${unlocked[i]} / 100" else "Locked",l+80,t+70,13f,Color.WHITE,false,Paint.Align.CENTER)
        }
        button(c,"BACK",120f,805f,270f,850f,Color.rgb(35,110,220))
    }
    private fun drawStages(c:Canvas) {
        text(c,"WORLD $world",195f,58f,25f,Color.WHITE,true,Paint.Align.CENTER)
        text(c,"100 stages",195f,84f,14f,Color.WHITE,false,Paint.Align.CENTER)
        for(i in 1..100) {
            val col=(i-1)%5;val row=(i-1)/5
            val x=42f+col*77f;val y=130f+row*32f
            val open=i<=unlocked[world-1]
            paint.color=if(open) Color.rgb(67,177,40) else Color.rgb(25,55,115)
            c.drawCircle(x,y,13f,paint)
            text(c,if(open) i.toString() else "•",x,y+5,11f,Color.WHITE,true,Paint.Align.CENTER)
        }
        button(c,"BACK",120f,805f,270f,850f,Color.rgb(35,110,220))
    }
    private fun goalTarget() = 1 + (stage-1)/20
    private fun goalLabel() = when ((stage - 1) % 3) {
        0 -> "Clear rows"
        1 -> "Clear columns"
        else -> "Reach score"
    }
    private fun goalProgress() = when ((stage - 1) % 3) {
        0 -> levelRows
        1 -> levelColumns
        else -> levelScore
    }
    private fun goalTargetValue() = if ((stage - 1) % 3 == 2) goalTarget() * 250 else goalTarget()
    private fun toast(s:String) { message=s;messageUntil=System.currentTimeMillis()+1300;invalidate() }

    override fun onTouchEvent(e:MotionEvent):Boolean {
        val x=e.x/(width/390f);val y=e.y/(height/844f)
        when(e.action) {
            MotionEvent.ACTION_DOWN -> {
                if(screen==Screen.CLASSIC || screen==Screen.LEVEL) {
                    if(y in 600f..755f) { dragging=((x/130f).toInt()).coerceIn(0,2);selected=dragging;dragX=x;dragY=y;invalidate() }
                    else {dragging=-1}
                }
                return true
            }
            MotionEvent.ACTION_MOVE -> { if(dragging>=0){dragX=x;dragY=y;invalidate()};return true }
            MotionEvent.ACTION_UP -> {
                when(screen) {
                    Screen.HOME -> when { y in 400f..495f -> startClassic(); y in 500f..590f -> screen=Screen.WORLDS }
                    Screen.CLASSIC,Screen.LEVEL -> handleGameTap(x,y)
                    Screen.WORLDS -> {
                        if(y>790f) screen=Screen.HOME else if(y in 115f..785f) {
                            val col=if(x<195) 0 else 1;val row=((y-125)/132).toInt()
                            val w=row*2+col+1
                            if(w in 1..10 && unlocked[w-1]>0){world=w;screen=Screen.STAGES}
                        }
                    }
                    Screen.STAGES -> {
                        if(y>790f) screen=Screen.WORLDS else if(y in 115f..770f) {
                            val col=((x-29)/77).toInt();val row=((y-117)/32).toInt();val n=row*5+col+1
                            if(n in 1..100 && n<=unlocked[world-1]) startLevel(n)
                        }
                    }
                }
                dragging=-1;invalidate();return true
            }
        }
        return true
    }
    private fun startClassic() {
        screen=Screen.CLASSIC;session.restart();coinsAtStart=session.coins;selected=-1;invalidate()
    }
    private fun startLevel(n:Int) {
        stage=n;levelScore=0;levelLines=0;levelRows=0;levelColumns=0;session.restart();screen=Screen.LEVEL;invalidate()
    }
    private fun handleGameTap(x:Float,y:Float) {
        if(y<125f && x<65f) { screen=Screen.HOME;persist();return }
        if(y<125f && x>315f) { toast("Settings");return }
        if(y in 125f..165f && x>290f) { if(screen==Screen.CLASSIC) startClassic() else startLevel(stage); toast("Game restarted"); return }
        if(y in 775f..845f && x<90f) { if(!session.undo()) toast("Not enough coins");else invalidate();persist();return }
        if(y in 775f..845f && x>300f) { if(!session.shuffle()) toast("Not enough coins");else invalidate();persist();return }
        if(y in 170f..540f) {
            val col=((x-18f)/46f).toInt();val row=((y-170f)/46f).toInt()
            val idx=if(dragging>=0) dragging else selected
            if(idx<0){toast("Choose a block first");return}
            val result=session.place(idx,row,col)
            if(result==null){toast("That move does not fit");return}
            if(screen==Screen.LEVEL){levelScore+=result.points;levelLines+=result.clearedLines;levelRows+=result.clearedRows;levelColumns+=result.clearedColumns}
            selected=-1
            if(result.gameOver) {
                if(screen==Screen.CLASSIC) { val reward=session.endRoundReward();toast("Game over! +$reward coins") }
                else toast("Try again")
            } else if (screen == Screen.LEVEL && levelProgressComplete()) {
                val next = max(unlocked[world - 1], stage + 1).coerceAtMost(100)
                unlocked[world - 1] = next
                prefs.edit().putInt("world_$world", next).apply()

                if (stage == 100 && world < unlocked.size) {
                    val nextWorld = world + 1
                    unlocked[nextWorld - 1] = max(unlocked[nextWorld - 1], 1)
                    prefs.edit().putInt("world_$nextWorld", unlocked[nextWorld - 1]).apply()
                    toast("World complete!")
                    screen = Screen.WORLDS
                } else if (stage == 100) {
                    toast("All worlds complete!")
                    screen = Screen.WORLDS
                } else {
                    toast("Stage complete!")
                    screen = Screen.STAGES
                }
            }
            best=max(best,session.best);persist()
        } else if(y in 600f..755f) {selected=((x/130f).toInt()).coerceIn(0,2)}
        invalidate()
    }
    private fun levelProgressComplete(): Boolean = when ((stage - 1) % 3) {
        0 -> levelRows >= goalTarget()
        1 -> levelColumns >= goalTarget()
        else -> levelScore >= goalTarget() * 250
    }
    private fun persist() {
        prefs.edit().putInt("coins",session.coins).putInt("best",best).apply()
    }
}
