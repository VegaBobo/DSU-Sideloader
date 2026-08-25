package vegabobo.dsusideloader.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

// MD3 Expressive-style shapes: larger, friendlier corner radii than classic MD3.
val ExpressiveShapes = Shapes(
    extraSmall = RoundedCornerShape(12.dp),
    small = RoundedCornerShape(16.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(36.dp),
)

// Card corner radius, kept equal to ExpressiveShapes.large's 28dp so
// CardBox/SimpleCard genuinely follow the same expressive shape scale
// instead of the previous one-off 24dp value (see CardBox.kt).
val CardCornerRadius = 28.dp
