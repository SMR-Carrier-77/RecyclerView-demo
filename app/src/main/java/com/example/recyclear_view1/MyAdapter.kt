package com.example.recyclear_view1

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat.startActivity
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.recyclear_view1.databinding.RecycleItemBinding

class Myadapter(var context: Context , val names: List<Contact>): RecyclerView.Adapter<Myadapter.myViewHolder>(){

    class myViewHolder( var binding: RecycleItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): myViewHolder {
        val binding= RecycleItemBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return myViewHolder(binding)
    }

    override fun onBindViewHolder(holder: myViewHolder, position: Int) {

        holder.binding.apply {

            names[position].let {
                this.tvName.text = it.name
                this.tvNumber.text = it.number

                // image load start
                if (!it.image.isNullOrEmpty()){
                    this.myImageView.load(it.image)
                }else{
                    this.myImageView.visibility = View.GONE
                    this.initialText.visibility = View.VISIBLE
                    this.initialText.text = it.name.first().uppercase()
                }
                // image load end

                this.btnCall.setOnClickListener {

                    var dialIntent = Intent(Intent.ACTION_DIAL)
                    dialIntent.data= Uri.parse("tel:"+names[position].number)
                    context.startActivity(dialIntent)

                }
            }

        }

    }

    override fun getItemCount(): Int {
        return names.size
    }

}



