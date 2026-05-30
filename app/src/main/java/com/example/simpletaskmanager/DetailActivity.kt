package com.example.simpletaskmanager

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.simpletaskmanager.databinding.ActivityDetailBinding
class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val task = intent.getSerializableExtra("EXTRA_TASK") as? Task

        if (task != null) {
            binding.etDetailTitle.setText(task.title)
            binding.etDetailDesc.setText(task.description)
        }

        binding.btnSaveChanges.setOnClickListener {
            val updatedTitle = binding.etDetailTitle.text.toString().trim()
            val updatedDesc = binding.etDetailDesc.text.toString().trim()

            if (updatedTitle.isNotEmpty() && task != null) {
                val resultIntent = Intent().apply {
                    putExtra("TASK_ID", task.id)
                    putExtra("UPDATED_TITLE", updatedTitle)
                    putExtra("UPDATED_DESC", updatedDesc)
                }
                setResult(RESULT_OK, resultIntent)
                finish()
            } else {
                Toast.makeText(this, "Назва не може бути пустою", Toast.LENGTH_SHORT).show()
            }
        }
    }
}