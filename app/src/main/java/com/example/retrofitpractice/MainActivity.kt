package com.example.retrofitpractice

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.retrofitpractice.Retrofit.ApiClient
import com.example.retrofitpractice.Retrofit.User
import com.example.retrofitpractice.Retrofit.UserAdapter
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var rvUsers: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvUsers = findViewById(R.id.rvUsers)
        rvUsers.layoutManager = LinearLayoutManager(this)

        // Fetch users
        ApiClient.apiService.getUsers().enqueue(object : Callback<List<User>> {
            override fun onResponse(call: Call<List<User>>, response: Response<List<User>>) {
                // Set adapter with the list
                rvUsers.adapter = UserAdapter(response.body() ?: emptyList())
            }

            override fun onFailure(call: Call<List<User>>, t: Throwable) {
                // Do nothing
            }
        })
    }
}
