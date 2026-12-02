package ir.pinbom.app.ui.components.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.unit.dp
import ir.pinbom.app.ui.theme.AbsoluteWhite

/* ────────────────────────────────────────────────────────────────────────────
 *  PinBom · chat icon set
 *
 *  Everything the chat used to draw with a text emoji (the emoji-panel tabs, the
 *  reaction strip, the reaction chips, the empty state, the send-state marks) is
 *  a vector here, so it is crisp at any size, identical on every phone (system
 *  emoji fonts are not), costs no font fallback and can be tinted by the theme.
 *
 *  [ChatIcons]      line glyphs, same 24×24 / 1.9-unit family as [PinBomIcons];
 *                   tint them with Icon(tint = …).
 *  [ChatReactionArt] small colour illustrations for the reaction emoji; draw them
 *                   with [ChatReactionIcon] (Icon with tint = Unspecified).
 *
 *  Reactions still travel as plain Unicode on the wire (older clients and the
 *  backend are untouched); [ChatReactionArt.forEmoji] only decides how a known
 *  one is *drawn*. An emoji with no art falls back to text.
 * ──────────────────────────────────────────────────────────────────────────── */

private fun chatVector(name: String, autoMirror: Boolean, add: ImageVector.Builder.() -> Unit): ImageVector =
    ImageVector.Builder(
        name = name,
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
        autoMirror = autoMirror,
    ).apply(add).build()

/** Line glyph: each path is (SVG path data, stroke width) or just path data at 1.9. */
private fun chatLine(name: String, autoMirror: Boolean, vararg paths: Any): ImageVector =
    chatVector(name, autoMirror) {
        paths.forEach { p ->
            val (d, w) = if (p is Pair<*, *>) (p.first as String) to (p.second as Float) else (p as String) to 1.9f
            addPath(
                pathData = addPathNodes(d),
                fill = null,
                stroke = SolidColor(AbsoluteWhite),
                strokeLineWidth = w,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
            )
        }
    }

/** One layer of a coloured illustration: a fill, or a round-capped stroke. */
private class ArtLayer(val d: String, val fill: Long = 0L, val stroke: Long = 0L, val width: Float = 0f)

private fun chatArt(name: String, vararg layers: ArtLayer): ImageVector =
    chatVector(name, false) {
        layers.forEach { layer ->
            if (layer.fill != 0L) {
                addPath(
                    pathData = addPathNodes(layer.d),
                    pathFillType = PathFillType.EvenOdd,
                    fill = SolidColor(Color(layer.fill)),
                )
            } else {
                addPath(
                    pathData = addPathNodes(layer.d),
                    fill = null,
                    stroke = SolidColor(Color(layer.stroke)),
                    strokeLineWidth = layer.width,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round,
                )
            }
        }
    }

object ChatIcons {
    val Hand: ImageVector by lazy {
        chatLine(
            "PinBom.Chat.Hand", false,
            "M7.5 12.2V7.4a1.35 1.35 0 0 1 2.7 0V11",
            "M10.2 11V5.6a1.35 1.35 0 0 1 2.7 0V11",
            "M12.9 11V6.4a1.35 1.35 0 0 1 2.7 0V12",
            "M15.6 12V8.6a1.35 1.35 0 0 1 2.7 0v5.9c0 3.6-2.5 6-5.9 6h-.8c-2 0-3.3-.7-4.4-1.9L4.8 15.6a1.4 1.4 0 0 1 2-2l.7.8v-2.2",
        )
    }
    val Paw: ImageVector by lazy {
        chatLine(
            "PinBom.Chat.Paw", false,
            "M5 10.2a1.6 1.9 0 1 0 3.2 0a1.6 1.9 0 1 0-3.2 0Z",
            "M8.1 6.2a1.6 1.9 0 1 0 3.2 0a1.6 1.9 0 1 0-3.2 0Z",
            "M12.7 6.2a1.6 1.9 0 1 0 3.2 0a1.6 1.9 0 1 0-3.2 0Z",
            "M15.8 10.2a1.6 1.9 0 1 0 3.2 0a1.6 1.9 0 1 0-3.2 0Z",
            "M12 12.2c2.6 0 5 2.6 5 5 0 1.6-1.2 2.4-2.6 2.4-.9 0-1.6-.4-2.4-.4s-1.5.4-2.4.4C8.2 19.6 7 18.8 7 17.2c0-2.4 2.4-5 5-5Z",
        )
    }
    val Cup: ImageVector by lazy {
        chatLine(
            "PinBom.Chat.Cup", false,
            "M5 8.8h11v5.9A4.3 4.3 0 0 1 11.7 19H9.3A4.3 4.3 0 0 1 5 14.7Z",
            "M16 10.2h1.4a2.3 2.3 0 0 1 0 4.6h-1.8",
            "M8.5 4.4c-.6.9.6 1.5 0 2.5M12 4.4c-.6.9.6 1.5 0 2.5",
        )
    }
    val Ball: ImageVector by lazy {
        chatLine(
            "PinBom.Chat.Ball", false,
            "M12 3.8a8.2 8.2 0 1 0 0 16.4a8.2 8.2 0 1 0 0-16.4Z",
            "M12 3.8v16.4M3.8 12h16.4",
            "M6.2 6.2c2.4 2.4 2.4 9.2 0 11.6M17.8 6.2c-2.4 2.4-2.4 9.2 0 11.6",
        )
    }
    val Car: ImageVector by lazy {
        chatLine(
            "PinBom.Chat.Car", false,
            "M4.6 14.2l1.5-4.2A2 2 0 0 1 8 8.6h8a2 2 0 0 1 1.9 1.4l1.5 4.2",
            "M4.2 14.2h15.6a1.2 1.2 0 0 1 1.2 1.2v2.4H3v-2.4a1.2 1.2 0 0 1 1.2-1.2Z",
            "M6.2 17.8v1.6M17.8 17.8v1.6",
            ("M6.8 16.1h.01M17.2 16.1h.01" to 2.6f),
        )
    }
    val Bulb: ImageVector by lazy {
        chatLine(
            "PinBom.Chat.Bulb", false,
            "M9.4 17.2c0-1.6-1.6-2.4-2.4-4.2A5.3 5.3 0 1 1 17 13c-.8 1.8-2.4 2.6-2.4 4.2Z",
            "M9.6 20.2h4.8",
            "M10.6 17.4h2.8",
        )
    }
    val Flag: ImageVector by lazy {
        chatLine(
            "PinBom.Chat.Flag", false,
            "M6 20.4V4.4",
            "M6 5.2c2.6-1.4 5 1.2 7.4 0s3.2-.9 4.6-.2v7.6c-1.4-.7-2.2-.9-4.6.2s-4.8-1.4-7.4 0",
        )
    }
    val Clock: ImageVector by lazy {
        chatLine(
            "PinBom.Chat.Clock", false,
            "M12 3.8a8.2 8.2 0 1 0 0 16.4a8.2 8.2 0 1 0 0-16.4Z",
            "M12 7.6v4.6l3 1.9",
        )
    }
    val AlertCircle: ImageVector by lazy {
        chatLine(
            "PinBom.Chat.AlertCircle", false,
            "M12 3.8a8.2 8.2 0 1 0 0 16.4a8.2 8.2 0 1 0 0-16.4Z",
            "M12 8v4.6",
            ("M12 16.2h.01" to 2.6f),
        )
    }
    val Forward: ImageVector by lazy {
        chatLine(
            "PinBom.Chat.Forward", true,
            "M14.5 5.5L20 11l-5.5 5.5",
            "M20 11h-8.4a7.1 7.1 0 0 0-7.1 7.1v.4",
        )
    }
    val Attach: ImageVector by lazy {
        chatLine(
            "PinBom.Chat.Attach", false,
            "M19.2 11.4l-7.1 7.1a4.6 4.6 0 0 1-6.5-6.5l7.3-7.3a3.1 3.1 0 0 1 4.4 4.4l-7.3 7.3a1.5 1.5 0 0 1-2.2-2.2l6.6-6.6",
        )
    }
    val Sparkles: ImageVector by lazy {
        chatLine(
            "PinBom.Chat.Sparkles", false,
            "M10 5l1.6 4.4L16 11l-4.4 1.6L10 17l-1.6-4.4L4 11l4.4-1.6Z",
            "M17.6 4.2l.7 1.9 1.9.7-1.9.7-.7 1.9-.7-1.9-1.9-.7 1.9-.7Z",
            "M17 15l.6 1.5 1.5.6-1.5.6-.6 1.5-.6-1.5-1.5-.6 1.5-.6Z",
        )
    }
    val Gallery: ImageVector by lazy {
        chatLine(
            "PinBom.Chat.Gallery", false,
            "M8 7.2h9.5A2.5 2.5 0 0 1 20 9.7v7.3a2.5 2.5 0 0 1-2.5 2.5h-9A2.5 2.5 0 0 1 6 17V9.2",
            "M4 14.8V6.5A2.5 2.5 0 0 1 6.5 4H15",
            "M10.6 12.6a.9.9 0 1 0 1.8 0a.9.9 0 1 0-1.8 0Z",
            "M6.5 18.6l4.3-4.4 2.6 2.6 2-2 3.2 3.4",
        )
    }
    val Speed: ImageVector by lazy {
        chatLine(
            "PinBom.Chat.Speed", false,
            "M4.2 16.6a8 8 0 1 1 15.6 0",
            "M12 13.2l3.4-4",
            ("M12 13.2h.01" to 3.2f),
        )
    }
    val Trash: ImageVector by lazy {
        chatLine(
            "PinBom.Chat.Trash", false,
            "M4.5 7h15",
            "M9.5 7V5.2A1.2 1.2 0 0 1 10.7 4h2.6a1.2 1.2 0 0 1 1.2 1.2V7",
            "M6.5 7l.8 11.3A1.8 1.8 0 0 0 9.1 20h5.8a1.8 1.8 0 0 0 1.8-1.7L17.5 7",
            "M10 11v5M14 11v5",
        )
    }
    val ArrowBackSlide: ImageVector by lazy {
        chatLine(
            "PinBom.Chat.ArrowBackSlide", true,
            "M14.5 6.5L9 12l5.5 5.5",
        )
    }
    val Backspace: ImageVector by lazy {
        chatLine(
            "PinBom.Chat.Backspace", true,
            "M9.2 6.5h10.3A1.5 1.5 0 0 1 21 8v8a1.5 1.5 0 0 1-1.5 1.5H9.2L3.5 12Z",
            "M12.8 9.7l4.4 4.6M17.2 9.7l-4.4 4.6",
        )
    }
    val EmojiAdd: ImageVector by lazy {
        chatLine(
            "PinBom.Chat.EmojiAdd", false,
            "M20.2 12.6A8.2 8.2 0 1 1 11.4 3.8",
            "M8.4 13.6c.9 1.4 2.1 2.1 3.6 2.1s2.7-.7 3.6-2.1",
            ("M9.2 10.6h.01M14.8 10.6h.01" to 2.4f),
            "M18 3.2v5M15.5 5.7h5",
        )
    }
    val Chats: ImageVector by lazy {
        chatLine(
            "PinBom.Chat.Chats", true,
            "M5.5 5h9A2.5 2.5 0 0 1 17 7.5v4A2.5 2.5 0 0 1 14.5 14H10l-3.5 3v-3h-1A2.5 2.5 0 0 1 3 11.5v-4A2.5 2.5 0 0 1 5.5 5Z",
            "M17 9.4h1.5A2.5 2.5 0 0 1 21 11.9v4a2.5 2.5 0 0 1-2.5 2.5H17.5V21l-3.5-2.6h-3",
        )
    }
}

/** The colour illustrations behind the reaction emoji. */
object ChatReactionArt {
    val Heart: ImageVector by lazy {
        chatArt(
            "PinBom.Reaction.Heart",
            ArtLayer("M12 20.4C6.5 16.9 3.4 13.5 3.4 9.7A4.5 4.5 0 0 1 7.9 5.2c1.7 0 3.2.8 4.1 2.1.9-1.3 2.4-2.1 4.1-2.1a4.5 4.5 0 0 1 4.5 4.5c0 3.8-3.1 7.2-8.6 10.7Z", fill = 0xFFFF3D68L),
            ArtLayer("M12 20.4C6.5 16.9 3.4 13.5 3.4 9.7c0-.4 0-.7.1-1 2 4.2 5.4 7.2 8.5 9.3 3-2.1 6.4-5.1 8.5-9.3.1.3.1.6.1 1 0 3.8-3.1 7.2-8.6 10.7Z", fill = 0x73D91E4AL),
            ArtLayer("M6.4 8.2a2.1 2.1 0 0 1 2-1.6", stroke = 0xCCFFFFFFL, width = 1.4f),
        )
    }
    val Fire: ImageVector by lazy {
        chatArt(
            "PinBom.Reaction.Fire",
            ArtLayer("M12.2 2.6c.5 3 2.3 4.5 3.9 6.3 1.5 1.7 2.5 3.5 2.5 5.7a6.6 6.6 0 0 1-13.2 0c0-2 .8-3.6 1.9-4.8.3 1.3 1 2.1 2 2.5-.3-3.4.8-7.4 2.9-9.7Z", fill = 0xFFFF7A1AL),
            ArtLayer("M12 21.4a3.7 3.7 0 0 1-3.7-3.7c0-1.9 1.3-2.9 2.2-4.4.5-.8.7-1.6.6-2.6 2.2 1.5 4.6 3.8 4.6 7a3.7 3.7 0 0 1-3.7 3.7Z", fill = 0xFFFFC933L),
            ArtLayer("M12 21.4a2 2 0 0 1-2-2c0-1.1.9-1.7 1.5-2.5.2-.3.3-.6.3-1 1.3.9 2.2 2.1 2.2 3.5a2 2 0 0 1-2 2Z", fill = 0xFFFFF1B0L),
        )
    }
    val ThumbUp: ImageVector by lazy {
        chatArt(
            "PinBom.Reaction.ThumbUp",
            ArtLayer("M3.4 10.9a1 1 0 0 1 1-1h2.9v10.2H4.4a1 1 0 0 1-1-1Z", fill = 0xFF3F83F8L),
            ArtLayer("M9 9.9l2.9-6c1.4-.2 2.5 1 2.2 2.4l-.6 3.1h4.8a1.9 1.9 0 0 1 1.9 2.3l-1.2 6a2.4 2.4 0 0 1-2.3 1.9H9Z", fill = 0xFFFFC52EL),
            ArtLayer("M10.6 14.4h6M10.6 17.1h4.6", stroke = 0xE6E39A00L, width = 1.2f),
        )
    }
    val Laugh: ImageVector by lazy {
        chatArt(
            "PinBom.Reaction.Laugh",
            ArtLayer("M12 2.8a9.2 9.2 0 1 0 0 18.4a9.2 9.2 0 1 0 0-18.4Z", fill = 0xFFFFD43BL),
            ArtLayer("M3.2 14.6A9.2 9.2 0 0 0 20.8 14.6 9.2 9.2 0 0 1 3.2 14.6Z", fill = 0x8CF5A524L),
            ArtLayer("M6.9 9.9q1.5-1.7 3 0", stroke = 0xFF6B3A00L, width = 1.5f),
            ArtLayer("M14.1 9.9q1.5-1.7 3 0", stroke = 0xFF6B3A00L, width = 1.5f),
            ArtLayer("M6.9 12.9h10.2a5.1 5.1 0 0 1-10.2 0Z", fill = 0xFF7A2E00L),
            ArtLayer("M9.2 17.2a3.2 2.2 0 0 1 5.6 0 5.1 5.1 0 0 1-5.6 0Z", fill = 0xFFFF7B8EL),
            ArtLayer("M4.2 11.6c.4 1 .9 1.4 1.4 1.4s.9-.5 1-1.3c-.4-.8-1-1.4-1.2-1.8-.5.5-1 1.1-1.2 1.7Z", fill = 0xFF4FB4FFL),
            ArtLayer("M19.8 11.6c-.4 1-.9 1.4-1.4 1.4s-.9-.5-1-1.3c.4-.8 1-1.4 1.2-1.8.5.5 1 1.1 1.2 1.7Z", fill = 0xFF4FB4FFL),
        )
    }
    val HeartEyes: ImageVector by lazy {
        chatArt(
            "PinBom.Reaction.HeartEyes",
            ArtLayer("M12 2.8a9.2 9.2 0 1 0 0 18.4a9.2 9.2 0 1 0 0-18.4Z", fill = 0xFFFFD43BL),
            ArtLayer("M3.2 14.6A9.2 9.2 0 0 0 20.8 14.6 9.2 9.2 0 0 1 3.2 14.6Z", fill = 0x8CF5A524L),
            ArtLayer("M8.3 12.1c-1.9-1.3-2.9-2.2-2.9-3.4a1.5 1.5 0 0 1 2.9-.6 1.5 1.5 0 0 1 2.9.6c0 1.2-1 2.1-2.9 3.4Z", fill = 0xFFFF3D68L),
            ArtLayer("M15.7 12.1c-1.9-1.3-2.9-2.2-2.9-3.4a1.5 1.5 0 0 1 2.9-.6 1.5 1.5 0 0 1 2.9.6c0 1.2-1 2.1-2.9 3.4Z", fill = 0xFFFF3D68L),
            ArtLayer("M7.6 15.3c1.1 2.1 2.7 3 4.4 3s3.3-.9 4.4-3", stroke = 0xFF6B3A00L, width = 1.6f),
        )
    }
    val Wow: ImageVector by lazy {
        chatArt(
            "PinBom.Reaction.Wow",
            ArtLayer("M12 2.8a9.2 9.2 0 1 0 0 18.4a9.2 9.2 0 1 0 0-18.4Z", fill = 0xFFFFD43BL),
            ArtLayer("M3.2 14.6A9.2 9.2 0 0 0 20.8 14.6 9.2 9.2 0 0 1 3.2 14.6Z", fill = 0x8CF5A524L),
            ArtLayer("M7.4 8.2q1.4-1.3 2.8-.2M13.8 8q1.4-1.1 2.8.2", stroke = 0xFF6B3A00L, width = 1.3f),
            ArtLayer("M8.2 10.4a1.15 1.4 0 1 0 2.3 0a1.15 1.4 0 1 0-2.3 0Z", fill = 0xFF6B3A00L),
            ArtLayer("M13.5 10.4a1.15 1.4 0 1 0 2.3 0a1.15 1.4 0 1 0-2.3 0Z", fill = 0xFF6B3A00L),
            ArtLayer("M10.3 16.2a1.7 2.3 0 1 0 3.4 0a1.7 2.3 0 1 0-3.4 0Z", fill = 0xFF7A2E00L),
        )
    }
    val Cry: ImageVector by lazy {
        chatArt(
            "PinBom.Reaction.Cry",
            ArtLayer("M12 2.8a9.2 9.2 0 1 0 0 18.4a9.2 9.2 0 1 0 0-18.4Z", fill = 0xFFFFD43BL),
            ArtLayer("M3.2 14.6A9.2 9.2 0 0 0 20.8 14.6 9.2 9.2 0 0 1 3.2 14.6Z", fill = 0x8CF5A524L),
            ArtLayer("M7.2 9.6a1.2 1.4 0 1 0 2.4 0a1.2 1.4 0 1 0-2.4 0Z", fill = 0xFF6B3A00L),
            ArtLayer("M14.4 9.6a1.2 1.4 0 1 0 2.4 0a1.2 1.4 0 1 0-2.4 0Z", fill = 0xFF6B3A00L),
            ArtLayer("M8.4 16.6c.9-1.3 2.2-1.9 3.6-1.9s2.7.6 3.6 1.9", stroke = 0xFF6B3A00L, width = 1.6f),
            ArtLayer("M7.4 12.2c.9 1.5 1.4 2.5 1.4 3.4a1.4 1.4 0 0 1-2.8 0c0-.9.5-1.9 1.4-3.4Z", fill = 0xFF4FB4FFL),
            ArtLayer("M16.6 12.2c.9 1.5 1.4 2.5 1.4 3.4a1.4 1.4 0 0 1-2.8 0c0-.9.5-1.9 1.4-3.4Z", fill = 0xFF4FB4FFL),
        )
    }
    val Party: ImageVector by lazy {
        chatArt(
            "PinBom.Reaction.Party",
            ArtLayer("M3.6 20.6l3.6-10.4a1 1 0 0 1 1.6-.4l5.4 5.4a1 1 0 0 1-.4 1.6Z", fill = 0xFFFFB020L),
            ArtLayer("M5.3 15.6l3.6 3.6", stroke = 0xFFE8690BL, width = 1.3f),
            ArtLayer("M6.9 11.6l5.6 5.6", stroke = 0xFFE8690BL, width = 1.3f),
            ArtLayer("M13 5.2c1.8 1.2 1.2 2.8 2.6 3.6s2.6-.3 4 .8", stroke = 0xFF7C5CFFL, width = 1.5f),
            ArtLayer("M16.6 3.4l-.4 2M20.6 7.4l-2 .4M18.6 4.6l-1.2 1.2", stroke = 0xFFFF3D68L, width = 1.5f),
            ArtLayer("M11.4 3.4a.9.9 0 1 0 1.8 0a.9.9 0 1 0-1.8 0Z", fill = 0xFF4FB4FFL),
            ArtLayer("M19.2 11.6a.9.9 0 1 0 1.8 0a.9.9 0 1 0-1.8 0Z", fill = 0xFF2EC98BL),
            ArtLayer("M15.6 12.4a.8.8 0 1 0 1.6 0a.8.8 0 1 0-1.6 0Z", fill = 0xFFFF3D68L),
        )
    }

    /** The art for a reaction emoji, or null when this client has none for it. */
    fun forEmoji(emoji: String): ImageVector? = when (emoji.replace("\uFE0F", "")) {
        "❤" -> Heart
        "🔥" -> Fire
        "👍" -> ThumbUp
        "😂" -> Laugh
        "😍" -> HeartEyes
        "😮" -> Wow
        "😢" -> Cry
        "🎉" -> Party
        else -> null
    }
}
