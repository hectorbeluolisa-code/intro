package com.niitlab.assessments

fun main(){
    val numbers= mutableListOf<Int>()

    while(numbers.size < 5){
        print("Enter number: ")
        val num= readlnOrNull()?.toIntOrNull()


        if(num != null){
            numbers.add(num)
        }else{
            println("Invalid input! Please enter a number.")
        }
    }

    val sum= numbers.sum()
    val average= numbers.average()

    println("Average of numbers: $average")
    println("Sum of numbers: $sum")
    println("List of numbers: $numbers")

}