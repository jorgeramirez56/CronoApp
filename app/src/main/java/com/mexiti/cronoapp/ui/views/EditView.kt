/*package com.mexiti.cronoapp.ui.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.mexiti.cronoapp.R
import com.mexiti.cronoapp.model.Cronos
import com.mexiti.cronoapp.ui.components.CircleButton
import com.mexiti.cronoapp.ui.components.MainIconButton
import com.mexiti.cronoapp.ui.components.MainTextField
import com.mexiti.cronoapp.ui.components.MainTitle
import com.mexiti.cronoapp.ui.components.formatTiempo
import com.mexiti.cronoapp.viewmodel.CronometroViewModel
import com.mexiti.cronoapp.viewmodel.DataViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditView(navController: NavController,
             cronometroVM: CronometroViewModel,
             dataVM: DataViewModel,
             id: Long
             ){
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { MainTitle(title = stringResource(R.string.edit_cronometro)) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                navigationIcon = {
                    MainIconButton(
                        icon = Icons.Default.ArrowBack
                    ) {
                        navController.popBackStack()
                    }
                }
            )
        }
    ) {
        ContentEditView(it = it, navController, cronometroVM, dataVM,id)
        
    }
}


@Composable
fun ContentEditView(it: PaddingValues,
                    navController: NavController,
                    cronometroVM: CronometroViewModel,
                    dataVM: DataViewModel,
                    id: Long) {
    val state = cronometroVM.state
    LaunchedEffect(key1 = state.cronometroActivo) {
        cronometroVM.cronos()
    }
    LaunchedEffect(key1 = Unit) {
        cronometroVM.getCronoById(id)
    }
    Column(
        modifier = Modifier
            .padding(it)
            .padding(top = 30.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = formatTiempo(time = cronometroVM.time),
            fontSize = 50.sp,
            fontWeight = FontWeight.Bold
        )
        Row(horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(vertical = 16.dp)
        ){
            CircleButton(icon = painterResource(id = R.drawable.play_arrow_24),
                enabled = !state.cronometroActivo
            ){
                cronometroVM.iniciar()
            }
            CircleButton(icon = painterResource(id = R.drawable.pause_24),
                enabled = state.cronometroActivo
            ){
                cronometroVM.pausar()
            }
        }
        MainTextField(value = state.title,
            onValueChange = {cronometroVM.onValue(it)},
            label = "Title")
        Button(onClick = {
            dataVM.updateCrono(
                Cronos(
                    id = id,
                    title = state.title,
                    crono = cronometroVM.time
                )
            )
            navController.popBackStack()
        }) {
            Text(text = "Guardar Cambios")
        }
            DisposableEffect(Unit) {
                onDispose {
                    cronometroVM.detener()
                }
            }

    }
}*/



package com.mexiti.cronoapp.ui.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.mexiti.cronoapp.R
import com.mexiti.cronoapp.model.Cronos
import com.mexiti.cronoapp.ui.components.CircleButton
import com.mexiti.cronoapp.ui.components.MainIconButton
import com.mexiti.cronoapp.ui.components.MainTextField
import com.mexiti.cronoapp.ui.components.MainTitle
import com.mexiti.cronoapp.ui.components.formatTiempo
import com.mexiti.cronoapp.viewmodel.CronometroViewModel
import com.mexiti.cronoapp.viewmodel.DataViewModel

// La función EditView (Scaffold/TopBar) se mantiene igual
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditView(navController: NavController,
             cronometroVM: CronometroViewModel,
             dataVM: DataViewModel,
             id: Long
){
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { MainTitle(title = stringResource(R.string.edit_cronometro)) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.inverseSurface
                ),
                navigationIcon = {
                    MainIconButton(
                        icon = Icons.Default.ArrowBack
                    ) {
                        navController.popBackStack()
                    }
                }
            )
        }
    ) {
        ContentEditView(it = it, navController, cronometroVM, dataVM,id)

    }
}


@Composable
fun ContentEditView(it: PaddingValues,
                    navController: NavController,
                    cronometroVM: CronometroViewModel,
                    dataVM: DataViewModel,
                    id: Long) {
    val state = cronometroVM.state

    // 1. Estados locales para los nuevos campos
    // Usamos el valor inicial de Cronos.latitude (Double) convertido a String
    var latitudeInput by remember { mutableStateOf("") }
    // Usamos el valor inicial de Cronos.isFavorite (Boolean)
    var isFavorite by remember { mutableStateOf(false) }

    // 2. Efecto para cargar el registro y actualizar los ViewModels al inicio
    LaunchedEffect(key1 = Unit) {
        // Carga los datos del cronómetro (título y tiempo) en el estado del VM
        cronometroVM.getCronoById(id)

        // Asumiendo que dataVM tiene una función para obtener el registro completo
        val cronos = dataVM.getCronByID(id)// <<-- NECESITAS ESTA FUNCIÓN EN DataVM

        // Actualiza los estados locales con los datos del registro
        cronos?.let {
            latitudeInput = it.latitude.toString()
            isFavorite = it.isFavorite
        }
    }

    LaunchedEffect(key1 = state.cronometroActivo) {
        cronometroVM.cronos()
    }

    Column(
        modifier = Modifier
            .padding(it)
            .padding(top = 30.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = formatTiempo(time = cronometroVM.time),
            fontSize = 50.sp,
            fontWeight = FontWeight.Bold
        )
        Row(horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(vertical = 16.dp)
        ){
            CircleButton(icon = painterResource(id = R.drawable.play_arrow_24),
                enabled = !state.cronometroActivo
            ){
                cronometroVM.iniciar()
            }
            CircleButton(icon = painterResource(id = R.drawable.pause_24),
                enabled = state.cronometroActivo
            ){
                cronometroVM.pausar()
            }
        }

        // Campo para TÍTULO (String)
        MainTextField(value = state.title,
            onValueChange = {cronometroVM.onValue(it)},
            label = "Title")

        Spacer(modifier = Modifier.height(10.dp))

        // 3. Campo para LATITUD (Double)
        MainTextField(value = latitudeInput,
            onValueChange = { latitudeInput = it }  ,
            label = "Latitud (Double)",
            keyboardType = KeyboardType.Number
        )

        Spacer(modifier = Modifier.height(10.dp))

        // 4. Campo para ES FAVORITO (Boolean)
        Row(
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = isFavorite,
                onCheckedChange = { isFavorite = it }
            )
            Text(text = "Marcar como Favorito", modifier = Modifier.padding(start = 8.dp))
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = {
            // Conversión segura de Latitud a Double
            val latitudeValue = latitudeInput.toDoubleOrNull() ?: 0.0

            // 5. Se llama a updateCrono con las 4 propiedades
            dataVM.updateCrono(
                Cronos(
                    id = id,
                    title = state.title,
                    crono = cronometroVM.time,
                    latitude = latitudeValue, // <-- Dato Double añadido
                    isFavorite = isFavorite   // <-- Dato Boolean añadido
                )
            )
            navController.popBackStack()
        }) {
            Text(text = "Guardar Cambios")
        }
        DisposableEffect(Unit) {
            onDispose {
                cronometroVM.detener()
            }
        }
    }
}