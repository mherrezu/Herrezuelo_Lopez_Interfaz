package com.example.herrezuelo_lopez_interfaz.Ejercicio2

import com.example.herrezuelo_lopez_interfaz.R

// Clase que contiene los datos de las webs.
// Es un companion object para que pueda ser accedido desde cualquier parte del proyecto.
class DatosWebs {

    companion object {

        val webs: MutableList<WebSite> = mutableListOf(

            WebSite(
                nombre = "Android Developers",
                url = "https://developer.android.com",
                descripcion = "Web oficial de Google para desarrolladores Android: documentación, " +
                        "guías, referencia de la API, codelabs y cursos gratuitos.",
                contacto = "https://support.google.com/googleplay/android-developer?hl=es-419#topic=3450769",
                foto = R.drawable.logo_android_developers
            ),
            WebSite(
                nombre = "Kotlin Programming Language",
                url = "https://kotlinlang.org/",
                descripcion = "Kotlin is a concise and multiplatform programming language by JetBrains",
                contacto = "sales@jetbrains.com",
                foto = R.drawable.logo_kotlinlang
            ),
            WebSite(
                nombre = "Programación by AristiDevs",
                url = "https://www.youtube.com/@AristiDevs",
                descripcion = "Canal de YouTube en español con tutoriales y cursos de programación " +
                        "Android con Kotlin, desde lo básico hasta Jetpack Compose.",
                contacto = "instagram.com/aristidevs/?hl=es",
                foto = R.drawable.logo_aristidevs
            ),
            WebSite(
                nombre = "Roadmap.sh · Android",
                url = "https://roadmap.sh/android",
                descripcion = "Hoja de ruta interactiva con los conocimientos necesarios para " +
                        "convertirse en desarrollador Android, ordenados paso a paso.",
                contacto = "kamran@roadmap.sh",
                foto = R.drawable.logo_roadmap
            ),
            WebSite(
                nombre = "Jetpack Compose · Curso básico",
                url = "https://developer.android.com/courses/jetpack-compose/course?hl=es-419",
                descripcion = "Aprende a usar Jetpack Compose para compilar IU nativas de Android.",
                contacto = "https://support.google.com/googleplay/android-developer?hl=es-419#topic=3450769",
                foto = R.drawable.logo_jetpack_compose
            )
        )
    }
}