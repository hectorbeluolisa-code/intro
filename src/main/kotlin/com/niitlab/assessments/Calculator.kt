package com.niitlab.assessments

class Calculator(val num1: Double, val num2: Double, val operator: Char) {

    init {
        require (num1 > 0.0 || num2 > 0.0) {
            "⚠️ Warning: Negative number entered. Please use positive numbers."
        }
    }

    var total: Double = 0.0
        private set

    private fun add() = num1 + num2
    private fun subtract() = num1 - num2
    private fun multiply() = num1 * num2
    private fun divide(): Double {
        require (num2!= 0.0){"Cannot divide by zero"}
        return num1 / num2
    }

    fun calculate() {
        if (operator == '=') {
            val isEqual = num1 == num2
            println(if (isEqual) "The values are equal" else "The values are not equal")
            return
        }

        total = when (operator) {
            '+' -> add()
            '-' -> subtract()
            '*' -> multiply()
            '/' -> divide()
            else -> throw IllegalArgumentException("Invalid operator ($operator)")
        }

        val label = when (operator) {
            '+' -> "sum"
            '-' -> "difference"
            '*' -> "product"
            '/' -> "quotient"
            else -> "result"
        }
        println("The $label of $num1 and $num2 is $total")
    }
}
