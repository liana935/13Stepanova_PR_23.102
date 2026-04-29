package com.example.racegame

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout

class MainActivity : AppCompatActivity() {

    private lateinit var startButton: Button
    private lateinit var car1Button: Button
    private lateinit var car2Button: Button
    private lateinit var car1: ImageView
    private lateinit var car2: ImageView
    private lateinit var resultText: TextView

    private var isStarted = false
    private var isFinished = false

    // Счётчики движения машин
    private var car1Progress = 0
    private var car2Progress = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        startButton = findViewById(R.id.startButton)
        car1Button = findViewById(R.id.car1Button)
        car2Button = findViewById(R.id.car2Button)
        car1 = findViewById(R.id.car1)
        car2 = findViewById(R.id.car2)
        resultText = findViewById(R.id.resultText)

        startButton.setOnClickListener {
            startButtonClicked()
        }

        car1Button.setOnClickListener {
            moveCar(car1, "Игрок 1") { car1Progress++ }
        }

        car2Button.setOnClickListener {
            moveCar(car2, "Игрок 2") { car2Progress++ }
        }
    }

    private fun startButtonClicked() {
        if (!isFinished) {
            if (!isStarted) {
                isStarted = true
                startButton.text = "ПАУЗА"
                startButton.backgroundTintList = getColorStateList(android.R.color.holo_orange_dark)
                resultText.text = "Гонка идёт!"
            } else {
                isStarted = false
                startButton.text = "СТАРТ"
                startButton.backgroundTintList = getColorStateList(android.R.color.holo_green_dark)
                resultText.text = "Пауза"
            }
        } else {
            restartGame()
        }
    }

    private fun moveCar(car: ImageView, playerName: String, incrementProgress: () -> Unit) {
        if (!isStarted || isFinished) return

        incrementProgress()

        // Двигаем машину
        val params = car.layoutParams as ConstraintLayout.LayoutParams
        params.marginStart = 16 + (car1Progress * 10)
        car.layoutParams = params

        // Проверяем победу
        if (params.marginStart >= 600) {
            isFinished = true
            isStarted = false
            resultText.text = "$playerName ПОБЕДИЛ!"
            startButton.text = "РЕСТАРТ"
            startButton.backgroundTintList = getColorStateList(android.R.color.holo_red_dark)
        }
    }

    private fun restartGame() {
        car1Progress = 0
        car2Progress = 0

        val params1 = car1.layoutParams as ConstraintLayout.LayoutParams
        params1.marginStart = 16
        car1.layoutParams = params1

        val params2 = car2.layoutParams as ConstraintLayout.LayoutParams
        params2.marginStart = 16
        car2.layoutParams = params2

        isStarted = false
        isFinished = false

        startButton.text = "СТАРТ"
        startButton.backgroundTintList = getColorStateList(android.R.color.holo_green_dark)
        resultText.text = "Гонка начинается!"
    }
}