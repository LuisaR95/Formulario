package com.example.formulario

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.*
import androidx.compose.runtime.*

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.nio.file.WatchEvent


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FormularioApp()
        }

    }
}

data class FormState(val nombre: String= "",val email: String= "", val password: String= "",val nombreError: String?= null, val emailError: String?=null, val passwordError: String?= null)

@Composable
fun FormularioApp(){
    var form by remember { mutableStateOf(FormState()) }
    var  enviado by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {

        Text(text = "Registro" , fontSize = 28.sp, modifier = Modifier.padding(32.dp))

        TextField(value = form.nombre, onValueChange = {form = form.copy(nombre = it)}, label = {Text("Nombre")}, modifier = Modifier.fillMaxWidth(), isError = form.nombreError != null)
        if (form.nombreError != null){
            Text(form.nombreError!!, color = Color.Red, fontSize = 12.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        TextField(value = form.email, onValueChange = {form = form.copy(email = it)}, label = {Text("Email")}, modifier = Modifier.fillMaxWidth(), isError = form.emailError !=null)
        if (form.emailError != null){
            Text(form.emailError!!, color = Color.Red, fontSize = 12.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        TextField(value = form.password, onValueChange = {form = form.copy(password = it)}, label = {Text("Contraseña")}, modifier = Modifier.fillMaxWidth(), isError =  form.passwordError != null)
        if (form.passwordError != null){
            Text(form.passwordError!!, color = Color.Red, fontSize = 12.sp)
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = {
            val nombreError = if(form.nombre.isBlank()) "Nombre requerido" else null
            val emailError = when{
                form.email.isBlank() -> "Email requerido"
                !form.email.contains("@") -> "Email invalido"
                else -> null
            }
            val passwordError = when{
                form.email.isBlank() -> "Contraseña requerido"
                form.password.length < 6 -> "Minimo 6 caracteres"
                else -> null
            }

            form = form.copy(nombreError = nombreError, emailError = emailError, passwordError = passwordError)

            if(nombreError == null && emailError == null && passwordError==null){
                enviado = true
            }
        }, modifier = Modifier.fillMaxWidth()) {

            Text("Registrarse")
        }

        if(enviado){
            Spacer(modifier = Modifier.height(32.dp))
            Text("!Registro exitoso!", color = Color.Green, fontSize = 18.sp)
        }
    }
}