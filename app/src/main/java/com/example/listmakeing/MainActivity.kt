package com.example.listmakeing

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var editText: EditText
    private lateinit var btnAdd: Button
    private lateinit var adapter: ArrayAdapter<String>
    private lateinit var users: MutableList<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        listView = findViewById(R.id.simpleListView)
        editText = findViewById(R.id.editText)
        btnAdd = findViewById(R.id.btnAdd)

        // Create mutable list
        users = mutableListOf(
            "Python",
            "Java",
            "C++",
            "PHP",
            "Kotlin"
        )

        // Create adapter
        adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            users
        )

        listView.adapter = adapter

        // Add new item
        btnAdd.setOnClickListener {
            val newItem = editText.text.toString().trim()

            if (newItem.isNotEmpty()) {
                users.add(newItem)
                adapter.notifyDataSetChanged()
                editText.text.clear()
                Toast.makeText(this, "Item Added", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please enter something", Toast.LENGTH_SHORT).show()
            }
        }

        // Delete item on normal click
        listView.setOnItemClickListener { _, _, position, _ ->
            val removedItem = users[position]
            users.removeAt(position)
            adapter.notifyDataSetChanged()
            Toast.makeText(this, "$removedItem Deleted", Toast.LENGTH_SHORT).show()
        }

        // Long click just shows item name
        listView.setOnItemLongClickListener { _, _, position, _ ->
            Toast.makeText(this, "Selected: ${users[position]}", Toast.LENGTH_SHORT).show()
            true
        }
    }
}
