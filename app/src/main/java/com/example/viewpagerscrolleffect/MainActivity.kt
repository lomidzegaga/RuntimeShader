package com.example.viewpagerscrolleffect

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ShaderBrush
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

class MainActivity : ComponentActivity() {

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            StarFieldAnimation()
        }
    }
}

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@Composable
fun StarFieldAnimation() {
    val starCount = 100
    val stars = remember { List(starCount) { Star() } }
    var time by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(Unit) {
        val startTime = withFrameNanos { it }.toFloat()
        while (true) {
            withFrameNanos { nanos ->
                time = (nanos - startTime) / 1_000_000_000f
            }
        }
    }

    Canvas(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        val canvasWidth = size.width
        val canvasHeight = size.height

        shader.setFloatUniform("resolution", canvasWidth, canvasHeight)
        shader.setFloatUniform("time", time)

        stars.forEach { star ->
            val angle = star.direction
            val x =
                (star.x * canvasWidth + cos(angle) * star.speed * time * canvasWidth) % canvasWidth
            val y =
                (star.y * canvasHeight + sin(angle) * star.speed * time * canvasHeight) % canvasHeight

            shader.setFloatUniform("position", x, y)
            shader.setFloatUniform("radius", star.radius)
            shader.setFloatUniform("brightness", star.brightness)
            shader.setFloatUniform("twinklePhase", star.twinklePhase)

            drawCircle(
                brush = ShaderBrush(shader),
                radius = star.radius * 2,
                center = Offset(x, y)
            )
        }
    }
}

data class Star(
    val x: Float = Random.nextFloat(),
    val y: Float = Random.nextFloat(),
    val radius: Float = Random.nextFloat() * 2f + 1f,
    val speed: Float = Random.nextFloat() * 0.03f + 0.005f,
    val direction: Float = Random.nextFloat() * 2f * Math.PI.toFloat(),
    val brightness: Float = Random.nextFloat() * 0.2f + 1.2f,
    val twinklePhase: Float = Random.nextFloat() * 2f * Math.PI.toFloat()
)