package com.trackmyhours.presentation.theme

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.FloatingActionButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun DraggableFab(
    modifier: Modifier = Modifier,
    fabSize: Int = 56, // tamanho padrão do FAB
    edgePaddingDp: Int = 16,
    content: @Composable () -> Unit
) {
    val scope = rememberCoroutineScope()
    val density = LocalDensity.current
    val fabSizePx = with(density) { fabSize.dp.toPx() }
    val edgePaddingPx = with(density) { edgePaddingDp.dp.toPx() }

    // offsets em PX (mais fácil pra arrastar)
    var offsetX by rememberSaveable { mutableFloatStateOf(0f) }
    var offsetY by rememberSaveable { mutableFloatStateOf(0f) }

    // Para animar “snap”
    val animX = remember { Animatable(0f) }
    val animY = remember { Animatable(0f) }

    BoxWithConstraints(modifier = modifier) {
        val maxX = constraints.maxWidth.toFloat() - fabSizePx - edgePaddingPx
        val maxY = constraints.maxHeight.toFloat() - fabSizePx - edgePaddingPx

        // Inicializa no canto inferior direito (uma vez)
        LaunchedEffect(maxX, maxY) {
            if (offsetX == 0f && offsetY == 0f) {
                offsetX = maxX.coerceAtLeast(0f)
                offsetY = maxY.coerceAtLeast(0f)
                animX.snapTo(offsetX)
                animY.snapTo(offsetY)
            }
        }

        // Mantém animatables alinhados com estado
        LaunchedEffect(offsetX) { animX.snapTo(offsetX) }
        LaunchedEffect(offsetY) { animY.snapTo(offsetY) }

        Box(
            modifier = Modifier
                .offset { IntOffset(animX.value.roundToInt(), animY.value.roundToInt()) }
                .size(fabSize.dp)
                .pointerInput(maxX, maxY) {
                    detectDragGestures(
                        onDrag = { change, dragAmount ->
                            change.consume()

                            val newX = (animX.value + dragAmount.x)
                                .coerceIn(edgePaddingPx, maxX.coerceAtLeast(edgePaddingPx))
                            val newY = (animY.value + dragAmount.y)
                                .coerceIn(edgePaddingPx, maxY.coerceAtLeast(edgePaddingPx))

                            offsetX = newX
                            offsetY = newY
                        },
                        onDragEnd = {
                            // SNAP: cola na borda esquerda ou direita, a mais próxima
                            val mid = (edgePaddingPx + maxX) / 2f
                            val targetX = if (animX.value < mid) edgePaddingPx else maxX

                            // (Opcional) também poderia snapar em cima/baixo
                            // val targetY = animY.value.coerceIn(edgePaddingPx, maxY)

                            // anima o snap
                            // (não precisa ser coroutineScope externo; pointerInput já é suspend)
                            offsetX = targetX
                            // offsetY = targetY

                            // anima suavemente até a borda
                            // ignore: usando launch no próprio scope do pointerInput
                            scope.launch {
                                animX.animateTo(targetX, animationSpec = tween(180))
                                // launch { animY.animateTo(targetY, tween(180)) }
                            }
                        }
                    )
                }
        ) {
            content()
        }
    }
}
