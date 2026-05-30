package com.example.simpletaskmanager

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.simpletaskmanager.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: TaskViewModel by viewModels()
    private lateinit var taskAdapter: TaskAdapter

    private val detailActivityLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val data = result.data
            val id = data?.getLongExtra("TASK_ID", -1L) ?: -1L
            val title = data?.getStringExtra("UPDATED_TITLE").orEmpty()
            val desc = data?.getStringExtra("UPDATED_DESC").orEmpty()

            if (id != -1L) {
                viewModel.editTask(id, title, desc)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()

        binding.btnAddTask.setOnClickListener {
            val title = binding.etTaskTitle.text.toString().trim()
            val desc = binding.etTaskDesc.text.toString().trim()

            if (title.isNotEmpty()) {
                viewModel.addTask(title, desc)
                binding.etTaskTitle.text.clear()
                binding.etTaskDesc.text.clear()
            } else {
                Toast.makeText(this, "Будь ласка, введіть назву", Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.tasks.observe(this) { updatedList ->
            taskAdapter.submitList(updatedList)
        }
    }

    private fun setupRecyclerView() {
        taskAdapter = TaskAdapter(
            onTaskChecked = { task, isChecked ->
                viewModel.updateTaskStatus(task.id, isChecked)
            },
            onTaskDeleted = { task ->
                viewModel.deleteTask(task.id)
            },
            onTaskClicked = { task ->
                val intent = Intent(this, DetailActivity::class.java)
                intent.putExtra("EXTRA_TASK", task)
                detailActivityLauncher.launch(intent)
            }
        )

        binding.rvTasks.apply {
            adapter = taskAdapter
            layoutManager = LinearLayoutManager(this@MainActivity)
        }
    }
}