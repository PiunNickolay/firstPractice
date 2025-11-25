package ru.nickolay.tasksecond

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.nickolay.tasksecond.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val randomList: List<Any?> = listOf('a', 17.8, null, "rndList", RandomClass(), false, 20, 777L)

        binding.btn.setOnClickListener {
            val result = randomList.findnt()
            Log.d("FIND_INT", "Result: $result")
        }

    }
}