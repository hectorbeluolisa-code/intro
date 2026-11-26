package com.niitlab.intro

abstract class Vehicle {
    abstract fun startEngine()

    fun fuelUp(){
        println("Fuel up in progress")
    }

    fun stopEngine(){
        println("Stop Engine")
    }
}