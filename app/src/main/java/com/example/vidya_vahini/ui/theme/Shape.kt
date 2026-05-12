package com.example.vidya_vahini.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

// Enhanced shape system for VidyaVahini
val Shapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

// Custom shape definitions for specific components
object AppShapes {
    // Card shapes
    val cardSmall = RoundedCornerShape(12.dp)
    val cardMedium = RoundedCornerShape(20.dp)
    val cardLarge = RoundedCornerShape(28.dp)
    
    // Button shapes
    val buttonSmall = RoundedCornerShape(8.dp)
    val buttonMedium = RoundedCornerShape(12.dp)
    val buttonLarge = RoundedCornerShape(16.dp)
    val buttonPill = RoundedCornerShape(50.dp)
    
    // Chip shapes
    val chip = RoundedCornerShape(50.dp)
    
    // Dialog shapes
    val dialog = RoundedCornerShape(24.dp)
    
    // Avatar shapes
    val avatarSmall = RoundedCornerShape(8.dp)
    val avatarMedium = RoundedCornerShape(12.dp)
    val avatarLarge = RoundedCornerShape(16.dp)
    val avatarCircle = RoundedCornerShape(50.dp)
    
    // Input field shapes
    val inputField = RoundedCornerShape(12.dp)
    
    // Badge shapes
    val badge = RoundedCornerShape(50.dp)
    
    // Progress indicator shapes
    val progressIndicator = RoundedCornerShape(50.dp)
}
