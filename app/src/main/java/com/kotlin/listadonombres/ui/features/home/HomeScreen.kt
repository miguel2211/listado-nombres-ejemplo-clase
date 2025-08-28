package com.kotlin.listadonombres.ui.features.home

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.kotlin.listadonombres.ui.components.NameCard

var names = listOf("Juan", "Pedro", "Jorge", "María", "Luisa", "Ignacio", "Francisco", "Teresa", "Rudy", "Marta", "Ramiro", "Bryan", "Miguel", "Blanca", "Francisco", "Teresa", "Rudy", "Marta", "Ramiro", "Bryan", "Miguel", "Blanca")

fun filteredNames(searchText: String): List<String> {
    val searchTextNormalized = searchText.trim()
    return names.filter { it.contains(searchTextNormalized, ignoreCase = true) }
}

@Composable
fun HomeScreen() {

    var searchText by rememberSaveable { mutableStateOf("") }
    var filteredNames by rememberSaveable { mutableStateOf(names) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            TextField(
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Filtrar por nombre")
                },
                value = searchText,
                shape = MaterialTheme.shapes.medium,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.onPrimary,
                    unfocusedContainerColor = MaterialTheme.colorScheme.onPrimary,
                    disabledContainerColor = MaterialTheme.colorScheme.onPrimary,

                    focusedIndicatorColor = MaterialTheme.colorScheme.background,
                    unfocusedIndicatorColor = MaterialTheme.colorScheme.background,
                    disabledIndicatorColor = MaterialTheme.colorScheme.background,
                ),

                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search"
                    )
                },

                trailingIcon = {
                    if (searchText.isNotEmpty()) {
                        Button(
                            modifier = Modifier
                                .padding(0.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.Transparent,
                                contentColor = MaterialTheme.colorScheme.primary
                            ),
                            onClick = {
                                searchText = ""
                                filteredNames = filteredNames("")
                            }
                        ) {
                            Icon(

                                imageVector = Icons.Default.Clear,
                                contentDescription = "Clear"
                            )
                        }
                    }
                },

                onValueChange = { value ->
                    searchText = value
                    filteredNames = filteredNames(searchText)
                },
            )
        }
        itemsIndexed(filteredNames) { index, name ->
            Log.d("HomeScreen", "Name: $name")
            NameCard(name = "$index. $name")
        }
    }
}