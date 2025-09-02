package com.example.recycleview

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.recycleview.adaptors.Adaptors
import com.example.recycleview.modals.ExampleItems

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView

    private lateinit var adaptor: Adaptors
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val exampleList = generateList(50)
        adaptor = Adaptors(this, exampleList)
        recyclerView = findViewById(R.id.recycler_view)
        recyclerView.addItemDecoration(
            DividerItemDecoration(this, DividerItemDecoration.VERTICAL)
        )
        recyclerView.setHasFixedSize(true)
        recyclerView.adapter = adaptor
        recyclerView.layoutManager = LinearLayoutManager(this)

    }

    private fun generateList(size: Int) : MutableList<ExampleItems>
    {
        val list = mutableListOf<ExampleItems>()
        for (i in 0 until size)
            list.add(ExampleItems("Item $i", "description $i"))
        return list
    }
}