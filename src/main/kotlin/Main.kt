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

    val topThree = numbers.toList().sortedByDescending { it.second }.take(3)

    var answer: Int = topThree[0].first

    for (i in 1 until topThree.size) {
        answer *= topThree[i].first
    }

    println(answer)
}