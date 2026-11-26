package com.niitlab.intro

import kotlin.random.Random

class Car(val brand: String, var speed: Int) {
    var distance = 0

    fun drive() {
        val boost = Random.nextInt(5, 25)
        speed += boost
        distance += speed
        println("$brand is speeding at $speed km/h | Distance: $distance m")
    }
}