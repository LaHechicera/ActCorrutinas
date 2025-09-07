import kotlinx.coroutines.*;

fun main(){

    println("Iniciando cocina inteligente...")

    //Ejecucion de 3 tareas en paralelo con delay
    GlobalScope.launch {
        delay(2000L)
        println("Arroz listo")
    }
    GlobalScope.launch {
        delay(1500L)
        println("Papas listas")
    }
    GlobalScope.launch {
        delay(1000L)
        println("Jugo listo")
    }

    println("Preparando la mesa...")

    //Le doy tiempo para que se ejecuten las otras acciones
    Thread.sleep(3000L)
    println("Cocina completa")
}