//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

imprimirNombre()
    println("Cantidad de Elementos")
    var n = readLine()!!.toInt()
    fibonacci(n)

    println(factorial(n))

    val fibArray = fibonacciArray1(n)
    println("Fibonacci en array:")
    println(fibArray.joinToString(", "))

}

fun imprimirNombre(){
    println("Mi nombre es Ronal Vega")
    println("Procedimiento Basico")
}

//Declara Procedimiento que recibe un parametro
fun fibonacci(n: Int){
    var sem1: Int = 0
    var sem2: Int = 1
    var sem3: Int = 1
    for (i in 1..n){
        println("$sem1")
        sem1=sem2
        sem2=sem3
        sem3=sem1+sem2
    }
}

fun factorial(n: Int): Int {
    var fac = 1
    for (i in 2..n) {
        fac *= i
    }
    return fac
    println("Funcion con un parametro")
}

/*
fun fibonacciArray(n: Int): IntArray {
    var result: IntArray= IntArray(n)
    result[0] = 0
    result[1] = 1

    for (i in 2..n) {
        result[i]=result[i-1]+result[i-2]
    }
    return result
}
*/

fun fibonacciArray1(n: Int): IntArray {
    val result = IntArray(n)
    if (n > 0) result[0] = 0
    if (n > 1) result[1] = 1

    for (i in 2 until n) {  // 👈 cambio importante: hasta n-1
        result[i] = result[i - 1] + result[i - 2]
    }
    return result
}

