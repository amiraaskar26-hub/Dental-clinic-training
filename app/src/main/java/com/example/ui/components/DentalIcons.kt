package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun MolarToothIcon(
    modifier: Modifier = Modifier.size(24.dp),
    primaryColor: Color = Color(0xFF0D9488),
    accentColor: Color = Color(0xFF22D3EE)
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        
        // Let's draw a professional, modern 3D-styled tooth crown and roots
        val toothPath = Path().apply {
            // Start at top-left crown cusp
            moveTo(w * 0.25f, h * 0.20f)
            
            // Left crown curve
            cubicTo(
                w * 0.08f, h * 0.18f,
                w * 0.10f, h * 0.45f,
                w * 0.18f, h * 0.55f
            )
            
            // Left root pointing down
            lineTo(w * 0.32f, h * 0.88f)
            
            // Inner gap between roots
            cubicTo(
                w * 0.42f, h * 0.70f,
                w * 0.48f, h * 0.55f,
                w * 0.50f, h * 0.55f
            )
            cubicTo(
                w * 0.52f, h * 0.55f,
                w * 0.58f, h * 0.70f,
                w * 0.68f, h * 0.88f
            )
            
            // Right root pointing down
            lineTo(w * 0.82f, h * 0.55f)
            
            // Right crown curve
            cubicTo(
                w * 0.90f, h * 0.45f,
                w * 0.92f, h * 0.18f,
                w * 0.75f, h * 0.20f
            )
            
            // Central groove / anatomical fissure indent
            cubicTo(
                w * 0.62f, h * 0.28f,
                w * 0.38f, h * 0.28f,
                w * 0.25f, h * 0.20f
            )
            close()
        }

        // Draw with primary medical gradient
        drawPath(
            path = toothPath,
            brush = Brush.linearGradient(
                colors = listOf(primaryColor, accentColor),
                start = Offset(0f, 0f),
                end = Offset(w, h)
            )
        )

        // Draw anatomical dental crown light highlight line
        val crownLine = Path().apply {
            moveTo(w * 0.28f, h * 0.28f)
            cubicTo(w * 0.35f, h * 0.32f, w * 0.65f, h * 0.32f, w * 0.72f, h * 0.28f)
        }
        drawPath(
            path = crownLine,
            color = Color.White.copy(alpha = 0.5f),
            style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
        )
    }
}

@Composable
fun SmileIcon(
    modifier: Modifier = Modifier.size(24.dp),
    primaryColor: Color = Color(0xFF0D9488),
    smileColor: Color = Color(0xFF22D3EE)
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        
        // Draw happy smile lips/mouth outline
        val outlinePath = Path().apply {
            moveTo(w * 0.10f, h * 0.45f)
            // Top outline representing upper mouth boundary
            cubicTo(w * 0.30f, h * 0.40f, w * 0.70f, h * 0.40f, w * 0.90f, h * 0.45f)
            // Beautiful deep crescent for friendly smile
            cubicTo(w * 0.75f, h * 0.85f, w * 0.25f, h * 0.85f, w * 0.10f, h * 0.45f)
            close()
        }
        
        drawPath(
            path = outlinePath,
            brush = Brush.radialGradient(
                colors = listOf(smileColor, primaryColor),
                center = Offset(w / 2, h / 2),
                radius = w
            )
        )

        // Draw glistening bright teeth row line inside the smile
        val teethPath = Path().apply {
            moveTo(w * 0.18f, h * 0.48f)
            cubicTo(w * 0.35f, h * 0.65f, w * 0.65f, h * 0.65f, w * 0.82f, h * 0.48f)
        }
        drawPath(
            path = teethPath,
            color = Color.White,
            style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
        )

        // Draw small sparkle star next to the smile to represent pearly-white dental shine!
        drawCircle(
            color = Color.White,
            radius = w * 0.04f,
            center = Offset(w * 0.80f, h * 0.30f)
        )
    }
}

@Composable
fun CrossedInstrumentsIcon(
    modifier: Modifier = Modifier.size(24.dp),
    instrumentColor: Color = Color(0xFF0D9488)
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        
        // 1. INSTRUMENT ONE: Dental Mirror (Diagonal Left-Bottom to Right-Top)
        // Handle
        drawLine(
            color = instrumentColor,
            start = Offset(w * 0.15f, h * 0.85f),
            end = Offset(w * 0.65f, h * 0.35f),
            strokeWidth = 3.dp.toPx(),
            cap = StrokeCap.Round
        )
        // Oval mirror head
        drawCircle(
            color = instrumentColor,
            radius = w * 0.13f,
            center = Offset(w * 0.72f, h * 0.28f)
        )
        drawCircle(
            color = Color(0xFFE2E8F0), // clean glass color
            radius = w * 0.09f,
            center = Offset(w * 0.72f, h * 0.28f)
        )

        // 2. INSTRUMENT TWO: Dental Explorer Probe (Diagonal Right-Bottom to Left-Top)
        // Handle
        drawLine(
            color = instrumentColor.copy(alpha = 0.85f),
            start = Offset(w * 0.85f, h * 0.85f),
            end = Offset(w * 0.35f, h * 0.35f),
            strokeWidth = 3.dp.toPx(),
            cap = StrokeCap.Round
        )
        // Curved metal explorer hook
        val hookPath = Path().apply {
            moveTo(w * 0.35f, h * 0.35f)
            cubicTo(w * 0.25f, h * 0.25f, w * 0.20f, h * 0.30f, w * 0.18f, h * 0.40f)
        }
        drawPath(
            path = hookPath,
            color = instrumentColor.copy(alpha = 0.85f),
            style = Stroke(width = 2.5.dp.toPx(), cap = StrokeCap.Round)
        )
    }
}

@Composable
fun ToothBellIcon(
    modifier: Modifier = Modifier.size(24.dp),
    bellColor: Color = Color(0xFF0D9488),
    toothColor: Color = Color(0xFF22D3EE)
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        
        // Main Bell body
        val bellPath = Path().apply {
            moveTo(w * 0.50f, h * 0.15f)
            // Bell crown
            cubicTo(w * 0.30f, h * 0.15f, w * 0.22f, h * 0.42f, w * 0.22f, h * 0.65f)
            // Bell rim
            lineTo(w * 0.14f, h * 0.75f)
            lineTo(w * 0.86f, h * 0.75f)
            lineTo(w * 0.78f, h * 0.65f)
            // Right curve
            cubicTo(w * 0.78f, h * 0.42f, w * 0.70f, h * 0.15f, w * 0.50f, h * 0.15f)
            close()
        }
        drawPath(path = bellPath, color = bellColor)

        // Cute mini Tooth as the clapper (garnish) dangling below the bell
        val miniToothPath = Path().apply {
            moveTo(w * 0.44f, h * 0.78f)
            cubicTo(w * 0.42f, h * 0.77f, w * 0.41f, h * 0.84f, w * 0.42f, h * 0.88f)
            lineTo(w * 0.45f, h * 0.95f)
            // Inner canal gap
            cubicTo(w * 0.48f, h * 0.92f, w * 0.52f, h * 0.92f, w * 0.55f, h * 0.95f)
            lineTo(w * 0.58f, h * 0.88f)
            cubicTo(w * 0.59f, h * 0.84f, w * 0.58f, h * 0.77f, w * 0.56f, h * 0.78f)
            close()
        }
        drawPath(path = miniToothPath, color = toothColor)
    }
}

@Composable
fun InstrumentTrayIcon(
    modifier: Modifier = Modifier.size(24.dp),
    trayColor: Color = Color(0xFF09DA88)
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        
        // Let's draw a professional sterile dental tool tray carrying clinical instruments
        // The Tray boundary
        val trayPath = Path().apply {
            moveTo(w * 0.15f, h * 0.20f)
            lineTo(w * 0.85f, h * 0.20f)
            lineTo(w * 0.80f, h * 0.85f)
            lineTo(w * 0.20f, h * 0.85f)
            close()
        }
        drawPath(
            path = trayPath,
            color = Color(0xFFE2E8F0),
            style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
        )
        
        // Sterile container texture
        drawRect(
            color = trayColor.copy(alpha = 0.15f),
            topLeft = Offset(w * 0.22f, h * 0.25f),
            size = androidx.compose.ui.geometry.Size(w * 0.56f, h * 0.55f)
        )
        
        // Inside instruments representation
        drawLine(
            color = trayColor,
            start = Offset(w * 0.35f, h * 0.30f),
            end = Offset(w * 0.35f, h * 0.75f),
            strokeWidth = 2.dp.toPx()
        )
        drawLine(
            color = trayColor,
            start = Offset(w * 0.50f, h * 0.35f),
            end = Offset(w * 0.50f, h * 0.70f),
            strokeWidth = 2.dp.toPx()
        )
        drawLine(
            color = trayColor,
            start = Offset(w * 0.65f, h * 0.30f),
            end = Offset(w * 0.65f, h * 0.75f),
            strokeWidth = 2.dp.toPx()
        )
    }
}

@Composable
fun FriendlyToothIllustration(modifier: Modifier = Modifier.size(80.dp)) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        
        // Let's draw the tooth body in shiny enamel white/teal gradient
        val toothPath = Path().apply {
            moveTo(w * 0.25f, h * 0.15f)
            cubicTo(w * 0.05f, h * 0.12f, w * 0.08f, h * 0.45f, w * 0.18f, h * 0.58f)
            lineTo(w * 0.32f, h * 0.88f)
            cubicTo(w * 0.42f, h * 0.72f, w * 0.48f, h * 0.58f, w * 0.50f, h * 0.58f)
            cubicTo(w * 0.52f, h * 0.58f, w * 0.58f, h * 0.72f, w * 0.68f, h * 0.88f)
            lineTo(w * 0.82f, h * 0.58f)
            cubicTo(w * 0.92f, h * 0.45f, w * 0.95f, h * 0.12f, w * 0.75f, h * 0.15f)
            cubicTo(w * 0.62f, h * 0.24f, w * 0.38f, h * 0.24f, w * 0.25f, h * 0.15f)
            close()
        }
        
        // Opalescent white-to-light-cyan base
        val brush = Brush.linearGradient(
            colors = listOf(Color(0xFFE2F8F8), Color(0xFFCCFBF1)),
            start = Offset(0f, 0f),
            end = Offset(w, h)
        )
        drawPath(path = toothPath, brush = brush)
        
        // Draw standard deep teal border for crispness
        drawPath(
            path = toothPath,
            color = Color(0xFF0D9488),
            style = Stroke(width = 2.5.dp.toPx(), cap = StrokeCap.Round)
        )
        
        // Draw two cute shiny button eyes!
        drawCircle(
            color = Color(0xFF1E293B),
            radius = w * 0.045f,
            center = Offset(w * 0.38f, h * 0.34f)
        )
        drawCircle(
            color = Color(0xFF1E293B),
            radius = w * 0.045f,
            center = Offset(w * 0.62f, h * 0.34f)
        )
        // Light reflection highlights inside eyes
        drawCircle(
            color = Color.White,
            radius = w * 0.015f,
            center = Offset(w * 0.35f, h * 0.32f)
        )
        drawCircle(
            color = Color.White,
            radius = w * 0.015f,
            center = Offset(w * 0.59f, h * 0.32f)
        )
        
        // Draw a joyful clinical mask or big happy smile!
        val maskPath = Path().apply {
            moveTo(w * 0.28f, h * 0.43f)
            lineTo(w * 0.72f, h * 0.43f)
            lineTo(w * 0.64f, h * 0.59f)
            lineTo(w * 0.36f, h * 0.59f)
            close()
        }
        drawPath(path = maskPath, color = Color(0xFF22D3EE))
        drawPath(path = maskPath, color = Color(0xFF0D9488), style = Stroke(width = 1.dp.toPx()))
        
        // Little custom cross on mask
        drawLine(
            color = Color.White,
            start = Offset(w * 0.50f, h * 0.47f),
            end = Offset(w * 0.50f, h * 0.55f),
            strokeWidth = 2.5f
        )
        drawLine(
            color = Color.White,
            start = Offset(w * 0.46f, h * 0.51f),
            end = Offset(w * 0.54f, h * 0.51f),
            strokeWidth = 2.5f
        )
    }
}

@Composable
fun DentalXrayPlaceholder(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        
        // Draw deep clinical blue/black background card
        drawRect(
            color = Color(0xFF020617),
            topLeft = Offset.Zero,
            size = size
        )
        
        // Draw light grey digital sensor margin lines
        drawRect(
            color = Color(0xFF334155),
            topLeft = Offset(10f, 10f),
            size = androidx.compose.ui.geometry.Size(w - 20f, h - 20f),
            style = Stroke(width = 2f)
        )
        
        // Radiograph digital alignment scale lines (dental target)
        drawCircle(
            color = Color(0xFF1E293B),
            center = Offset(w / 2f, h / 2f),
            radius = w * 0.15f,
            style = Stroke(width = 1f)
        )
        
        // Draw 3-4 side-by-side dental crowns/roots as skeletal silhouettes (using faint white/grey gradient)
        val outlineColor = Color(0xFFE2E8F0).copy(alpha = 0.5f)
        val fillBrush = Brush.verticalGradient(
            colors = listOf(Color(0xFF94A3B8).copy(alpha = 0.4f), Color(0xFF475569).copy(alpha = 0.1f))
        )
        
        // Draw individual ghost tooth 1 (Left)
        drawContext.canvas.save()
        drawContext.canvas.translate(w * 0.15f, h * 0.18f)
        val tW = w * 0.22f
        val tH = h * 0.60f
        val ghostTooth = Path().apply {
            moveTo(tW * 0.25f, tH * 0.15f)
            cubicTo(tW * 0.05f, tH * 0.12f, tW * 0.08f, tH * 0.45f, tW * 0.18f, tH * 0.58f)
            lineTo(tW * 0.32f, tH * 0.88f)
            cubicTo(tW * 0.42f, tH * 0.72f, tW * 0.48f, tH * 0.58f, tW * 0.50f, tH * 0.58f)
            cubicTo(tW * 0.52f, tH * 0.58f, tW * 0.58f, tH * 0.72f, tW * 0.68f, tH * 0.88f)
            lineTo(tW * 0.82f, tH * 0.58f)
            cubicTo(tW * 0.92f, tH * 0.45f, tW * 0.95f, tH * 0.12f, tW * 0.75f, tH * 0.15f)
            cubicTo(tW * 0.62f, tH * 0.24f, tW * 0.38f, tH * 0.24f, tW * 0.25f, tH * 0.15f)
            close()
        }
        drawPath(path = ghostTooth, brush = fillBrush)
        drawPath(path = ghostTooth, color = outlineColor, style = Stroke(width = 1.5.dp.toPx()))
        drawContext.canvas.restore()
        
        // Draw individual ghost tooth 2 (Center)
        drawContext.canvas.save()
        drawContext.canvas.translate(w * 0.39f, h * 0.20f)
        drawPath(path = ghostTooth, brush = fillBrush)
        drawPath(path = ghostTooth, color = outlineColor, style = Stroke(width = 1.5.dp.toPx()))
        drawContext.canvas.restore()
        
        // Draw individual ghost tooth 3 (Right)
        drawContext.canvas.save()
        drawContext.canvas.translate(size.width * 0.63f, h * 0.18f)
        drawPath(path = ghostTooth, brush = fillBrush)
        drawPath(path = ghostTooth, color = outlineColor, style = Stroke(width = 1.5.dp.toPx()))
        drawContext.canvas.restore()
        
        // Draw small red radiolucent cavity pointer circle demonstrating diagnostic utility!
        drawCircle(
            color = Color(0xFFEF4444).copy(alpha = 0.8f),
            center = Offset(w * 0.48f, h * 0.38f),
            radius = w * 0.025f
        )
        drawLine(
            color = Color(0xFFEF4444).copy(alpha = 0.8f),
            start = Offset(w * 0.55f, h * 0.30f),
            end = Offset(w * 0.50f, h * 0.36f),
            strokeWidth = 2f
        )
    }
}

