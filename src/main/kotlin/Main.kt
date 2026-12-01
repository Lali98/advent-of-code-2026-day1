package org.example

import java.io.File

fun main() {
    println("Run!")

    val numbers: MutableMap<Int, Int> = mutableMapOf()

    File("src/main/resources/input.txt").forEachLine { line ->
        run {
            val number: Int = line.toInt()

            numbers[number] = (numbers[number] ?: 0) + 1
        }
    }

    val leastCommonThree = numbers.toList().sortedBy { it.second }.take(3)

    var answer: Int = leastCommonThree[0].first

    for (i in 1 until leastCommonThree.size) {
        answer *= leastCommonThree[i].first
    }

    println(answer)
}