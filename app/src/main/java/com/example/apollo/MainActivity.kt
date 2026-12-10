package com.example.apollo

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import com.example.apollo.ui.theme.ApolloTheme
import java.io.File

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ApolloTheme {
                ApolloBackFileIO()
            }
        }
    }
}

@Composable
fun ApolloBackFileIO(modifier: Modifier = Modifier){
    val apolloDir = apolloFileCreate()
    ApolloPermission()
    val files = getAudioFiles(apolloDir)
    Scaffold() {innerPadding->
        LazyColumn(modifier = Modifier.padding(innerPadding)) {
            items(files){file->
                SongCard(file)
            }
        }
    }
}

@Composable
fun SongCard(file: File, modifier:Modifier = Modifier){
    Card(modifier = modifier) {
        Text(
            text = file.nameWithoutExtension
        )
    }
}





@Composable
fun ApolloPermission(){
    val context = LocalContext.current

    val permission = if(Build.VERSION.SDK_INT>=33){
        Manifest.permission.READ_MEDIA_AUDIO
    }else{
        Manifest.permission.READ_EXTERNAL_STORAGE
    }
    var hasPermission by remember {mutableStateOf(
        ContextCompat.checkSelfPermission(context, permission) ==
                PackageManager.PERMISSION_GRANTED
    )}

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted -> hasPermission = granted }
    LaunchedEffect(Unit) {
        if(!hasPermission) launcher.launch(permission)
    }
}


