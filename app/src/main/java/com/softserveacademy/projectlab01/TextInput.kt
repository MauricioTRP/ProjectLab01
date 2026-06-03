package com.softserveacademy.projectlab01

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import com.softserveacademy.projectlab01.ui.theme.ProjectLab01Theme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class GreetingViewModel : ViewModel() {
    private val _user = MutableStateFlow("") // Mantiene estado interno
    val user = _user.asStateFlow() // Lee el UI

    fun updateUser(newValue: String) {
        _user.value = newValue
    }
}

@Composable
fun GreetingHandleState(
    viewModel: GreetingViewModel,
    modifier: Modifier = Modifier
) {
    val user by viewModel.user.collectAsState() // Lee actualizaciones y notifica el renderizado

    GreetingComposable(user) { newValue ->
        viewModel.updateUser(newValue) // Función del VM que permite actualizar el estado
        Log.d("GreetingHandleState", "New value: $newValue")
    }
}

@Composable
fun GreetingComposable(user: String, onChange: (String) -> Unit) {
    Column {
        Text("Hello $user")
        OutlinedTextField(
            value = user,
            onValueChange = onChange
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ProjectLab01Theme {
        // GreetingComposable()
    }
}


















