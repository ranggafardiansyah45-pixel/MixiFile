package com.mixifile.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.OpenableColumns
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalContext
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
    val context = LocalContext.current
    val destinations = listOf(
        Destination("home", "Beranda", Icons.Default.Home),
        Destination("reader", "Baca", Icons.Default.MenuBook),
        Destination("creator", "Buat", Icons.Default.AddCircle),
        Destination("editor", "Edit", Icons.Default.Edit)
    )
    val current by nav.currentBackStackEntryAsState()
    val route = current?.destination?.route
    var selectedUri by remember { mutableStateOf<Uri?>(null) }
    var selectedName by remember { mutableStateOf<String?>(null) }

    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            try {
                val flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
                nav.context.contentResolver.takePersistableUriPermission(uri, flags)
            } catch (_: SecurityException) { }
            selectedUri = uri
            selectedName = queryDisplayName(context, uri)
            nav.navigate("reader")
        }
    }
    fun openPicker() = picker.launch(arrayOf(
        "application/pdf",
        "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
        "application/msword",
        "text/plain",
        "application/rtf",
        "application/vnd.oasis.opendocument.text",
        "*/*"
    ))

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
            composable("home") { HomeScreen(onOpenFile = ::openPicker, onCreate = { nav.navigate("creator") }, recentName = selectedName) }
            composable("reader") { ReaderScreen(fileName = selectedName, fileUri = selectedUri, onOpenFile = ::openPicker) }
            composable("creator") { FeatureScreen("Buat Dokumen", "Mulai dokumen kosong atau gunakan template.") }
            composable("editor") { FeatureScreen("Editor Dokumen", "Pengeditan dokumen akan dibangun pada tahap berikutnya.") }
            composable("settings") { FeatureScreen("Pengaturan", "Preferensi aplikasi MixiFile.") }
        }
    }
}


@Composable
private fun HomeScreen(onOpenFile: () -> Unit, onCreate: () -> Unit, recentName: String?) {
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
                OutlinedButton(onClick = onOpenFile, modifier = Modifier.weight(1f)) {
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
                        Text(recentName ?: "Belum ada dokumen")
                        Text(
                            if (recentName != null) "File terakhir dipilih pada sesi ini." else "Pilih Buka file untuk memulai.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ReaderScreen(fileName: String?, fileUri: Uri?, onOpenFile: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(Icons.Default.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(48.dp))
        Spacer(Modifier.height(16.dp))
        Text(fileName ?: "Belum ada dokumen", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        Text(
            if (fileUri != null) "File berhasil dipilih. Mesin pembaca PDF/DOCX akan ditambahkan pada tahap berikutnya."
            else "Pilih dokumen dari penyimpanan perangkat untuk mulai.",
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(20.dp))
        Button(onClick = onOpenFile) {
            Icon(Icons.Default.FolderOpen, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Pilih dokumen")
        }
    }
}

private fun queryDisplayName(context: android.content.Context, uri: Uri): String {
    val resolver = context.contentResolver
    return try {
        resolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
            val index = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
            if (cursor.moveToFirst() && index >= 0) cursor.getString(index) else uri.lastPathSegment ?: "Dokumen"
        } ?: (uri.lastPathSegment ?: "Dokumen")
    } catch (_: Exception) {
        uri.lastPathSegment ?: "Dokumen"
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
