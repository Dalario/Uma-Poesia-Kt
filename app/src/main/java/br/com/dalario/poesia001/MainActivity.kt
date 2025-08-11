package br.com.dalario.poesia001

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.dalario.poesia001.ui.theme.Poesia001Theme
import br.com.dalario.poesia001.ui.theme.fontnova
import org.intellij.lang.annotations.JdkConstants
import java.nio.file.WatchEvent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Poesia001Theme {
                Surface(modifier = Modifier.fillMaxSize(),
                        color= Color(0xFF9B83E7)
                    ) {
                    Greeting()
                }
            }
        }
    }
}

@Composable
fun Greeting() {

    val atual= remember() {
        mutableStateOf("<3<3<3<3<3<3<3<3<3<3<3 Feito com muito carinho Para ti : \nMi amor <3<3<3<3<3<3<3<3<3<3<3")
    }

    val feliz = remember() {
        mutableStateOf("De tudo ao meu amor serei atento\n" +
                "Antes, e com tal zelo, e sempre, e tanto\n" +
                "Que mesmo em face do maior encanto\n" +
                "Dele se encante mais meu pensamento.")
    }

    val triste = remember() {
        mutableStateOf( "Dialética\n" +
                "\n" +
                "É claro que a vida é boa\n" +
                "E a alegria, a única indizível emoção\n" +
                "É claro que te acho linda\n" +
                "Em ti bendigo o amor das coisas simples\n" +
                "É claro que te amo\n" +
                "E tenho tudo para ser feliz.\n")
    }

    val depressao = remember() {
        mutableStateOf("Nem tudo é dias de sol,\n" +
                "E a chuva, quando falta muito, pede-se\n" +
                "Por isso tomo a infelicidade com a felicidade\n" +
                "Naturalmente, como quem não estranha\n" +
                "Que haja montanhas e planícies\n" +
                "E que haja rochedos e erva...")
    }

    val raiva = remember() {
        mutableStateOf("A felicidade aparece para aqueles que choram.\n" +
                "Para aqueles que se machucam.\n" +
                "Para aqueles que buscam e tentam sempre.\n" +
                "E para aqueles que reconhecem\n" +
                "a importância das pessoas que passam por suas vidas.")
    }

    Column (modifier = Modifier
        .fillMaxWidth()
        .padding(top = 35.dp),
        horizontalAlignment = Alignment.CenterHorizontally
        ){
        Column(verticalArrangement = Arrangement.Center,horizontalAlignment =  Alignment.CenterHorizontally,
            modifier = Modifier
            .size(350.dp, 120.dp)
            .background(color = Color(0xFFCDB4FF), shape = RoundedCornerShape(topStart = 70.dp, bottomEnd = 70.dp))
                .border(5.dp, color = Color(0xFF121212), shape = RoundedCornerShape(topStart = 70.dp, bottomEnd = 70.dp)),

        ) {
            Text(
                text = "Uma Poesia \n\nPara cada momento",
                fontFamily = fontnova,
                fontSize = (40.sp),
                fontStyle = FontStyle.Italic,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold
            )
        }
        Row (modifier = Modifier.padding(top = 20.dp)){
            Button(
                onClick = {atual.value = feliz.value},
                colors = ButtonDefaults.buttonColors(Color(0xFFFFF771)
                ),
                modifier = Modifier.size(170.dp, 90.dp),
                border = BorderStroke(2.dp, color= Color(0xFF121212))
            ) {
                Text(
                    "Feliz <3",
                    fontSize = (20.sp),
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.padding(horizontal = 10.dp))

            Button(
                onClick = {atual.value =triste.value },
                colors = ButtonDefaults.buttonColors(Color(0xA956CFFF)),
                modifier = Modifier.size(170.dp, 90.dp),
                border = BorderStroke(2.dp, color= Color(0xFF121212))
            ) {
                Text(
                    "Triste :/",
                    fontSize = (20.sp),
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        Row (modifier = Modifier.padding(top= 20.dp)){
            Button(
                onClick = {atual.value = depressao.value},
                colors = ButtonDefaults.buttonColors(Color(0xFFC574FA)),
                modifier = Modifier.size(170.dp, 90.dp),
                border = BorderStroke(2.dp, color= Color(0xFF121212))
            ) {
                Text(
                    "Depressão",
                    fontSize = 20.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.padding(horizontal = 10.dp))

            Button(
                onClick = {atual.value = raiva.value},
                colors = ButtonDefaults.buttonColors(Color(0xFFFF7C7C)),
                modifier = Modifier.size(170.dp, 90.dp),
                border = BorderStroke(2.dp, color= Color(0xFF000000))
            ){
                Text(
                    "Raiva :(",
                    fontSize = (20.sp),
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        Spacer(modifier = Modifier.padding(top = 15.dp))
        Text(
            text = "Pressione um dos botões acima",
            fontSize = (30.sp),
            fontFamily = fontnova,
            fontWeight = FontWeight.Bold
        )

        Column(
            modifier = Modifier
                .padding(top= 10.dp)
                .background(shape = RoundedCornerShape(20.dp), color = Color(0xFFCDB4FF))
                .size(width = 300.dp, height = 360.dp)
                .border(3.dp, color = Color(0xFF000000), shape = RoundedCornerShape(20.dp)),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center


        ) {
            Text("${atual.value}", modifier = Modifier
                .size(width = 230.dp, height = 320.dp),
                textAlign = TextAlign.Start,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

