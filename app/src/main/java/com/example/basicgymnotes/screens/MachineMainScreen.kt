package com.example.basicgymnotes.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.basicgymnotes.components.MachineListComponent
import com.example.basicgymnotes.viewmodels.MachineViewModel


@Composable
fun MachineMainScreen(
    innerPadding: PaddingValues,
    viewModel: MachineViewModel,
    navigateToDetailScreen: (id: Int) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    Column (
        modifier = Modifier.padding(innerPadding).padding(horizontal = 16.dp),
    ) {
        Column() {
            OutlinedTextField(
                value = uiState.searchText,
                onValueChange = { viewModel.filterMachine(it) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(15.dp),
                placeholder = { Text(text = "Buscar...") },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = MaterialTheme.colorScheme.onSurface,
                    unfocusedTextColor = Color.White,
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                )
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ){
                Text(fontWeight = FontWeight.Bold, fontSize = 25.sp, text = "Página principal:" + uiState.machineList.size)
                Button(
                    onClick = {viewModel.loadMachines()},
                    content = {Text(text = "Recargar")},
                    shape = RoundedCornerShape(15.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        if(uiState.isLoading) {
            Column (
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ){
                CircularProgressIndicator()
            }
        }else{
            if(uiState.machineList.isNotEmpty()) {
                LazyColumn(Modifier.clip(
                        RoundedCornerShape(15.dp)
                        )) {
                    itemsIndexed(uiState.machineList){ index, machine ->
                        MachineListComponent(machine = machine, navigateToDetailScreen = navigateToDetailScreen)
                        if(index < uiState.machineList.size - 1){
                            Box(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp).background(Color.Gray).height(1.dp)) {}
                        }
                    }
                }
            }else{
                Spacer(modifier = Modifier.height(50.dp))
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ){
                    Icon(Icons.Default.Warning, null)
                    Text(text = "No se ha encontrado nada", fontSize = 30.sp)
                }
            }

        }

    }

}