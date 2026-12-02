package one

import java.nio.file.Paths
import kotlin.io.path.Path

fun main() {
    val numbers = Path(Paths.get("").toAbsolutePath().toString() + "/src/one/input.txt")
        .toFile()
        .readLines()
        .map { it.toInt() }

    val numbersCount: MutableMap<Int, Int> = mutableMapOf()

    numbers.forEach {
        numbersCount[it] = numbersCount[it]?.plus(1) ?: 0
    }

    val sorted = numbersCount
        .toList()
        .sortedBy { (_, v) -> v }
        .reversed()

    println(sorted)
    println(">>><<<")

    val partOneResult =
        sorted.get(0).first * sorted.get(1).first * sorted.get(2).first

    println(partOneResult)

    val partTwoResult =
        sorted.get(sorted.size - 1).first * sorted.get(sorted.size - 2).first * sorted.get(sorted.size - 3).first

    println(partTwoResult)
}