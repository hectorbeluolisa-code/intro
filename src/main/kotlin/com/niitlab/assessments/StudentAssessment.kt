package com.niitlab.assessments

fun main() {
    val studentName = readString("Enter student's name: ")
    val javaScore = readScore("Enter Java score: ")
    val pythonScore = readScore("Enter Python score: ")
    val htmlScore = readScore("Enter HTML score: ")

    val average = calculateAverage(javaScore, pythonScore, htmlScore)
    val grade = determineGrade(average)

    println("\n--- Student Report ---")
    println("Student: $studentName")
    println("Average: ${"%.2f".format(average)}")
    println("Grade: $grade")
}

fun readString(prompt: String): String {
    print(prompt)
    return readlnOrNull()?.takeIf { it.isNotBlank() } ?: "Unknown"
}

fun readScore(prompt: String): Int {
    while (true) {
        print(prompt)
        val input = readlnOrNull()?.toIntOrNull()
        if (input != null && input in 0..100) {
            return input
        }
        println("Invalid input. Please enter a whole number between 0 and 100.")
    }
}

fun calculateAverage(vararg scores: Int): Double {
    return if (scores.isEmpty()) 0.0 else scores.average()
}

fun determineGrade(average: Double): String = when {
    average >= 90 -> "A"
    average >= 75 -> "B"
    average >= 50 -> "C"
    else -> "F"
}
