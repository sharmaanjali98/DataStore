package com.example.flowtest


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.asLiveData
import androidx.lifecycle.lifecycleScope
import com.example.flowtest.databinding.ActivityDataStore2Binding
import kotlinx.coroutines.launch

class DataStoreActivity2 : AppCompatActivity() {

    private lateinit var binding: ActivityDataStore2Binding
    private lateinit var userManager: UserManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivityDataStore2Binding.inflate(layoutInflater)
        setContentView(binding.root)


        userManager = UserManager(this)


        binding.btnSave.setOnClickListener {
            saveData()
        }

        observeData()
    }

    private fun saveData() {

        val name = binding.etName.text.toString().trim()
        val ageText = binding.etAge.text.toString().trim()

        if (name.isEmpty()) {
            binding.etName.error = "Name cannot be empty"
            return
        }

        if (ageText.isEmpty()) {
            binding.etAge.error = "Age cannot be empty"
            return
        }

        val age = try {
            ageText.toInt()
        } catch (e: NumberFormatException) {
            binding.etAge.error = "Invalid age"
            return
        }

        lifecycleScope.launch {
            userManager.storeUser(age, name)
        }
    }

    private fun observeData() {

        userManager.userNameFlow.asLiveData().observe(this) {
            binding.tvName.text = "Name: $it"
        }

        userManager.userAgeFlow.asLiveData().observe(this) {
            binding.tvAge.text = "Age: $it"
        }
    }
}