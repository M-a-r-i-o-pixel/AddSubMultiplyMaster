package com.example.addsubmultiplymaster

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation.Companion.keyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.addsubmultiplymaster.ui.theme.AddSubMultiplyMasterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AddSubMultiplyMasterTheme {
                askQuestion()
            }
        }
    }
}

fun generateRandomNumber(low_limit:Int=0,high_limit:Int=1000):Int{
    return (low_limit..high_limit).random()
}

fun generateRandomOperator():Char{
    return "+-*".random()
}

fun computeResult(num1:Int,num2:Int,operator:Char):Int{
    val res:Int=when(operator){
        '+'->num1+num2
        '-' -> num1-num2
        else->num1*num2
    }
    return res
}

@Composable
fun askQuestion(modifier:Modifier=Modifier){
    var num1:Int by remember{mutableStateOf(generateRandomNumber())}
    var num2:Int by remember{mutableStateOf(generateRandomNumber())}
    var operator:Char by remember{mutableStateOf(generateRandomOperator())}
    var enabledValue:Boolean by remember{mutableStateOf(true)}
    val enabledLabel:String="Enter your answer here."
    val notEnabledLabel:String="You already entered your answer.Click on next."
    var res:Int=computeResult(num1,num2,operator)
    Column(modifier=modifier.fillMaxSize().background(Color(0xFFE3F2FD)).padding(20.dp), verticalArrangement = Arrangement.Center,horizontalAlignment= Alignment.CenterHorizontally) {
        Text(
            text = "$num1 $operator $num2 = ?",
            fontSize = 30.sp,
            modifier = modifier,
            textAlign=TextAlign.Center
        )
        Spacer(modifier=modifier.height(5.dp))
        Text(
         text="Take your time...",
            fontSize=20.sp,
            modifier=modifier,
            textAlign=TextAlign.Center
        )
        Spacer(modifier.height(30.dp))
        var input by remember {mutableStateOf("")}
        TextField(
            modifier=modifier,
            value=input,
            onValueChange={input=it},
            enabled=enabledValue,
            label={Text(if(enabledValue) enabledLabel else notEnabledLabel)},
            keyboardOptions=KeyboardOptions(keyboardType=KeyboardType.Number)
        )
        Spacer(modifier.height(40.dp))
        var correctAnswer:Boolean by remember {mutableStateOf(false)}
        var answered:Boolean by remember {mutableStateOf(false)}
        Button(onClick={
            if(input.isNullOrEmpty() || input.isBlank())
                return@Button
            if(!answered && input.toInt()==res)
                correctAnswer=true
            else if (!answered) correctAnswer=false
            answered=true
            enabledValue=false
        },
            modifier=modifier,
            colors= ButtonDefaults.buttonColors(containerColor=Color.Blue),

            ){
            Text(
                text="Check",
                fontSize=20.sp,
                textAlign=TextAlign.Center,
                modifier=modifier,
                color=Color.Yellow,
                fontWeight=FontWeight.Bold
            )
        }
        Spacer(modifier=modifier.height(20.dp))
        Button(onClick={
            if(answered){
                num1=generateRandomNumber()
                num2=generateRandomNumber()
                operator=generateRandomOperator()
                input=""
                enabledValue=true
                answered=false
            }
        },
            modifier=modifier,
            colors=ButtonDefaults.buttonColors(containerColor=Color.Yellow)
        ){
            Text(
                text="Next",
                modifier=modifier,
                textAlign=TextAlign.Center,
                fontSize=20.sp,
                color=Color.Blue,
                fontWeight=FontWeight.Bold
            )
        }
        Spacer(modifier=modifier.height(20.dp))
        if(answered) {
            if (correctAnswer)
                Text(
                    text = "Correct!",
                    modifier = modifier,
                    fontSize = 30.sp,
                    textAlign = TextAlign.Center,
                    color=Color(0xFF2E7D32),
                    fontWeight= FontWeight.Bold
                )
            else
                Text(
                    text = "Incorrect!",
                    modifier = modifier,
                    fontSize = 30.sp,
                    textAlign = TextAlign.Center,
                    color=Color.Red,
                    fontWeight=FontWeight.Bold
                )
        }

    }

}



