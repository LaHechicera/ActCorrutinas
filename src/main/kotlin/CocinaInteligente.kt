import kotlinx.coroutines.*;

fun main() = runBlocking {

    CoroutineScope(Dispatchers.Default).launch {
        launch {
            delay(2000L)
            println("Arroz listo")
        }
        launch {
            delay(1500L)
            println("Papas listas")
        }
        launch {
            delay(1000L)
            println("Jugo listo")
        }
    }

    println("Iniciando cocina inteligente...")
    println("Preparando la mesa...")

    //Le damos tiempo para que realice las otras rutinas
    delay(3000L)
    println("Cocina completa.")

}