package com.example.apollo

import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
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
    val hasPermission = apolloPermission()
    val files = remember(hasPermission) {
        if (hasPermission) getAudioFiles(apolloDir) else emptyList()
    }
    var screenState by remember { mutableIntStateOf(1) }

    Scaffold(
        topBar = { TopAppBarApollo() }
    ) {innerPadding->

        if(screenState == 1){
            Column(modifier = Modifier.padding(innerPadding)) {
                LazyColumn{
                    items(files) { file ->
                        SongCard(screenState,file)
                    }
                }
            }
        }
        else if(screenState == 2){
            ApolloMusicPlayerUI()
        }
    }
}

@Composable
fun SongCard(screenstate: Int, file: File, modifier: Modifier = Modifier) {
    Button(
        onClick = {

        },
        colors = ButtonDefaults.buttonColors(
            Color.Transparent
        ),
    ) {
        Card( modifier = modifier.padding(1.dp)){
            Row(verticalAlignment = Alignment.CenterVertically,modifier = Modifier.fillMaxWidth()) {
                Image(
                    painter = painterResource(R.drawable.music_image),
                    contentDescription = "music image",
                    modifier = Modifier
                        .padding(16.dp)
                        .size(56.dp)
                )
                Column {
                    Text(text = file.nameWithoutExtension)
                    Text(text = "Type: ${file.extension}")
                }
            }

        }
    }
}





@Composable
fun apolloPermission(): Boolean{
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
    return hasPermission
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarApollo(modifier:Modifier = Modifier){

    CenterAlignedTopAppBar(
        title = {
            Row(
            ) {
                Text(
                    text = stringResource(R.string.app_name)
                )
            }
        }
    )
}


@Composable
fun ApolloMusicPlayerUI(modifier:Modifier = Modifier){

}


@Preview(showBackground = true)
@Composable
fun ShowUI(){
    ApolloMusicPlayerUI()
}
