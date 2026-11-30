package es.iesoretania.ejercicionavigationcomponentobjeto

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Persona(
    val nombre: String,
    val apellidos: String,
    val telefono: String
) : Parcelable
