package com.example.extensionespmd

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.extensionespmd.ui.theme.ExtensionesPMDTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ariketa6()

        }
    }
}

fun Ariketa1() {
    data class Produktua (
        val izena: String,
        val prezioa: Double,
        val stocka: Int)


    val produktuak = listOf(
        Produktua ("Mugikorra", 20.2, 5),
        Produktua ("Ordenagailua", 50.5, 20)
    )


    val emaitza = produktuak
        .filter { it.prezioa > 20 } //20 €-tik gorako prezioa duten produktuak iragazi
        .map {"${it.izena} - ${it.prezioa}" } // Produktu bakoitza bihurtu "izena — prezioa" kate bihurtuz


    emaitza.run {
        println("Elementu kopurua: $size") // run erabili lortutako elementu kopurua inprimatzeko.


    }
    emaitza.firstOrNull()?.let {
        println("Lehenengo elementua: $it") // let erabili lehenengo elementua existitzen bada erakusteko
    }


}
fun Ariketa2() {
    val testua = "   kaixo  mundua   "
    println(testua.sanitize())
}




// Ariketa2
fun String.sanitize(): String {
    return this.trim()
        .split(" ")
        .filter { it.isNotEmpty() }
        .joinToString { " " }
        .apply { replaceFirstChar { it.uppercase() } }
        .also {
            println("Espazioak garbituta: $it")
        }
}


// Ariketa3
data class ConfigServer(
    var host: String = "",
    var portua: Int = 0,
    var martxan: Boolean = false
)


fun Ariketa3(){
    val zerbitzariak = listOf(
        ConfigServer ("server", 8080, false),
        ConfigServer ("localhost", 333, true),
        ConfigServer ("192.168.0.22", 555, false)
    )


    val mezuak = zerbitzariak.map {
        "Zerbitzariak ${it.host}:${it.portua} (${if(it.martxan) "aktibo" else "inaktibo"})"


    }




}

    fun Ariketa4() {

        fun List<Int>.prozesatu(operazioa: (Int) -> Int): List<Int> {
            return this.map { elemento ->
                operazioa(elemento)
            }
        }

        val zenbakiak = listOf(2, 3, 4, 5)

        val emaitza = zenbakiak.prozesatu { it * 2 }

        println(emaitza)
    }

data class Autoa(
    var marka: String = "",
    var modeloa: String = "",
    var abiadura: Int = 0
)

fun Ariketa5() {

    // 1. Crear la instancia con apply
    val autoa = Autoa().apply {
        marka = "BMW"
        modeloa = "Serie 3"
        abiadura = 80
    }

    // 2. Si la velocidad es menor que 100, aumentarla con run
    autoa.run {
        if (abiadura < 100) {
            abiadura += 30
        }
    }

    // 3. Imprimir el estado final con also
    autoa.also {
        println("Marka: ${it.marka}")
        println("Modeloa: ${it.modeloa}")
        println("Abiadura: ${it.abiadura}")
    }
}

fun Ariketa6(){
    val zenbakiak = listOf(1,2, 3, 4,5,6,7,8,9,10)
    zenbakiak.forEach { n->
        n.takeIf { n % 2 == 0 }?.let {
            println("${n}: Bai da bikoiti")
        }
        n.takeUnless { n % 2 == 0 }?.let {
            println("${n}: Ez da bikoiti")
        }
    }
}
