package com.example.practice2.presentation.util

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.example.practice2.ui.theme.Background_Grey_Light
import com.example.practice2.ui.theme.Shadow_Black


@Composable
fun IconBox(
    painter: Painter,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    size: Dp = 40.dp,
    backgroundColor: Color = Background_Grey_Light,
    iconTint: Color = Color.White,
    shape: Shape = RoundedCornerShape(12.dp),
    enabled: Boolean = true,
    enableDropShadow: Boolean = false,
    onClick: (() -> Unit)? = null
) {
    val shadowModifier = Modifier
        .then(
            if (enableDropShadow) {
                Modifier.dropShadow(
                    shape = shape,
                    shadow = Shadow(
                        radius = 30.dp,
                        color = Shadow_Black.copy(alpha = .7f),
                        offset = DpOffset(-5.dp, 1.dp),
                        spread = 5.dp
                    )
                )
            } else Modifier
        )

    Box(
        modifier = modifier
            .size(size)
            .then(shadowModifier)
            .clip(shape)
            .background(backgroundColor)
            .clickable(
                enabled = enabled && onClick != null,
                onClick = { onClick?.invoke() }
            )
        ,
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painter,
            contentDescription = contentDescription,
            tint = iconTint,
            modifier = Modifier.size(20.dp)
        )
    }
}
