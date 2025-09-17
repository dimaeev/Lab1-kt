fun main() {
    while (true) {
        println("\nВыберите задание (1-10) или 0 для выхода:")
        when (readln().toInt()) {
            0 -> {
                println("Выход из программы.")
                break
            }
            1 -> task1()
            2 -> task2()
            3 -> task3()
            4 -> task4()
            5 -> task5()
            6 -> task6()
            7 -> task7()
            8 -> task8()
            9 -> task9()
            10 -> task10()
            else -> println("Такого задания нет")
        }
    }
}

fun task1() {
    println("---Задание 1---")
    print("Введите целое положительное число: ")
    val userInput = readln()

    val firstDigit = userInput.first().digitToInt()
    val lastDigit = userInput.last().digitToInt()

    val result = firstDigit + lastDigit
    println("Сумма первой и последней цифры: $result")
}

fun task2() {
    println("---Задание 2---")
    println("Введите числа по одному, 0 — завершить ввод.")

    var sum = 0
    var count = 0

    while (true) {
        val number = readln().toInt()
        if (number == 0) break
        sum += number
        count++
    }

    if (count > 0) {
        val average = sum.toDouble() / count
        println("Количество: $count, Сумма: $sum, Среднее: $average")
    } else {
        println("Вы ничего не ввели.")
    }
}

fun task3() {
    println("---Задание 3---")
    val secret = (0..10).random()

    println("Загадано число от 0 до 10. Угадать.")

    while (true) {
        val guess = readln().toInt()
        when {
            guess > secret -> println("Много")
            guess < secret -> println("Мало")
            else -> {
                println("Угадал! Это было $secret")
                break
            }
        }
    }
}

fun task4() {
    println("---Задание 4---")
    print("Введите количество простых чисел: ")
    val n = readln().toInt()

    var count = 0
    var number = 2

    while (count < n) {
        if (isPrime(number)) {
            count++
            println("$count-ое число: $number")
        }
        number++
    }
}

fun isPrime(num: Int): Boolean {
    if (num < 2) return false
    for (i in 2..kotlin.math.sqrt(num.toDouble()).toInt()) {
        if (num % i == 0) return false
    }
    return true
}

fun task5() {
    println("---Задание 5---")
    val array = intArrayOf(1, 3, 2, 5, 4, 6, 3, 2)
    println("Массив: ${array.joinToString()}")

    // Способ 1: цикл for
    println("Цикл for:")
    for (i in 1 until array.size - 1) {
        if (array[i] > array[i - 1] && array[i] > array[i + 1]) {
            println("Элемент ${array[i]} на позиции $i")
        }
    }

    // Способ 2: цикл while
    println("Цикл while:")
    var i = 1
    while (i < array.size - 1) {
        if (array[i] > array[i - 1] && array[i] > array[i + 1]) {
            println("Элемент ${array[i]} на позиции $i")
        }
        i++
    }

    // Способ 3: forEach с индексом
    println("forEach:")
    array.forEachIndexed { index, value ->
        if (index > 0 && index < array.size - 1 &&
            value > array[index - 1] && value > array[index + 1]) {
            println("Элемент $value на позиции $index")
        }
    }
}

fun task6() {
    println("---Задание 6---")
    val array = intArrayOf(2, 3, 4, 5, 1, 6)
    println("Массив: ${array.joinToString()}")

    // 1. Цикл for
    var productFor = 1
    var minFor = array[0]
    var maxFor = array[0]

    for (i in array.indices) {
        productFor *= array[i]
        if (array[i] < minFor) minFor = array[i]
        if (array[i] > maxFor) maxFor = array[i]
    }
    println("For: Произведение=$productFor, Min=$minFor, Max=$maxFor")

    // 2. Цикл while
    var productWhile = 1
    var minWhile = array[0]
    var maxWhile = array[0]
    var index = 0

    while (index < array.size) {
        productWhile *= array[index]
        if (array[index] < minWhile) minWhile = array[index]
        if (array[index] > maxWhile) maxWhile = array[index]
        index++
    }
    println("While: Произведение=$productWhile, Min=$minWhile, Max=$maxWhile")

    // 3. forEach
    var productForEach = 1
    var minForEach = array[0]
    var maxForEach = array[0]

    array.forEach {
        productForEach *= it
        if (it < minForEach) minForEach = it
        if (it > maxForEach) maxForEach = it
    }
    println("ForEach: Произведение=$productForEach, Min=$minForEach, Max=$maxForEach")

    // 4. reduce
    val productReduce = array.reduce { acc, value -> acc * value }
    println("Reduce: Произведение=$productReduce")

    // 5. min/max функции
    val min = array.min()
    val max = array.max()
    println("Min/Max: Min=$min, Max=$max")
}

fun task7() {
    println("---Задание 7---")
    println("Решение квадратного уравнения ax² + bx + c = 0")
    print("Введите a: ")
    val a = readln().toDouble()
    print("Введите b: ")
    val b = readln().toDouble()
    print("Введите c: ")
    val c = readln().toDouble()

    quadraticRoot(a, b, c)
}

fun sqr(n: Double): Double = n * n

fun discriminant(a: Double, b: Double, c: Double): Double = sqr(b) - 4 * a * c

fun rootsNumber(a: Double, b: Double, c: Double): Int {
    val d = discriminant(a, b, c)
    return when {
        d > 0 -> 2
        d == 0.0 -> 1
        else -> 0
    }
}

fun quadraticRoot(a: Double, b: Double, c: Double) {
    val d = discriminant(a, b, c)
    val rootsCount = rootsNumber(a, b, c)

    println("Дискриминант: $d")
    println("Количество корней: $rootsCount")

    when (rootsCount) {
        2 -> {
            val x1 = (-b + kotlin.math.sqrt(d)) / (2 * a)
            val x2 = (-b - kotlin.math.sqrt(d)) / (2 * a)
            println("Корни: x1 = $x1, x2 = $x2")
        }
        1 -> {
            val x = -b / (2 * a)
            println("Корень: x = $x")
        }
        else -> println("Действительных корней нет")
    }
}

fun task8() {
    println("---Задание 8---")
    val numbers = intArrayOf(1, -2, 3, -4, 5, 6, -7)
    val arrayProcessor = ArrayProcessor(numbers)

    println("Массив: ${numbers.joinToString()}")
    println("Сумма положительных: ${arrayProcessor.sumPositive()}")
    println("Произведение: ${arrayProcessor.product()}")
    println("Среднее арифметическое: ${arrayProcessor.average()}")
}

class ArrayProcessor(private val array: IntArray) {
    fun sumPositive(): Int {
        var sum = 0
        for (num in array) {
            if (num > 0) sum += num
        }
        return sum
    }

    fun product(): Int {
        var product = 1
        for (num in array) {
            product *= num
        }
        return product
    }

    fun average(): Double {
        if (array.isEmpty()) return 0.0
        return array.sum().toDouble() / array.size
    }
}

fun task9() {
    println("---Задание 9---")
    val v1 = Vector(1.0, 2.0, 3.0)
    val v2 = Vector(3.0, 2.0, 1.0)

    println("Вектор 1: $v1")
    println("Вектор 2: $v2")
    println("Длина v1: ${v1.length()}")
    println("Скалярное произведение (метод): ${v1.dotProduct(v2)}")
    println("Скалярное произведение (infix): ${v1 dot v2}")
    println("Скалярное произведение (оператор): ${v1 * v2}")
    println("Скалярное произведение (функция): ${dotProduct(v1, v2)}")
}

class Vector(val x: Double, val y: Double, val z: Double) {
    fun length(): Double = kotlin.math.sqrt(x * x + y * y + z * z)

    fun dotProduct(other: Vector): Double = x * other.x + y * other.y + z * other.z

    infix fun dot(other: Vector): Double = dotProduct(other)

    operator fun times(other: Vector): Double = dotProduct(other)

    override fun toString(): String = "($x, $y, $z)"
}

fun dotProduct(v1: Vector, v2: Vector): Double = v1.x * v2.x + v1.y * v2.y + v1.z * v2.z

fun task10() {
    println("---Задание 10---")

    val boat = Boat("Лодка", 20)
    val plane = Plane("Самолет", 800)
    val tank = Tank("Танк", 60)

    boat.start()
    boat.stop()

    plane.start()
    plane.stop()

    tank.start()
    tank.stop()
}

open class Vehicle(val name: String, var speed: Int) {
    open fun start() {
        println("$name начал движение со скоростью $speed км/ч")
    }

    open fun stop() {
        println("$name остановился")
    }
}

class Boat(name: String, speed: Int) : Vehicle(name, speed) {
    override fun start() {
        println("$name отплывает от берега со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name причалил к берегу")
    }
}

class Plane(name: String, speed: Int) : Vehicle(name, speed) {
    override fun start() {
        println("$name взлетает со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name приземлился")
    }
}

class Tank(name: String, speed: Int) : Vehicle(name, speed) {
    override fun start() {
        println("$name начинает движение по полю со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name остановился на поле боя")
    }
}