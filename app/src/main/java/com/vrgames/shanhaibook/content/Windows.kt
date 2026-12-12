package com.vrgames.shanhaibook.content

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pico.spatial.ui.design.Button
import com.pico.spatial.ui.design.Text
import com.vrgames.shanhaibook.ATLAS_ID
import com.vrgames.shanhaibook.MARKS_ID
import com.vrgames.shanhaibook.core.Pages
import com.vrgames.shanhaibook.game.Game

private val CardBg = Color(0x26F4EEE2)

/** 异兽图录: every creature back in its picture, with the classic's words, plain words and a fact. */
@Composable
fun AtlasWindow() {
    @Suppress("UNUSED_VARIABLE") val v = Game.version
    val b = Game.book
    Column(
        Modifier.fillMaxSize().background(WindowBg).padding(28.dp).verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        WindowHeader(ATLAS_ID, "Beast guide · ${b.creaturesBack.size}/6", 32.sp)
        Text("Each rescue unlocks a page. Read a passage from the Classic of Mountains and Seas and its story.", fontSize = 18.sp, color = Dim)
        for (p in b.pages) {
            val c = p.creature ?: continue
            val back = p.id in b.finished
            Column(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(CardBg).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                if (!back) {
                    Text("？？？　（${p.title.substringBefore(" · ")}）", fontSize = 24.sp, color = Dim)
                    Text("Finish its page to bring it here.", fontSize = 18.sp, color = Dim)
                } else {
                    Text("${c.name}　${c.source}", fontSize = 26.sp, color = Brass)
                    Text("Classic · ${c.original}", fontSize = 18.sp, color = LabelInk)
                    Text("Story · ${c.plain}", fontSize = 18.sp, color = LabelInk)
                    Text("Did you know? ${c.fact}", fontSize = 18.sp, color = Jade)
                }
            }
        }
        Text("Red seals ${b.seals.size}/7", fontSize = 24.sp, color = Cinnabar)
        if (b.seals.size >= 7) {
            Text("Mo’s note · All seven seals! I painted this book for myself. Now that you’ve helped my friends home, it belongs to us both.", fontSize = 19.sp, color = Brass)
        } else {
            Text("Look under the flaps for a red seal on each page. Find all seven for a message from Mo.", fontSize = 18.sp, color = Dim)
        }
        Text("Original story, characters and artwork inspired by the ancient Classic of Mountains and Seas.", fontSize = 15.sp, color = Dim)
    }
}

/** 书签: the pages (open one already reached), help for the page at hand, and the settings. */
@Composable
fun MarksWindow() {
    @Suppress("UNUSED_VARIABLE") val v = Game.version
    val b = Game.book
    Column(
        Modifier.fillMaxSize().background(WindowBg).padding(28.dp).verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        WindowHeader(MARKS_ID, "Bookmark", 32.sp)
        for ((i, p) in b.pages.withIndex()) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Button(onClick = { Game.goTo(i); Game.closeWindow(MARKS_ID) }, enabled = b.reachable(i) && i != b.index) {
                    Text(p.title, fontSize = 21.sp)
                }
                Text(
                    when {
                        i == b.index -> "Reading"
                        p.id in b.finished -> "Read" + if (p.id in b.seals) " · Seal ✓" else ""
                        b.reachable(i) -> "Ready"
                        else -> "Finish previous page"
                    },
                    fontSize = 18.sp,
                    color = if (p.id in b.finished) Jade else Dim,
                )
            }
        }
        Text("This page", fontSize = 24.sp, color = Jade)
        Text(b.page.check(b.state)?.let { "Left to do · ${it}" } ?: "Page complete.", fontSize = 19.sp, color = LabelInk)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { Game.hint(); Game.closeWindow(MARKS_ID) }) { Text("Hint", fontSize = 21.sp) }
            Button(onClick = { Game.restartPage() }) { Text("Restart page", fontSize = 21.sp) }
        }
        Text("Book height", fontSize = 24.sp, color = Dim)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Button(onClick = { Game.raise(-0.05f) }) { Text("Lower", fontSize = 21.sp) }
            Button(onClick = { Game.raise(0.05f) }) { Text("Raise", fontSize = 21.sp) }
            Text("${(Game.height * 100).toInt()} cm above table", fontSize = 18.sp, color = Dim)
        }
        Button(onClick = { Game.toggleMusic() }) { Text(if (Game.musicOn) "Music on" else "Music off", fontSize = 21.sp) }
        Text("${Pages.all.size} pages · Autosaved", fontSize = 16.sp, color = Dim)
    }
}
