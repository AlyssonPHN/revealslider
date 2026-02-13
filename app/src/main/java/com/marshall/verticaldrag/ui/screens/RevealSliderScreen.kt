package com.marshall.verticaldrag.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.marshall.verticaldrag.ui.components.RevealSlider

@Composable
fun RevealSliderScreen(modifier: Modifier = Modifier) {
    RevealSlider(
        modifier = modifier,
        beforeContent = { FirstScreen() },
        afterContent = { TradicionaisScreenPreview() }
    )
}
