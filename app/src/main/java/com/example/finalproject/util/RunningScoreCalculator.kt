package com.example.finalproject.util

object RunningScoreCalculator {

    fun calculate(temperature: Double, precipitation: Double, windSpeed: Double): Int {
        var score = 100

        score -= when {
            temperature in 5.0..15.0 -> 0
            temperature in 0.0..5.0 || temperature in 15.0..20.0 -> 10
            temperature in -5.0..0.0 || temperature in 20.0..25.0 -> 25
            else -> 50
        }

        score -= when {
            precipitation <= 0.0 -> 0
            precipitation <= 1.0 -> 20
            else -> 40
        }

        score -= when {
            windSpeed <= 15.0 -> 0
            windSpeed <= 25.0 -> 10
            windSpeed <= 40.0 -> 25
            else -> 50
        }

        return score.coerceIn(0, 100)
    }
}
