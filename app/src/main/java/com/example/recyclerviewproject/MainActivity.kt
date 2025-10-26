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
    private lateinit var messengerAdapter: messengeradapter

    private lateinit var profilelist: List<profilemodel>
    private lateinit var messengerList: List<messengerlistmodel>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // প্রথমে ডাটা লোড করো
        loadprofile()
        loadmessenger()

        // তারপর adapter initialize করো
        profileAdapter = profileadapter(profilelist)
        messengerAdapter = messengeradapter(messengerList) // ✅ এটা আগেই করতে হবে!

        // এখন recyclerView-এ সেট করো
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(
                this@MainActivity,
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = profileAdapter
        }

        binding.recyclerviewtwo.apply {
            layoutManager = LinearLayoutManager(
                this@MainActivity,
                LinearLayoutManager.VERTICAL,
                false
            )
            adapter = messengerAdapter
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
            profilemodel("Md Hasib", R.drawable.hasibgg)
        )
    }

    private fun loadmessenger() {
        messengerList = listOf(
            messengerlistmodel("Md Hasib", "Android Developer", R.drawable.hasibgg),
            messengerlistmodel("Md Hasib", "Android Developer", R.drawable.hasibgg),
            messengerlistmodel("Md Hasib", "Android Developer", R.drawable.hasibgg),
            messengerlistmodel("Md Hasib", "Android Developer", R.drawable.hasibgg),
            messengerlistmodel("Md Hasib", "Android Developer", R.drawable.hasibgg),
            messengerlistmodel("Md Hasib", "Android Developer", R.drawable.hasibgg)
        )
    }
}
