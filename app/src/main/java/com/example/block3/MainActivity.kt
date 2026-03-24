package com.example.block3

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


val tag = "LifeActivity"
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(tag, "OnCreate()")
            setContent {
                CustomTheme{
                    val navController = rememberNavController()
                    NavHost(
                        navController = navController,
                        startDestination = "home")
                    {
                        composable("home"){
                            home{
                                navController.navigate("details")
                            }
                        }
                        composable("details") {
                            details()
                        }
                    }

                }

            }
        }
    override fun onStart(){
        super.onStart()
        Log.d(tag, "onStart()")
    }
    override fun onResume(){
        super.onResume()
        Log.d(tag, "onResume()")
    }
    override fun onPause(){
        super.onPause()
        Log.d(tag, "onPause()")
    }
    override fun onStop(){
        super.onStop()
        Log.d(tag, "onStop()")
    }
    override fun onDestroy(){
        super.onDestroy()
        Log.d(tag, "onDestroy()")
    }


}
@Composable
fun home(command: () -> Unit){
    Column(modifier = Modifier
        .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center){
        Button(onClick = command,
            colors = ButtonDefaults.buttonColors(
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                containerColor = MaterialTheme.colorScheme.secondary),
                ) {
            Text("To details")
        }
    }

}

data class Item(var head: String, var text: String, var image: Painter)
@Composable
fun details(){
    val items = listOf(Item("1", "first item", painterResource(R.drawable.i)),
        (Item("2", "second item", painterResource(R.drawable.i))),
        (Item("3", "third item", painterResource(R.drawable.i))))
    Box(modifier = Modifier.background(MaterialTheme.colorScheme.primary)) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 25.dp),
        contentPadding = PaddingValues(5.dp)
    ) {
        itemsIndexed(items) { index, value ->
            Card(
                shape = MaterialTheme.shapes.medium
            ) {
                Row(
                    modifier = Modifier
                        .padding(start = 5.dp)
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.primaryContainer)
                ) {

                    Text(value.head, fontSize = 30.sp,)
                    Text(value.text, fontSize = 30.sp, modifier = Modifier.padding(start = 10.dp))
                    Image(
                        painter = value.image,
                        contentDescription = value.head,
                        modifier = Modifier
                            .size(60.dp)
                            .padding(start = 10.dp)
                    )
                    }
                }
            }
        }
    }
}

