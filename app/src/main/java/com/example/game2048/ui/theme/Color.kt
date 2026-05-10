package com.example.game2048.ui.theme

import androidx.compose.ui.graphics.Color

// Board and game elements
val BoardBackground = Color(0xFF776E65)
val TileBackground = Color(0xFFBBADA0)
val TextColor = Color(0xFFFFFFFF)

// Creature colors for each tile value
val CreatureColor2 = Color(0xFFA8D5A2)      // Baby Slime - soft green
val CreatureColor4 = Color(0xFFF4A8A8)      // Mushroom - warm pink
val CreatureColor8 = Color(0xFFC5E063)      // Caterpillar - yellow-green
val CreatureColor16 = Color(0xFFF4A460)     // Baby Dragon - orange
val CreatureColor32 = Color(0xFF4A9B8E)     // Firefly - deep teal
val CreatureColor64 = Color(0xFFE87060)     // Crab - coral
val CreatureColor128 = Color(0xFF3B5BA5)    // Owl - deep blue
val CreatureColor256 = Color(0xFFD4820A)    // Phoenix - amber
val CreatureColor512 = Color(0xFF2E8B57)    // Sea Turtle - sea green
val CreatureColor1024 = Color(0xFF4B2E83)   // Thunder Wolf - dark purple
val CreatureColor2048 = Color(0xFF0D0D2B)   // Cosmic Dragon - deep space

fun getCreatureColor(value: Int): Color = when (value) {
    2 -> CreatureColor2
    4 -> CreatureColor4
    8 -> CreatureColor8
    16 -> CreatureColor16
    32 -> CreatureColor32
    64 -> CreatureColor64
    128 -> CreatureColor128
    256 -> CreatureColor256
    512 -> CreatureColor512
    1024 -> CreatureColor1024
    2048 -> CreatureColor2048
    else -> Color.Gray
}

// UI Colors
val MenuBackground = Color(0xFF2C2C2C)
val ButtonColor = Color(0xFF444444)
val AccentColor = Color(0xFFFFD700)
val SuccessColor = Color(0xFF4CAF50)
