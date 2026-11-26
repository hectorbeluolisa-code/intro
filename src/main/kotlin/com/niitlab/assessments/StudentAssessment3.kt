package com.niitlab.assessments



fun main() {

    print("Enter number of products (1-100): ")

    var n = readlnOrNull()?.toIntOrNull() ?: 0

    while (n !in 1..100) {

        println("Invalid number! Enter a number between 1 and 100.")

        print("Enter number of products: ")

        n = readlnOrNull()?.toIntOrNull() ?: 0

    }

    val productNames = Array(n) { "" }

    val quantities = mutableListOf<Int>()

    val prices = mutableListOf<Double>()

    var totalInventoryValue = 0.0


    var highestValue = -1.0

    var lowestValue = Double.MAX_VALUE



    var highestProduct = ""

    var lowestProduct = ""



    for (i in 0 until n) {

        println("\nEnter details for Product ${i + 1}")

        print("Enter product name: ")

        var name = readlnOrNull()?.trim() ?: ""



        while (name.isEmpty()) {

            println("Product name cannot be empty!")

            print("Enter product name: ")

            name = readlnOrNull()?.trim() ?: ""

        }



        productNames[i] = name



        // Quantity validation

        print("Enter quantity (1-100000): ")

        var quantity = readlnOrNull()?.toIntOrNull() ?: 0



        while (quantity !in 1..100000) {

            println("Invalid quantity!")

            print("Enter quantity (1-100000): ")

            quantity = readlnOrNull()?.toIntOrNull() ?: 0

        }



        quantities.add(quantity)



        // Price validation

        print("Enter unit price: ")

        var price = readlnOrNull()?.toDoubleOrNull() ?: 0.0



        while (price !in 0.01..1000000000.0) {

            println("Invalid price!")

            print("Enter a valid price: ")

            price = readlnOrNull()?.toDoubleOrNull() ?: 0.0

        }



        prices.add(price)



    }



    // PROCESSING SECTION



    println("\n===== PRODUCT STOCK VALUES =====")



    for (i in 0 until n) {



        // Calculate stock value for each product

        val stockValue = quantities[i] * prices[i]



        println("${productNames[i]}: $stockValue")



        // Calculate total inventory value

        totalInventoryValue += stockValue



        // Find the highest value product

        if (stockValue > highestValue) {

            highestValue = stockValue

            highestProduct = productNames[i]

        }



        // Find the lowest value product

        if (stockValue < lowestValue) {

            lowestValue = stockValue

            lowestProduct = productNames[i]

        }

    }



    // FINAL REPORT



    println("\n========== INVENTORY REPORT ==========")



    println("Total Products: $n")



    println("Highest Value Product: $highestProduct = $highestValue")



    println("Lowest Value Product: $lowestProduct = $lowestValue")



    println("Total Inventory Value: $totalInventoryValue")



    println("======================================")

}

