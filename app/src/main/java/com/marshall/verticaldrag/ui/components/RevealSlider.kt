package com.marshall.verticaldrag.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import kotlin.math.abs

/**
 * Slider de revelação (antes/depois) com listra vertical arrastável.
 *
 * @param modifier Modificador do componente.
 * @param beforeContent Conteúdo de fundo (sempre visível).
 * @param afterContent Conteúdo do topo (revelado conforme arrasta).
 * @param initialFraction Fração inicial de revelação (0f..1f).
 * @param handleWidthDp Largura da listra/handle.
 * @param handleColor Cor da listra/handle.
 * @param showEdgeShadow Mostra sombra/gradiente na borda revelada.
 * @param snapEnabled Habilita snap ao soltar.
 * @param snapPoints Pontos de snap (frações 0f..1f).
 * @param onChanged Callback durante o arrasto (fração atual).
 * @param onReleased Callback ao soltar (fração final).
 */
@Composable
fun RevealSlider(
    modifier: Modifier = Modifier,
    beforeContent: @Composable () -> Unit,
    afterContent: @Composable () -> Unit,
    initialFraction: Float = 0.5f,
    handleWidthDp: Dp = 4.dp,
    handleColor: Color = Color.White,
    showEdgeShadow: Boolean = true,
    snapEnabled: Boolean = true,
    snapPoints: List<Float> = listOf(0f, 0.5f, 1f),
    onChanged: (Float) -> Unit = {},
    onReleased: (Float) -> Unit = {}
) {
    // Valor que controla a posição do handle e recorte
    var currentFraction by remember { mutableStateOf(initialFraction.coerceIn(0f, 1f)) }
    val animatedFraction = remember { Animatable(currentFraction) }
    var size by remember { mutableStateOf(IntSize.Zero) }
    val density = LocalDensity.current
    val handleWidthPx = with(density) { handleWidthDp.toPx() }
    var snapTarget by remember { mutableStateOf<Float?>(null) }
    var isDragging by remember { mutableStateOf(false) }
    var isSnapping by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

    // Anima animatedFraction apenas quando snapTarget muda (snap ao soltar)
    LaunchedEffect(snapTarget) {
        val target = snapTarget
        if (target != null && snapEnabled) {
            isSnapping = true
            animatedFraction.snapTo(currentFraction)
            animatedFraction.animateTo(
                target,
                animationSpec = tween(durationMillis = 250)
            )
            currentFraction = target
            isSnapping = false
            snapTarget = null
        }
    }

    // Sincroniza animatedFraction com currentFraction quando snap está desabilitado
    LaunchedEffect(currentFraction, snapEnabled, isDragging, isSnapping) {
        if (!snapEnabled && !isDragging && !isSnapping) {
            animatedFraction.snapTo(currentFraction)
        }
    }

    // Função para encontrar o ponto de snap mais próximo
    fun findClosestSnap(fraction: Float): Float =
        snapPoints.minByOrNull { abs(it - fraction) } ?: fraction

    Box(
        modifier = modifier
            .onGloballyPositioned { size = it.size }
            .pointerInput(Unit) {
                while (true) {
                    awaitPointerEventScope {
                        val down = awaitPointerEvent().changes.firstOrNull { it.pressed }
                        if (down != null) {
                            var dragFraction = currentFraction
                            isDragging = true
                            isSnapping = false
                            onChanged(dragFraction)
                            val pointerId = down.id
                            while (true) {
                                val event = awaitPointerEvent()
                                val drag = event.changes.firstOrNull { it.id == pointerId }
                                if (drag == null || !drag.pressed) break
                                val position = drag.position.x
                                val newFraction = (position / size.width).coerceIn(0f, 1f)
                                if (newFraction != dragFraction) {
                                    dragFraction = newFraction
                                    currentFraction = dragFraction
                                    onChanged(dragFraction)
                                }
                            }
                            // Snap ao soltar
                            if (snapEnabled) {
                                val target = findClosestSnap(currentFraction)
                                onReleased(target)
                                snapTarget = target
                            } else {
                                onReleased(currentFraction)
                                isDragging = false
                                isSnapping = false
                                // Não chama snapTo aqui, pois LaunchedEffect já sincroniza
                            }
                        }
                    }
                }
            }
    ) {
        // Fundo: sempre visível
        beforeContent()

        // Topo: recortado pela fração atual (revelação à esquerda de x)
        val revealFraction = when {
            isDragging -> currentFraction
            isSnapping -> animatedFraction.value
            else -> currentFraction
        }
        val x = revealFraction * size.width
        Box(
            modifier = Modifier
                .matchParentSize()
                .drawWithContent {
                    drawContext.canvas.save()
                    drawContext.canvas.clipRect(0f, 0f, x, size.height.toFloat())
                    this@drawWithContent.drawContent()
                    drawContext.canvas.restore()
                }
        ) {
            afterContent()
        }

        // Listra/handle vertical com gradiente opcional
        if (size.width > 0) {
            val handleOffsetPx = x - handleWidthPx / 2f
            val handleWidth3Px = handleWidthPx * 3
            val handleWidth3Dp = with(density) { handleWidth3Px.toDp() }
            val xDp = with(density) { x.toDp() }
            val handleOffsetDp = with(density) { handleOffsetPx.toDp() }
            // Sombra na borda da área revelada (no lado direito do recorte)
            if (showEdgeShadow) {
                Box(
                    Modifier
                        .fillMaxHeight()
                        .width(handleWidth3Dp)
                        .align(Alignment.CenterStart)
                        .offset(x = xDp)
                        .drawBehind {
                            val gradient = Brush.horizontalGradient(
                                colors = listOf(
                                    Color.Black.copy(alpha = 0.22f),
                                    Color.Transparent
                                ),
                                startX = 0f,
                                endX = handleWidthPx * 3
                            )
                            drawRect(
                                brush = gradient,
                                topLeft = Offset(0f, 0f),
                                size = Size(handleWidthPx * 3, size.height.toFloat())
                            )
                        }
                )
            }

            // A própria listra (handle) central
            Box(
                modifier = Modifier
                    .width(handleWidthDp)
                    .fillMaxHeight()
                    .background(handleColor)
                    .align(Alignment.CenterStart)
                    .offset(x = handleOffsetDp)
            )
        }
    }
}

/* -------------------------
   Exemplo de uso / Preview
   ------------------------- */

@Preview(showBackground = true, widthDp = 360, heightDp = 200)
@Composable
fun RevealSliderPreview() {
    MaterialTheme {
        Box(Modifier.fillMaxSize().background(Color(0xFF101010))) {
            RevealSlider(
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(width = 320.dp, height = 160.dp)
                    .background(Color.DarkGray),
                beforeContent = {
                    // Conteúdo "Antes"
                    Box(
                        Modifier
                            .fillMaxSize()
                            .background(Color(0xFFB00020))
                    ) {
                        Text(
                            text = "Antes",
                            color = Color.White,
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                },
                afterContent = {
                    // Conteúdo "Depois"
                    Box(
                        Modifier
                            .fillMaxSize()
                            .background(Color(0xFF2962FF))
                    ) {
                        Text(
                            text = "Depois",
                            color = Color.White,
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                },
                initialFraction = 0.6f,
                handleWidthDp = 3.dp,
                handleColor = Color.White,
                showEdgeShadow = true,
                snapEnabled = true,
                snapPoints = listOf(0f, 0.5f, 1f),
                onChanged = { /* fração durante o arrasto */ },
                onReleased = { /* fração final ao soltar */ }
            )
        }
    }
}
