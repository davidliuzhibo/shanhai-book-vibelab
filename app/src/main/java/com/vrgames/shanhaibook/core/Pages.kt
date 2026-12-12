package com.vrgames.shanhaibook.core

import com.vrgames.shanhaibook.core.Mechanism.Flap
import com.vrgames.shanhaibook.core.Mechanism.Tab
import com.vrgames.shanhaibook.core.Mechanism.Wheel

/**
 * The eight pages of 《山海图》. The creatures and their words come from the 山海经 (public domain);
 * the story of the ink drop and the little painter 墨生 is ours. No page uses a violent passage.
 */
object Pages {
    val jingwei = Creature(
        "jingwei", "Jingwei", "Northern Mountains",
        "A crowlike bird, red of foot, white of beak, calls her own name. Once the Flame Emperor’s daughter, she bears twigs and stones to fill the Eastern Sea.",
        "Nüwa, the emperor’s youngest daughter, never returned from the sea. As Jingwei, a little bird with a patterned head, she makes the flight from the western hills each day.",
        "Jingwei filling the sea is a Chinese expression for unshakable resolve.",
    )
    val fox = Creature(
        "fox", "Nine-Tailed Fox", "Southern Mountains",
        "Three hundred li east lies Green Hill. A fox with nine tails calls like a child.",
        "Jade lies on the southern slopes and blue ore to the north. In the hills you might hear a baby cry. It could be the fox.",
        "In Han stone carvings, the fox joins the white rabbit and three-legged crow as a sign of good fortune.",
    )
    val kaiming = Creature(
        "kaiming", "Kaiming", "West Within the Seas",
        "South of Kunlun is a chasm three hundred fathoms deep. On the mountain stands Kaiming, tiger-bodied, nine human faces turned east.",
        "The great guardian watches the deep gorge. Each of its nine heads has a human face.",
        "Kaiming guards the nine gates of Kunlun. Mo gave this one a friendly smile.",
    )
    val jinwu = Creature(
        "jinwu", "Golden Crow", "Eastern Seas & Wilds",
        "Ten suns bathe at the Fusang tree. Nine rest on lower branches, one above. As one returns another leaves, each borne by a crow.",
        "At the Valley of Hot Springs the ten suns take turns. Each day one crow lifts its sun from the branches and flies across the sky.",
        "The Golden Crow became another name for the sun.",
    )
    val zhulong = Creature(
        "zhulong", "Torch Dragon", "North Beyond the Seas",
        "When the god of Mount Zhong looks out, day comes. His closed eyes bring night. His breath brings winter and summer. His face is human, his body a scarlet serpent.",
        "Zhuyin lives beneath the mountain. He eats and drinks nothing. Whenever he breathes, the wind rises.",
        "Zhuyin, also called the Torch Dragon, rules day, night and the seasons.",
    )
    val dijiang = Creature(
        "dijiang", "Dijiang", "Western Mountains",
        "A spirit like a yellow sack glows red as fire. Six feet, four wings, no face. Yet Dijiang knows song and dance.",
        "On the Heavenly Mountain lives a spirit with six feet and four wings. Though it has no eyes or ears, it knows every dance.",
        "Dijiang often represents the chaos before the world took shape.",
    )

    /** What the narrator reads for each creature (narration/<id>.ogg), and for the last page. */
    val VOICE = mapOf(
        "jingwei" to "Jingwei was once the Flame Emperor’s youngest daughter. Lost in the Eastern Sea, she became a bird with a patterned head, white beak and red feet. Each day she carries twigs and stones from the western hills to fill the sea.",
        "fox" to "A baby cries on Green Hill. Is it the Nine-Tailed Fox? Han artists carved this lucky creature beside white rabbits and three-legged crows.",
        "kaiming" to "Kaiming faces east atop Kunlun. A tiger’s body carries nine human faces, one for each gate of the mountain.",
        "jinwu" to "Ten suns bathe at the Fusang tree. Each day a crow takes one across the sky. People came to call the sun itself the Golden Crow.",
        "zhulong" to "The scarlet Torch Dragon has a human face and a serpent’s body. Its eyes bring day and night. Its breath makes wind and brings winter and summer.",
        "dijiang" to "Dijiang glows like fire on the Heavenly Mountain. With six feet and four wings, this faceless spirit of chaos loves to sing and dance.",
        "ending" to "You’ve finished Mo’s atlas. Over two thousand years ago the Classic of Mountains and Seas gathered tales of strange lands, beasts and spirits. All your friends are home now. They’ll be waiting when you open the book again.",
    )

    /** The 帝江 page: the score, in the order the instruments must sound. */
    val SCORE = listOf("drum", "bell", "flute", "gong")
    private val NOTE_NAMES = mapOf("drum" to "Drum", "bell" to "Bell", "flute" to "Flute", "gong" to "Gong")

    /** The 九尾狐 page: tails behind each hiding place. */
    val TAILS = mapOf("tree" to 2, "rock" to 1, "bush" to 2, "grass" to 2, "cloud" to 2)
    fun tails(s: PageState): Int {
        var n = 0
        for (k in listOf("tree", "rock", "bush")) if (s.open(k)) n += TAILS[k]!!
        if (s.open("grass")) n += TAILS["grass"]!!
        if (s.step("cloud") == 2) n += TAILS["cloud"]!!
        return n
    }

    /** The 开明兽 page: where each wheel's three heads must face (0 north .. 3 west), as the star chart shows. */
    val HEADS = mapOf("heads1" to 1, "heads2" to 3, "heads3" to 2)
    private val DIRS = listOf("North", "East", "South", "West")

    /** The 金乌 page: the crow whose day it is (the calendar says 第七日). */
    const val TODAY = 6

    val all: List<Page> = listOf(
        Page(
            "study", "Prologue · The studio",
            "Try Mo’s paper mechanisms. Pull the curtain, turn the lamp to 3 and lift the inkstone lid.",
            listOf(Tab("curtain", "Curtain"), Wheel("lamp", "Lamp", 4), Flap("inkstone", "Inkstone lid")),
            check = { s ->
                when {
                    !s.open("curtain") -> "Pinch the red tab below the page and pull it toward you."
                    s.step("lamp") != 2 -> "Turn the lamp to 3. Now at ${s.step("lamp") + 1}. Pinch the rim and drag sideways."
                    !s.open("inkstone") -> "Tap the inkstone lid."
                    else -> null
                }
            },
            say = { s, m -> if (m.id == "inkstone" && s.open("inkstone")) "A red seal in the inkstone! Find one on every page for a surprise." else null },
            seal = "inkstone",
        ),
        Page(
            "sea", "1 · Eastern Sea · Jingwei",
            "An ink drop scattered the beasts. Lower the tide with the wheel. Pull the tab so Jingwei can carry a pebble to the reef.",
            listOf(Wheel("tide", "Tide", 3), Tab("bird", "Jingwei"), Flap("rock", "Shore rock")),
            check = { s ->
                when {
                    s.step("tide") != 2 -> "The pebble is underwater. Turn the tide wheel to 3."
                    !s.open("bird") -> "Pull the tab to fly Jingwei to the reef with the pebble."
                    else -> null
                }
            },
            allow = { s, m, to ->
                if (m.id == "bird" && to > 0 && s.step("tide") != 2) "Lower the tide so Jingwei can reach the pebble." else null
            },
            creature = jingwei,
            seal = "rock",
        ),
        Page(
            "fox", "2 · Green Hill · The fox",
            "Find nine missing tails among trees, rocks, bushes, grass and clouds.",
            listOf(Flap("tree", "Pine"), Flap("rock", "Boulder"), Flap("bush", "Bush"), Tab("grass", "Grass"), Wheel("cloud", "Cloud", 4), Flap("moss", "Mossy rock")),
            check = { s -> val n = tails(s); if (n < 9) "${9 - n} tails left (${n}/9). Lift the pine, rock and bush. Pull the grass and turn the cloud." else null },
            say = { s, m ->
                when (m.id) {
                    "moss" -> if (s.open("moss")) "A red seal under the mossy rock!" else null
                    "cloud" -> if (s.step("cloud") == 2) "Two tails behind the cloud! (${tails(s)}/9)" else "Keep turning the cloud."
                    else -> if (s[m.id] > 0.5) "Found ${TAILS[m.id]}! (${tails(s)}/9)" else null
                }
            },
            creature = fox,
            seal = "moss",
            hints = listOf(
                { s: PageState -> s.open("tree") && s.open("rock") && s.open("bush") } to "Lift the pine, boulder and bush first.",
                { s: PageState -> s.open("grass") } to "Pull the grass out.",
                { s: PageState -> s.step("cloud") == 2 } to "Turn the cloud to 3.",
            ),
        ),
        Page(
            "gate", "3 · Kunlun · Kaiming",
            "Three groups of heads guard the gate. Match the wheels from left to right to the red arrows on the star chart. North is up.",
            listOf(Wheel("heads1", "Left heads", 4), Wheel("heads2", "Middle heads", 4), Wheel("heads3", "Right heads", 4), Flap("stone", "Stone tablet")),
            check = { s ->
                val wrong = HEADS.entries.firstOrNull { (k, v) -> s.step(k) != v }
                if (wrong == null) null else {
                    val name = (s.page.mech(wrong.key) as Wheel).label
                    "${name} should face ${DIRS[wrong.value]}. Now facing ${DIRS[s.step(wrong.key)]}. Check the chart."
                }
            },
            creature = kaiming,
            seal = "stone",
        ),
        Page(
            "sun", "4 · Fusang · Golden Crow",
            "Ten crows, one sun per day. The calendar says day seven. Turn the wheel to crow 7 and pull the tab to send it out.",
            listOf(Wheel("crow", "Pick a crow", 10), Tab("go", "Fly"), Flap("hollow", "Tree hollow")),
            check = { s -> if (!s.open("go")) "Select crow 7. Now at ${s.step("crow") + 1}. Pull the tab to fly." else null },
            allow = { s, m, to ->
                when {
                    m.id == "go" && to > 0 && s.step("crow") != TODAY -> "Today belongs to crow 7, not ${s.step("crow") + 1}. Only one sun at a time!"
                    m.id == "crow" && s.open("go") -> "Today’s crow has already left."
                    else -> null
                }
            },
            creature = jinwu,
            seal = "hollow",
        ),
        Page(
            "dragon", "5 · Mount Zhong · Torch Dragon",
            "Pull the tab to open or close the dragon’s eyes. Let the deer home by day and the owl by night.",
            listOf(Tab("eyes", "Dragon eyes"), Flap("cave", "Deer cave"), Flap("nest", "Owl nest"), Flap("boulder", "Foot of the mountain")),
            check = { s ->
                when {
                    !s.open("cave") -> "Open the dragon’s eyes for daylight, then open the cave."
                    !s.open("nest") -> "Close the dragon’s eyes for night, then open the nest."
                    else -> null
                }
            },
            allow = { s, m, to ->
                when {
                    m.id == "cave" && to > 0.5 && !s.open("eyes") -> "The deer fears the dark. Open the dragon’s eyes."
                    m.id == "nest" && to > 0.5 && s.open("eyes") -> "The owl sleeps by day. Close the dragon’s eyes."
                    else -> null
                }
            },
            say = { s, m -> if (m.id == "eyes") (if (s.open("eyes")) "Eyes open. Dawn!" else "Eyes shut. Night falls.") else null },
            creature = zhulong,
            seal = "boulder",
        ),
        Page(
            "song", "6 · Heavenly Mountain · Dijiang",
            "Play for Dijiang. Lift the instruments in order. Drum, bell, flute, gong. Watch the dance!",
            listOf(Flap("drum", "Drum"), Flap("bell", "Bell"), Flap("flute", "Flute"), Flap("gong", "Gong"), Flap("mat", "Rug corner")),
            check = { s -> val n = SCORE.count { s.open(it) }; if (n < SCORE.size) "Play ${NOTE_NAMES[SCORE[n]]} next (${n}/4)." else null },
            allow = { s, m, to ->
                if (m.id !in SCORE) null else {
                    val played = SCORE.count { s.open(it) }
                    when {
                        to < 0.5 && s.open(m.id) -> "Already played. Try the next one."
                        to > 0.5 && SCORE.indexOf(m.id) != played -> "Check the score. Next comes ${NOTE_NAMES[SCORE[played]]}."
                        else -> null
                    }
                }
            },
            creature = dijiang,
            seal = "mat",
        ),
        Page(
            "end", "Finale · Mo’s atlas",
            "Everyone’s back. Look, they’ve leapt off the page!",
            emptyList(),
            check = { null },
        ),
    )

    /** A way through each page, move by move (the test hook plays these; the tests check them), seal included. */
    val solutions: Map<String, List<Pair<String, Double>>> = mapOf(
        "study" to listOf("curtain" to 1.0, "lamp" to 2.0, "inkstone" to 1.0),
        "sea" to listOf("rock" to 1.0, "tide" to 2.0, "bird" to 1.0),
        "fox" to listOf("tree" to 1.0, "rock" to 1.0, "bush" to 1.0, "moss" to 1.0, "grass" to 1.0, "cloud" to 2.0),
        "gate" to listOf("stone" to 1.0, "heads1" to 1.0, "heads2" to 3.0, "heads3" to 2.0),
        "sun" to listOf("hollow" to 1.0, "crow" to TODAY.toDouble(), "go" to 1.0),
        "dragon" to listOf("boulder" to 1.0, "eyes" to 1.0, "cave" to 1.0, "eyes" to 0.0, "nest" to 1.0),
        "song" to listOf("mat" to 1.0, "drum" to 1.0, "bell" to 1.0, "flute" to 1.0, "gong" to 1.0),
        "end" to emptyList(),
    )
}
