package com.example.projectmobprog

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projectmobprog.databinding.ActivityMainBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvComments.layoutManager = LinearLayoutManager(this)

        getDataFromApi()
    }

    private fun getDataFromApi() {
        RetrofitClient.instance.getComments().enqueue(object : Callback<List<CommentResponse>> {

            override fun onResponse(call: Call<List<CommentResponse>>, response: Response<List<CommentResponse>>) {
                if (response.isSuccessful) {
                    val listData = response.body() ?: emptyList()

                    val adapter = CommentAdapter(listData) { item ->
                        val intent = Intent(this@MainActivity, DetailActivity::class.java)
                        intent.putExtra("EXTRA_NAME", item.name)
                        intent.putExtra("EXTRA_EMAIL", item.email)
                        intent.putExtra("EXTRA_BODY", item.body)
                        startActivity(intent)
                    }
                    binding.rvComments.adapter = adapter
                }
            }

            override fun onFailure(call: Call<List<CommentResponse>>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}