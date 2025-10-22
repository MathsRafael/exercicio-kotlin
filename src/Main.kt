import kotlin.math.sqrt

// QUESTÃO 1

fun <T> last(lista: List<T>): T = lista[lista.size - 1]

// QUESTÃO 2

fun <T> penultimo(lista: List<T>): T = lista[lista.size - 2]

// QUESTÃO 3

fun <T> isPalindrome(lista: List<T>): Boolean = lista == lista.reversed()

// QUESTÃO 4

fun encode(lista: List<Char>): List<Pair<Int, Char>> {
    val resultado = mutableListOf<Pair<Int, Char>>()
    var count = 1
    for (i in 1 until lista.size) {
        if (lista[i] == lista[i - 1]) {
            count++
        } else {
            resultado.add(Pair(count, lista[i - 1]))
            count = 1
        }
    }
    resultado.add(Pair(count, lista.last()))
    return resultado
}

// QUESTÃO 5

fun decode(lista: List<Pair<Int, Char>>): List<Char> {
    val resultado = mutableListOf<Char>()
    for ((count, char) in lista) {
        repeat(count) { resultado.add(char) }
    }
    return resultado
}

// QUESTÃO 6

fun Int.isPrime(): Boolean {
    if (this < 2) return false
    if (this == 2) return true
    if (this % 2 == 0) return false
    val limit = sqrt(this.toDouble()).toInt()
    for (i in 3..limit step 2) {
        if (this % i == 0) return false
    }
    return true
}

// QUESTÃO 7

fun gcd(a: Int, b: Int): Int = if (b == 0) a else gcd(b, a % b)

// QUESTÃO 8

fun listPrimesInRange(range: IntRange): List<Int> = range.filter { it.isPrime() }

// Estrutura base da árvore
interface Tree<out T>

data class Node<out T>(
    val value: T,
    val left: Tree<T> = End,
    val right: Tree<T> = End
) : Tree<T> {
    override fun toString(): String {
        val children = if (left == End && right == End) "" else " $left $right"
        return "T($value$children)"
    }
}

val End = object : Tree<Nothing> {
    override fun toString() = "."
}

// QUESTÃO 9

fun <T : Comparable<T>> Tree<T>.add(value: T): Tree<T> =
    when (this) {
        End -> Node(value)
        is Node -> when {
            value < this.value -> Node(this.value, left.add(value), right)
            value > this.value -> Node(this.value, left, right.add(value))
            else -> this
        }
        else -> Node(value)
    }

// QUESTÃO 10

fun <T> Tree<T>.leafCount(): Int =
    when (this) {
        End -> 0
        is Node -> if (left == End && right == End) 1 else left.leafCount() + right.leafCount()
        else -> 0
    }

// QUESTÃO 11

fun <T> Tree<T>.leafValues(): List<T> =
    when (this) {
        End -> emptyList()
        is Node -> if (left == End && right == End)
            listOf(value)
        else
            left.leafValues() + right.leafValues()
        else -> emptyList()
    }

// QUESTÃO 12
fun <T> Tree<T>.convertToString(): String =
    when (this) {
        End -> ""
        is Node -> {
            val leftStr = left.convertToString()
            val rightStr = right.convertToString()
            if (left == End && right == End) "$value"
            else "$value(${leftStr}${if (leftStr.isNotEmpty() && rightStr.isNotEmpty()) "," else ""}${rightStr})"
        }
        else -> ""
    }

// QUESTÃO 13
fun String.convertToTree(): Tree<Char> {
    fun parse(index: Int): Pair<Tree<Char>, Int> {
        val value = this[index]
        var i = index + 1
        if (i < length && this[i] == '(') {
            i++
            val (left, next1) = parse(i)
            i = next1
            var right: Tree<Char> = End
            if (this[i] == ',') {
                val (r, next2) = parse(i + 1)
                right = r
                i = next2
            }
            if (this[i] == ')') i++
            return Pair(Node(value, left, right), i)
        }
        return Pair(Node(value), i)
    }
    return parse(0).first
}
