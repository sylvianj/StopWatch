package com.example.stopwatch

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.stopwatch.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {
    //set up binding
    private lateinit var binding: ActivityMainBinding

    //used to start and stop the stopwatch
    //tracks tim er is current running or not
    private var isRunning = false

    //number of seconds gone in the timer
    private var timeSeconds = 0.0
    //handler to run the timer on specific thread
    //thread runs independently on main ui


    private val handler = Handler(Looper.getMainLooper())

    //runnable is an interface
    private val runnable = object : Runnable {
        override fun run() {
            timeSeconds++
            val hours = (timeSeconds / 3600).toInt()
            val minutes = ((timeSeconds % 3600) / 60).toInt()
            val seconds = (timeSeconds % 60).toInt()
            //calculate time that is gone
            //to integer values shown
            val Time = String.format("%02d:%02d:%02d", hours, minutes, seconds)
            binding.timerText.text = Time
            ///runnnable again in 1 second
            handler.postDelayed(this, 1000)
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Inflate binding first
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        //call all the methods
        binding.startButton.setOnClickListener { startTimer() }
        binding.stopButton.setOnClickListener { stopTimer() }
        binding.resetButton.setOnClickListener { resetTimer() }



    }

    //create start timer method
    private fun startTimer() {
        //check if timer is running
        //initially force
        if (!isRunning) {
            //start time and increment after every one second
            handler.postDelayed(runnable, 1000)
            //timer is running
            isRunning = true
            //disable start button so thet when user clicks it again doesnt affect

            binding.startButton.isEnabled = false
            //once clicked the both can be used
            binding.stopButton.isEnabled = true
            binding.resetButton.isEnabled = true

        }
    }

    private fun stopTimer() {
        //check if timer is running
        if (isRunning) {
            //stop time)
            handler.removeCallbacks(runnable)
            //timer is not running
            isRunning = false
            //disable stop button so thet when user clicks it again doesnt
            binding.stopButton.isEnabled = false
            //once clicked the both can be used
            binding.startButton.isEnabled = true
            //start button change text to resume
            binding.startButton.text = "Resume"

            binding.resetButton.isEnabled = true
        }
    }

    //user clicks on reset
    private fun resetTimer() {
        //check if timer is running and stop
        stopTimer()
        //reset time
        timeSeconds = 0.0
        //set time to 00
        binding.timerText.text = "00:00:00"

        binding.startButton.isEnabled = true
        binding.resetButton.isEnabled = false
        //back to original
        binding.startButton.text = "Start"

    }
}
