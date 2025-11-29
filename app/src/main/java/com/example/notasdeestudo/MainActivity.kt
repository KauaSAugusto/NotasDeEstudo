package com.example.notasdeestudo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {
    private var adapter: MyAdapter? = null
    private lateinit var items: ArrayList<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val listView = findViewById<ListView>(R.id.listView)
        val addNoteButton = findViewById<Button>(R.id.add_button)


        // Define a lista de itens
        items = ArrayList()


        // Adiciona uma nota prévia
        items.add("Olá, Bem-Vindo!")


        // Cria o adapter e o define pra listview
        adapter = MyAdapter(this@MainActivity, items)
        listView.adapter = adapter


        addNoteButton.setOnClickListener {
            val intent = Intent(
                this@MainActivity,
                AddNoteActivity::class.java
            )
            startActivityForResult(intent, REQUEST_CODE_ADD_NOTE)
        }
    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == REQUEST_CODE_ADD_NOTE && resultCode == RESULT_OK) {
            val newNote = data?.getStringExtra("NEW_NOTE")
            if (newNote != null) {
                items.add(newNote)
                adapter!!.notifyDataSetChanged()
            }
        }
    }

    companion object {
        const val REQUEST_CODE_ADD_NOTE: Int = 1
    }
}