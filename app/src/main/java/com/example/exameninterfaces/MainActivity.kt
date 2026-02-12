package com.example.exameninterfaces

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.exameninterfaces.ui.theme.ExamenInterfacesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

                    Columna()
                }
            }
        }




@Preview (showBackground = true)
@Composable
fun Columna(){

    Column {
        Text(text = "Adrian")
        Text(text = "Lobo")

        var counter by remember { mutableStateOf(0) }


        Column() {
            Image(
                painter = painterResource(id = R.drawable.logo_starbucks),
                contentDescription = "Imagen_Starbucks",
                modifier = Modifier.clickable {
                    counter++
                }
            )
            Text(text = counter.toString(), modifier = Modifier.padding(top = 50.dp) , color = Color.Black)
        }


        LazyColumn() {
            item(){
                Image(
                    painter = painterResource(id = R.drawable.logo_starbucks),
                    contentDescription = "Imagen Starbucks",
                )

                Text(text = "Numero 1")
                Image(
                    modifier = Modifier.fillMaxWidth().height(100.dp) ,
                    painter = painterResource(id = R.drawable.logo_nike),
                    contentDescription = "Imagen Nike",
                )

                Text(text = "Numero 2")
                Image(
                    modifier = Modifier.fillMaxWidth().height(100.dp),
                    painter = painterResource(id = R.drawable.logo_batman),
                    contentDescription = "Imagen Batman",
                )

                Text(text = "Numero 3")

                Image(
                    modifier = Modifier.fillMaxWidth().height(100.dp),
                    painter = painterResource(id = R.drawable.logo_yt),
                    contentDescription = "Imagen Youtube",
                )

                Text(text = "Numero 4")

                Image(
                    modifier = Modifier.fillMaxWidth().height(100.dp),
                    painter = painterResource(id = R.drawable.logo_volkswagen),
                    contentDescription = "Imagen Volkswagen",
                )

                Text(text = "Numero 5")

                Image(
                    modifier = Modifier.fillMaxWidth().height(100.dp),
                    painter = painterResource(id = R.drawable.logo_cocacola),
                    contentDescription = "Imagen CocaCola",
                )

                Text(text = "Numero 6")

                LazyRow () {
                    item(){
                        Image(
                            modifier = Modifier.width(100.dp).height(100.dp),
                            painter = painterResource(id = R.drawable.logo_starbucks),
                            contentDescription = "Imagen Starbucks",
                        )

                        Text(text = "Numero 1")
                        Image(
                            modifier = Modifier.width(100.dp).height(100.dp) ,
                            painter = painterResource(id = R.drawable.logo_nike),
                            contentDescription = "Imagen Nike",
                        )

                        Text(text = "Numero 2")
                        Image(
                            modifier = Modifier.width(100.dp).height(100.dp),
                            painter = painterResource(id = R.drawable.logo_batman),
                            contentDescription = "Imagen_Starbucks",
                        )

                        Text(text = "Numero 3")
                    }
                }


            }
        }

    }
}



@Preview
@Composable
fun Imagen_Contador() {

    var counter by remember { mutableStateOf(0) }


    Column() {
        Image(
            painter = painterResource(id = R.drawable.logo_starbucks),
            contentDescription = "Imagen_Starbucks",
            modifier = Modifier.clickable {
                counter++
            }
        )
        Text(text = counter.toString(), modifier = Modifier.padding(top = 50.dp) , color = Color.Black)
    }
}

@Preview
@Composable
fun Lista_Vertical(){
    LazyColumn() {
    item(){
        Image(
            modifier = Modifier.fillMaxWidth().height(100.dp),
            painter = painterResource(id = R.drawable.logo_starbucks),
            contentDescription = "Imagen Starbucks",
        )

        Text(text = "Numero 1")
        Image(
            modifier = Modifier.fillMaxWidth().height(100.dp) ,
            painter = painterResource(id = R.drawable.logo_nike),
            contentDescription = "Imagen Nike",
        )

        Text(text = "Numero 2")
        Image(
            modifier = Modifier.fillMaxWidth().height(100.dp),
            painter = painterResource(id = R.drawable.logo_batman),
            contentDescription = "Imagen_Starbucks",
        )

        Text(text = "Numero 3")

        LazyRow () {
            item(){
                Image(
                    modifier = Modifier.width(100.dp).height(100.dp),
                    painter = painterResource(id = R.drawable.logo_starbucks),
                    contentDescription = "Imagen Starbucks",
                )

                Text(text = "Numero 1")
                Image(
                    modifier = Modifier.width(100.dp).height(100.dp) ,
                    painter = painterResource(id = R.drawable.logo_nike),
                    contentDescription = "Imagen Nike",
                )

                Text(text = "Numero 2")
                Image(
                    modifier = Modifier.width(100.dp).height(100.dp),
                    painter = painterResource(id = R.drawable.logo_batman),
                    contentDescription = "Imagen_Starbucks",
                )

                Text(text = "Numero 3", )
            }
        }


    }
    }
}







