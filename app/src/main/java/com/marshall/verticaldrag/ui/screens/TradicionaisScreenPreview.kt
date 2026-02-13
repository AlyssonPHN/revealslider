package com.marshall.verticaldrag.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true, widthDp = 400, heightDp = 800)
@Composable
fun TradicionaisScreenPreview() {
    MaterialTheme {
        Box(
            Modifier
                .fillMaxSize()
                .background(Color(0xFF00CFFF))
        ) {
            // Título e instrução
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(top = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Tudo será revelado\nnum passe de dedo.",
                    color = Color.White,
                    style = MaterialTheme.typography.headlineSmall,
                    lineHeight = 32.sp,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Text(
                    text = "(deslize a seta para os lados)",
                    color = Color.White.copy(alpha = 0.7f),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
                )
                Text(
                    text = "TRADICIONAIS",
                    color = Color(0xFFFF6F00),
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(top = 16.dp)
                )
            }

            // Conteúdo principal
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(top = 160.dp, start = 16.dp, end = 16.dp, bottom = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Imagem cereal 1
                    Box(
                        Modifier
                            .weight(1f)
                            .padding(end = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        // Substitua por Image(painterResource(...)) se tiver imagem
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            tonalElevation = 2.dp,
                            shadowElevation = 2.dp
                        ) {
                            Box(
                                Modifier
                                    .size(120.dp)
                                    .background(Color(0xFFFFA726), shape = MaterialTheme.shapes.medium)
                            )
                        }
                    }
                    // Imagem cereal 2
                    Box(
                        Modifier
                            .weight(1f)
                            .padding(start = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            tonalElevation = 2.dp,
                            shadowElevation = 2.dp
                        ) {
                            Box(
                                Modifier
                                    .size(120.dp)
                                    .background(Color(0xFFFFE082), shape = MaterialTheme.shapes.medium)
                            )
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
                // Informações nutricionais
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        Modifier.weight(1f),
                        horizontalAlignment = Alignment.Start
                    ) {
                        Text(
                            text = "ALTO TEOR DE AÇÚCAR\n12g de açúcar refinado por porção de 30g.",
                            color = Color(0xFFFF6F00),
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Text(
                            text = "GLÚTEN E TRANSGÊNICOS\nA base de cereais como trigo, arroz, milho e aveia",
                            color = Color(0xFFFF6F00),
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Text(
                            text = "COM ÓLEOS REFINADOS\nExtraídos por processos industriais.",
                            color = Color(0xFFFF6F00),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(
                        Modifier.weight(1f),
                        horizontalAlignment = Alignment.End
                    ) {
                        Text(
                            text = "BAIXO EM PROTEÍNA\n1,5g de proteínas por porção de 30g.",
                            color = Color(0xFFFF6F00),
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Text(
                            text = "ALTO EM CARBOIDRATOS\n24g de carboidratos por porção de 30g.",
                            color = Color(0xFFFF6F00),
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        Text(
                            text = "ADITIVOS QUÍMICOS\nCom corantes, adoçantes e aromas artificiais.",
                            color = Color(0xFFFF6F00),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}
