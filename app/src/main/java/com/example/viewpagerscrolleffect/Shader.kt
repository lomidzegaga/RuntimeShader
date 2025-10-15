package com.example.viewpagerscrolleffect

import android.graphics.RuntimeShader
import android.os.Build
import androidx.annotation.RequiresApi

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
val shader = RuntimeShader(
    """
        uniform vec2 resolution;
        uniform float time;
        uniform vec2 position;
        uniform float radius;
        uniform float brightness;
        uniform float twinklePhase;

        vec4 main(vec2 fragCoord) {
            vec2 uv = fragCoord / resolution;
            vec2 center = position / resolution;
            float dist = distance(uv, center);
            float glow = radius / (dist + 0.01);
            float twinkle = 0.7 + 0.3 * sin(time * 3.0 + twinklePhase);
            glow = clamp(glow * brightness * twinkle, 0.0, 1.0);
            return vec4(1.0, 1.0, 1.0, glow);
        }
        """
)