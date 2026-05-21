package com.norbel.basededatos

import android.content.Context
import java.io.File

object ArchivoExterno {

    fun guardar(context: Context, contenido: String) {
        val archivo = File(context.getExternalFilesDir(null), "datos_externos.txt")
        archivo.writeText(contenido)
    }

    fun leer(context: Context): String {
        val archivo = File(context.getExternalFilesDir(null), "datos_externos.txt")
        return if (archivo.exists()) archivo.readText() else "Archivo no encontrado"
    }
}