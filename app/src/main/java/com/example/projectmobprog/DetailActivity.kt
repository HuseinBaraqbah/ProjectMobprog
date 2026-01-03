package com.example.projectmobprog

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.projectmobprog.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvMyName.text = "Nama: Husein Baraqbah"
        binding.tvMyNim.text  = "NIM: 2702398812"

        val name = intent.getStringExtra("EXTRA_NAME")
        val email = intent.getStringExtra("EXTRA_EMAIL")
        val body = intent.getStringExtra("EXTRA_BODY")

        binding.tvDetailName.text = name
        binding.tvDetailEmail.text = email
        binding.tvDetailBody.text = body
    }
}