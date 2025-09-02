package com.example.recycleview.adaptors

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.recycleview.R
import com.example.recycleview.SecondActivity
import com.example.recycleview.modals.ExampleItems
import com.example.recycleview.utils.Constants
import org.w3c.dom.Text

@Suppress("DEPRECATION")
class Adaptors(val context: Context, val exampleList: MutableList<ExampleItems>) :
    RecyclerView.Adapter<Adaptors.ExampleViewHolder>() {


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ExampleViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.recycler_view_items, parent, false)
        return ExampleViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ExampleViewHolder,
        position: Int
    ) {
        val currentItem = exampleList[position]
        holder.title.text = currentItem.title
        holder.description.text = currentItem.description

    }

    override fun getItemCount(): Int {
        return exampleList.size
    }

    inner class ExampleViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val title: TextView = itemView.findViewById(R.id.text1)
        val description: TextView = itemView.findViewById(R.id.text2)


        init {
            itemView.setOnClickListener {
                val position = adapterPosition
                val items = exampleList[position]
                val intent = Intent(context, SecondActivity::class.java).also {
                    it.putExtra(Constants.Key_title, items.title)
                    it.putExtra(Constants.Key_description, items.description)
                    context.startActivity(it)
                }
            }
        }


    }
}

