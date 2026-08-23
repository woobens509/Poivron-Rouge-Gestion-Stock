package com.example.gestionstockpoivronrouge

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class StockAdapter(
    private val ctx: Context,
    private val resource: Int,
    private val values: List<StockItem>
) : ArrayAdapter<StockItem>(ctx, resource, values) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val item = values[position]
        val itemView = LayoutInflater.from(ctx).inflate(resource, parent, false)
        val idView = itemView.findViewById<TextView>(R.id.idStock)
        val detailsView = itemView.findViewById<TextView>(R.id.detailsStock)

        idView.text = "#${item.id}"
        detailsView.text = item.fields.entries.joinToString("\n") { (label, value) -> "$label : $value" }

        return itemView
    }
}
