package com.zeta.aim

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlin.random.Random

private val Bg = Color(0xFF080D16)
private val Panel = Color(0xFF111B2A)
private val Cyan = Color(0xFF27D7F2)
private val Muted = Color(0xFF8FA3B8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ZetaAimApp() }
    }
}

@Composable
fun ZetaAimApp() {
    var running by remember { mutableStateOf(false) }
    var seconds by remember { mutableIntStateOf(30) }
    var hits by remember { mutableIntStateOf(0) }
    var attempts by remember { mutableIntStateOf(0) }
    var targetX by remember { mutableFloatStateOf(0.5f) }
    var targetY by remember { mutableFloatStateOf(0.5f) }
    var round by remember { mutableIntStateOf(0) }

    LaunchedEffect(running, round) {
        if (running) {
            while (seconds > 0 && running) {
                delay(1000)
                seconds -= 1
                if (seconds == 0) running = false
            }
        }
    }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Panel, primary = Cyan,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Column(
            modifier = Modifier.fillMaxSize().background(Bg).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("ZETA AIM", color = Cyan, fontSize = 28.sp, fontWeight = FontWeight.Black)
            Text("TREINO DE PRECISÃO  •  MODO OFFLINE", color = Muted, fontSize = 11.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatCard("TEMPO", "${seconds}s", Modifier.weight(1f))
                StatCard("ACERTOS", "$hits", Modifier.weight(1f))
                StatCard("PRECISÃO", if (attempts == 0) "—" else "${(hits * 100 / attempts)}%", Modifier.weight(1f))
            }
            Box(
                modifier = Modifier.weight(1f).fillMaxWidth()
                    .background(Panel, RoundedCornerShape(22.dp))
            ) {
                if (running) {
                    BoxWithConstraints(Modifier.fillMaxSize()) {
                        val x = (maxWidth.value * targetX).coerceIn(28f, maxWidth.value - 28f)
                        val y = (maxHeight.value * targetY).coerceIn(28f, maxHeight.value - 28f)
                        Box(
                            Modifier.offset(x = (x - 25).dp, y = (y - 25).dp)
                                .size(50.dp).background(Cyan, CircleShape)
                                .clickable {
                                    hits++
                                    attempts++
                                    targetX = Random.nextFloat() * 0.76f + 0.12f
                                    targetY = Random.nextFloat() * 0.76f + 0.12f
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Box(Modifier.size(18.dp).background(Bg, CircleShape))
                        }
                    }
                } else {
                    Column(Modifier.align(Alignment.Center), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(if (seconds == 0) "TREINO FINALIZADO" else "PRONTO PARA TREINAR?",
                            color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Spacer(Modifier.height(8.dp))
                        Text("Toque nos alvos que aparecem na área.", color = Muted, fontSize = 12.sp)
                    }
                }
            }
            Button(
                onClick = {
                    if (running) {
                        running = false
                    } else {
                        seconds = 30
                        hits = 0
                        attempts = 0
                        targetX = 0.5f
                        targetY = 0.5f
                        round++
                        running = true
                    }
                },
                modifier = Modifier.fillMaxWidth().height(54.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Cyan, contentColor = Bg),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(if (running) "PAUSAR TREINO" else "INICIAR TREINO • 30s",
                    fontWeight = FontWeight.Black)
            }
            Text("Aplicativo independente. Não interage com o Free Fire nem altera o jogo.",
                color = Muted, fontSize = 10.sp)
        }
    }
}

@Composable
private fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier.background(Panel, RoundedCornerShape(14.dp)).padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(label, color = Muted, fontSize = 9.sp, fontWeight = FontWeight.Bold)
        Text(value, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
    }
}
