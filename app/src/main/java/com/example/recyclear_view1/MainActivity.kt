package com.example.recyclear_view1

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclear_view1.databinding.ActivityMainBinding
import com.example.recyclear_view1.databinding.RecycleItemBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    lateinit var myadapter: Myadapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val names = listOf<Contact>(
            Contact("Shop Keeper" , "01627839333" , ""),
            Contact("Arman" , "01736482038" , "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTqDztr9VCk90qMMMJKOstI8UpnMfSmX21A3w&s"),
            Contact("Doctor" , "01917309823" , ""),
            Contact("Majana Khatun" , "01827463578" , "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ2HznkVXHIqhqdmjdoPuKBwcW9TH4rjnNF9w&s"),
            Contact("Car Dealer" , "01327891073" , ""),
            Contact("Shop Keeper" , "01627839333" , ""),
            Contact("Arman" , "01736482038" , "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTqDztr9VCk90qMMMJKOstI8UpnMfSmX21A3w&s"),
            Contact("Doctor" , "01917309823" , ""),
            Contact("Majana Khatun" , "01827463578" , "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ2HznkVXHIqhqdmjdoPuKBwcW9TH4rjnNF9w&s"),
            Contact("Car Dealer" , "01327891073" , ""),
            Contact("Shop Keeper" , "01627839333" , ""),
            Contact("Arman" , "01736482038" , "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTqDztr9VCk90qMMMJKOstI8UpnMfSmX21A3w&s"),
            Contact("Doctor" , "01917309823" , ""),
            Contact("Majana Khatun" , "01827463578" , "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ2HznkVXHIqhqdmjdoPuKBwcW9TH4rjnNF9w&s"),
            Contact("Car Dealer" , "01327891073" , ""),
            Contact("Shop Keeper" , "01627839333" , ""),
            Contact("Arman" , "01736482038" , "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTqDztr9VCk90qMMMJKOstI8UpnMfSmX21A3w&s"),
            Contact("Doctor" , "01917309823" , ""),
            Contact("Majana Khatun" , "01827463578" , "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ2HznkVXHIqhqdmjdoPuKBwcW9TH4rjnNF9w&s"),
            Contact("Car Dealer" , "01327891073" , ""),
            )
         myadapter= Myadapter(this,names)
        binding.recycleView.layoutManager = LinearLayoutManager(this)
        binding.recycleView.adapter = myadapter


    }

    //......................................................

}