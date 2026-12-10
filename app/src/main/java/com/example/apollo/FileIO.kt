package com.example.apollo

import android.os.Environment
import android.util.Log
import java.io.File
import android.Manifest
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

fun apolloFileCreate(): File{
    val musicPath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC)
    val apollo = File(musicPath,"Apollo")

    if (apollo.exists()&&apollo.isDirectory){
        Log.d("apolloFileAlreadyFound","no creation of apollo due to already there")
    }
    else{
        apollo.mkdirs()
        Log.d("apolloMkdirs","/mkdir'ed in Internal Storage's Music Folder")
    }
    return apollo
}

fun getAudioFiles(folder: File):List<File>{
    val audioExtension = setOf("mp3", "m4a", "wav", "flac", "ogg", "aac")
    return folder.listFiles()?.filter{it.isFile&&it.extension.lowercase() in audioExtension}?:emptyList()
}