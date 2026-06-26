package br.com.curso.cartaotreinador

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ModernTrainerCard()
        }
    }
}

// 🔥 MODELO SIMPLES DE TREINADOR
data class Trainer(
    val name: String,
    val title: String,
    val avatar: Int,
    val pokemon1: Int,
    val pokemon2: Int,
    val pokemon3: Int
)

@Composable
fun ModernTrainerCard() {

    // 🔥 dois treinadores
    val trainers = listOf(
        Trainer(
            "ASH KETCHUM",
            "MESTRE POKÉMON • PALLET TOWN",
            R.drawable.trainer_avatar,
            R.drawable.pikachu,
            R.drawable.charizard,
            R.drawable.blastoise
        ),
        Trainer(
            "RED",
            "LENDA DA MONTANHA PRATA",
            R.drawable.trainer_avatar,
            R.drawable.charizard,
            R.drawable.blastoise,
            R.drawable.pikachu
        )
    )

    var index by remember { mutableIntStateOf(0) }
    var element by remember { mutableIntStateOf(0) }

    val trainer = trainers[index]

    // 🔥 TIPOS ELEMENTAIS (mudam fundo)
    val backgrounds = listOf(
        Brush.verticalGradient(listOf(Color(0xFF0F0C29), Color(0xFF302B63), Color(0xFF24243E))), // normal
        Brush.verticalGradient(listOf(Color(0xFF1B5E20), Color(0xFF43A047), Color(0xFFA5D6A7))), // grass
        Brush.verticalGradient(listOf(Color(0xFFB71C1C), Color(0xFFE53935), Color(0xFFFF8A80))), // fire
        Brush.verticalGradient(listOf(Color(0xFF0D47A1), Color(0xFF1976D2), Color(0xFF90CAF9)))  // water
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgrounds[element]),
        contentAlignment = Alignment.Center
    ) {

        Card(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.cardColors(Color.White.copy(alpha = 0.95f))
        ) {

            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // 🔥 AVATAR
                Image(
                    painter = painterResource(trainer.avatar),
                    contentDescription = null,
                    modifier = Modifier
                        .size(130.dp)
                        .clip(CircleShape)
                        .border(2.dp, Color.White, CircleShape),
                    contentScale = ContentScale.Crop
                )

                Spacer(Modifier.height(16.dp))

                Text(trainer.name, fontSize = 24.sp, fontWeight = FontWeight.Black)

                Text(
                    trainer.title,
                    style = TextStyle(fontSize = 12.sp, color = Color.Gray)
                )

                HorizontalDivider(Modifier.padding(vertical = 20.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    StatItem(Icons.Filled.Star, "Rank", "S+", Color(0xFFFFA000))
                    StatItem(Icons.Filled.ThumbUp, "Wins", "1540", Color(0xFF1976D2))
                }

                Spacer(Modifier.height(20.dp))

                Text("MEU TIME", fontWeight = FontWeight.Bold)

                Spacer(Modifier.height(12.dp))

                Row {
                    PokemonIcon(trainer.pokemon1)
                    Spacer(Modifier.width(12.dp))
                    PokemonIcon(trainer.pokemon2)
                    Spacer(Modifier.width(12.dp))
                    PokemonIcon(trainer.pokemon3)
                }

                Spacer(Modifier.height(24.dp))

                // 🔥 BOTÕES NOVOS
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Button(
                        onClick = {
                            element = (element + 1) % backgrounds.size
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF6A1B9A)
                        )
                    ) {
                        Text("Tipo Elemental")
                    }

                    Button(
                        onClick = {
                            index = (index + 1) % trainers.size
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFD32F2F)
                        )
                    ) {
                        Text("Próximo")
                    }
                }
            }
        }
    }
}

@Composable
fun StatItem(icon: ImageVector, label: String, value: String, tint: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, contentDescription = null, tint = tint)
        Text(value, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text(label, fontSize = 10.sp, color = Color.Gray)
    }
}

@Composable
fun PokemonIcon(resId: Int) {
    Box(
        modifier = Modifier
            .size(70.dp)
            .clip(CircleShape)
            .background(Color.White)
            .border(1.dp, Color.LightGray, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(resId),
            contentDescription = null,
            modifier = Modifier.fillMaxSize()
        )
    }
}