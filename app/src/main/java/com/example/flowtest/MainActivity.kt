package com.example.flowtest

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import com.example.flowtest.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val viewModel: CommentsViewModel by lazy {
        ViewModelProvider(this)[CommentsViewModel::class.java]
    }

    private val binding: ActivityMainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        binding.button.setOnClickListener {
            val id = binding.searchEditText.text.toString().trim()

            if (id.isEmpty() || id == "0") {
                Toast.makeText(this, "Id Can't be 0 or empty", Toast.LENGTH_SHORT).show()
            } else {

                viewModel.getNewComment(id.toInt())
            }
        }


        lifecycleScope.launch {
            viewModel.commentState.collect {
                when (it.status) {

                    Status.LOADING -> {
                        binding.progressBar.isVisible = true
                    }

                    Status.SUCCESS -> {
                        binding.progressBar.isVisible = false

                        it.data?.let { comment ->
                            binding.commentIdTextview.text = comment.id.toString()
                            binding.nameTextview.text = comment.name
                            binding.emailTextview.text = comment.email
                            binding.commentTextview.text = comment.comment
                        }
                    }
                    else -> {
                        binding.progressBar.isVisible = false
                        Toast.makeText(this@MainActivity, "${it.message}", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }
}