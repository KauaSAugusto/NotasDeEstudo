package com.example.notasdeestudo

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MyAdapter(
    private val activity: Activity,
    private val values: MutableList<String>
) : ArrayAdapter<String>(activity, R.layout.list_item, values) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: View = convertView ?: LayoutInflater.from(activity)
            .inflate(R.layout.list_item, parent, false)


        val textView = view.findViewById<TextView>(R.id.textView)

        val openButton = view.findViewById<Button>(R.id.button)

        val deleteButton = view.findViewById<Button>(R.id.delete_button)


        val itemText = values[position]
        textView.text = itemText

        openButton.setOnClickListener {
            val intent = Intent(activity, DetailActivity::class.java)
            intent.putExtra("ITEM", itemText)
            activity.startActivity(intent) // AGORA USANDO A ACTIVITY CORRETA
        }


        deleteButton.setOnClickListener {
            Toast.makeText(activity, "Item removido: $itemText", Toast.LENGTH_SHORT).show()
            values.removeAt(position)
            notifyDataSetChanged()
        }


        return view
    }
}