package com.salesflow.erp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { SalesFlowApp() } }
    }
}

@Composable
private fun SalesFlowApp() {
    var userId by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var loggedIn by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf("Dashboard") }

    if (!loggedIn) {
        Surface(Modifier.fillMaxSize()) {
            Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center) {
                Text("SalesFlow ERP", style = MaterialTheme.typography.headlineLarge)
                Text("Salesman Login", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(24.dp))
                OutlinedTextField(userId, { userId = it }, label = { Text("Salesman ID") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(password, { password = it }, label = { Text("Password") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(20.dp))
                Button(onClick = { if (userId.isNotBlank() && password.isNotBlank()) loggedIn = true }, modifier = Modifier.fillMaxWidth()) { Text("Login (UI demo only)") }
                Text("Demo screen only. Secure authentication is not connected yet.", style = MaterialTheme.typography.bodySmall)
            }
        }
    } else {
        Scaffold(bottomBar = {
            NavigationBar {
                listOf("Dashboard", "Outlets", "Orders", "Collection", "Profile").forEach { item ->
                    NavigationBarItem(selected == item, onClick = { selected = item }, icon = { }, label = { Text(item) })
                }
            }
        }) { padding ->
            LazyColumn(Modifier.fillMaxSize().padding(padding).padding(20.dp)) {
                item { Text("SalesFlow ERP", style = MaterialTheme.typography.headlineMedium) }
                item { Text("Welcome, $userId", style = MaterialTheme.typography.titleMedium) }
                item { Spacer(Modifier.height(18.dp)) }
                item { Text(selected, style = MaterialTheme.typography.headlineSmall) }
                item { Spacer(Modifier.height(12.dp)) }
                when (selected) {
                    "Dashboard" -> {
                        item { MetricCard("Today Sales", "₹0") }
                        item { MetricCard("Orders", "0") }
                        item { MetricCard("Collections", "₹0") }
                        item { MetricCard("Target Achievement", "0%") }
                    }
                    "Outlets" -> item { Text("Outlet management will be connected to the database in the next phase.") }
                    "Orders" -> item { Text("Product catalogue and order booking are planned for the next phase.") }
                    "Collection" -> item { Text("Payment collection entry is planned for the next phase.") }
                    "Profile" -> {
                        item { Text("Salesman ID: $userId") }
                        item { Button(onClick = { loggedIn = false; password = "" }) { Text("Logout") } }
                    }
                }
            }
        }
    }
}

@Composable
private fun MetricCard(title: String, value: String) {
    Card(Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
        Column(Modifier.padding(18.dp)) {
            Text(title, style = MaterialTheme.typography.bodyMedium)
            Text(value, style = MaterialTheme.typography.headlineMedium)
        }
    }
}
