package com.marshall.verticaldrag.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FirstScreen() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF2DC6F7)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Tudo será revelado\nnum passe de dedo.",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = "(deslize a seta para os lados)",
                color = Color.White,
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 4.dp, bottom = 16.dp),
                textAlign = TextAlign.Center
            )
            Text(
                text = "ABRA CADABRA",
                color = Color(0xFFB94BBA),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            // Bowl image (replace with your image resource)
//            Image(
//                painter = painterResource(id = R.drawable.bowl_yellow),
//                contentDescription = "Cereal Bowl",
//                modifier = Modifier
//                    .size(160.dp)
//                    .padding(bottom = 16.dp)
//            )
            // Features
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "ZERO AÇÚCAR\n0g de açúcar, xarope e sucralose.",
                    color = Color(0xFFB94BBA),
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(
                    text = "SEM GLÚTEN E GMO FREE\nA base de tubérculos e leguminosas como mandioca e ervilha",
                    color = Color(0xFFB94BBA),
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(
                    text = "COM ÓLEOS EXTRA VIRGEM\nExtraídos por prensagem a frio.",
                    color = Color(0xFFB94BBA),
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
        }
    }
}
