package com.mixifile.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mixifile.app.ui.theme.MixiFileTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MixiFileTheme { MixiFileApp() } }
    }
}

private data class Destination(val route: String, val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MixiFileApp() {
    val nav = rememberNavController()
    val destinations = listOf(
        Destination("home", "Beranda", Icons.Default.Home),
        Destination("reader", "Baca", Icons.Default.MenuBook),
        Destination("creator", "Buat", Icons.Default.AddCircle),
        Destination("editor", "Edit", Icons.Default.Edit)
    )
    val current by nav.currentBackStackEntryAsState()
    val route = current?.destination?.route

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("MixiFile", style = MaterialTheme.typography.titleLarge) },
                actions = {
                    IconButton(onClick = { nav.navigate("settings") }) {
                        Icon(Icons.Default.Settings, contentDescription = "Pengaturan")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                destinations.forEach { item ->
                    NavigationBarItem(
                        selected = route == item.route,
                        onClick = { nav.navigate(item.route) { launchSingleTop = true } },
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(navController = nav, startDestination = "home", modifier = Modifier.padding(padding)) {
            composable("home") { HomeScreen(onOpenReader = { nav.navigate("reader") }, onCreate = { nav.navigate("creator") }) }
            composable("reader") { FeatureScreen("Pembaca Dokumen", "Buka dan baca PDF, DOCX, TXT, RTF, dan ODT.") }
            composable("creator") { FeatureScreen("Buat Dokumen", "Mulai dokumen kosong atau gunakan template.") }
            composable("editor") { FeatureScreen("Editor Dokumen", "Pengeditan dokumen akan dibangun pada tahap berikutnya.") }
            composable("settings") { FeatureScreen("Pengaturan", "Preferensi aplikasi MixiFile.") }
        }
    }
}

@Composable
private fun HomeScreen(onOpenReader: () -> Unit, onCreate: () -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Semua dokumen, satu tempat.", style = MaterialTheme.typography.headlineSmall)
            Text("Bekerja offline. Dokumen tetap berada di perangkat.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = onCreate, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.Add, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Dokumen baru")
                }
                OutlinedButton(onClick = onOpenReader, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Default.FolderOpen, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Buka file")
                }
            }
        }
        item { Text("Fitur utama", style = MaterialTheme.typography.titleMedium) }
        item { FeatureCard(Icons.Default.MenuBook, "Pembaca", "PDF, DOCX, TXT, RTF, dan ODT") }
        item { FeatureCard(Icons.Default.Edit, "Editor", "Format teks dan tata letak dokumen") }
        item { FeatureCard(Icons.Default.Description, "Template", "Makalah, skripsi, proposal, dan lainnya") }
        item { Text("Dokumen terbaru", style = MaterialTheme.typography.titleMedium) }
        item {
            Card {
                Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.InsertDriveFile, contentDescription = null)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("Belum ada dokumen")
                        Text("Dokumen yang dibuka akan muncul di sini.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
private fun FeatureCard(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String) {
    Card {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.width(14.dp))
            Column {
                Text(title, style = MaterialTheme.typography.titleSmall)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun FeatureScreen(title: String, description: String) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(8.dp))
        Text(description, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(20.dp))
        Text("Modul ini akan dikembangkan bertahap.", style = MaterialTheme.typography.labelLarge)
    }
}
