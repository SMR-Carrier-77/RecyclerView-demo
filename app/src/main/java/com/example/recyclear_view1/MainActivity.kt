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

        val names = listOf(
            "Aarav", "Aditi", "Arjun", "Ananya", "Aakash", "Aarohi", "Aman", "Anika", "Avni", "Aryan",
            "Bhavna", "Bharat", "Bina", "Bimal", "Bobby", "Brijesh", "Binaisha", "Bhoomi", "Bipin", "Bijoy",
            "Chandan", "Chitra", "Charu", "Chirag", "Chetan", "Chaitali", "Chandni", "Chanchal", "Chaitanya", "Chhaya",
            "Deepak", "Divya", "Dev", "Diksha", "Darshan", "Dinesh", "Dipti", "Dheeraj", "Devesh", "Durga",
            "Esha", "Ekta", "Eshan", "Eva", "Eshita", "Eklavya", "Ena", "Elina", "Eshaansh", "Eshanika",
            "Farhan", "Fatima", "Faiz", "Falguni", "Farida", "Firoz", "Falak", "Fathima", "Fazal", "Farha",
            "Gaurav", "Geeta", "Gopal", "Gayatri", "Gaurika", "Girish", "Gautam", "Gunjan", "Gargi", "Gita",
            "Harsh", "Heena", "Himanshu", "Harini", "Hriday", "Hema", "Hitesh", "Hiral", "Harpreet", "Hemant",
            "Isha", "Indra", "Ishan", "Ira", "Imran", "Ipsita", "Indrani", "Ishani", "Iqra", "Iliyas",
            "Jaya", "Jay", "Jatin", "Jasmine", "Juhi", "Jagdish", "Jiya", "Jitendra", "Jyoti", "Jhanvi"
        )
         myadapter= Myadapter(names)
        binding.recycleView.layoutManager = LinearLayoutManager(this)
        binding.recycleView.adapter = myadapter


    }

    //......................................................

    class Myadapter(private val name: List<String>): RecyclerView.Adapter<Myadapter.myViewHolder>(){



        override fun onCreateViewHolder(
            parent: ViewGroup,
            viewType: Int
        ): myViewHolder {
         val binding= RecycleItemBinding.inflate(LayoutInflater.from(parent.context),parent,false)
            return myViewHolder(binding)
        }

        override fun onBindViewHolder(
            holder: myViewHolder,
            position: Int
        ) {
           holder.binding.text1.text=name[position]
        }

        override fun getItemCount(): Int {
          return name.size
        }

        class myViewHolder( var binding: RecycleItemBinding) : RecyclerView.ViewHolder(binding.root) {

        }




    }







}