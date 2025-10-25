package com.example.recyclerviewproject

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.recyclerviewproject.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var profileAdapter: profileadapter
    private lateinit var  profilelist: List<profilemodel>




    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadprofile()

        profileAdapter = profileadapter(profilelist)

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity , LinearLayoutManager.HORIZONTAL , false)
            adapter = profileAdapter
        }

    }
    private fun loadprofile() {
        profilelist = listOf(
            profilemodel("Md Hasib", R.drawable.hasibgg),
            profilemodel("Md Hasib", R.drawable.hasibgg),
            profilemodel("Md Hasib", R.drawable.hasibgg),
            profilemodel("Md Hasib", R.drawable.hasibgg),
            profilemodel("Md Hasib", R.drawable.hasibgg),
            profilemodel("Md Hasib", R.drawable.hasibgg),
            profilemodel("Md Hasib", R.drawable.hasibgg),
            profilemodel("Md Hasib", R.drawable.hasibgg),
            profilemodel("Md Hasib", R.drawable.hasibgg),




        )


    }
}