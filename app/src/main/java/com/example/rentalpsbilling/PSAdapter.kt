package com.example.rentalpsbilling

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PSAdapter(
    private val listPS: List<PSData>,
    private val onDetailClick: (Int) -> Unit
) : RecyclerView.Adapter<PSAdapter.PSViewHolder>() {

    class PSViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvBilik: TextView = view.findViewById(R.id.tvBilik)
        val tvSeriPS: TextView = view.findViewById(R.id.tvSeriPS)
        val tvStatus: TextView = view.findViewById(R.id.tvStatus)
        val tvWaktu: TextView = view.findViewById(R.id.tvWaktu)
        val btnDetail: Button = view.findViewById(R.id.btnDetail)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PSViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_ps, parent, false)
        return PSViewHolder(view)
    }

    override fun onBindViewHolder(holder: PSViewHolder, position: Int) {
        val ps = listPS[position]

        holder.tvBilik.text = "Bilik ${ps.bilik}"
        holder.tvSeriPS.text = ps.seriPS
        holder.tvStatus.text = ps.status

        if (ps.status == "Sedang Berlangsung") {
            holder.tvStatus.setTextColor(Color.parseColor("#FF9800"))
            holder.tvWaktu.text = "Waktu: ${ps.getWaktuBermain()}"
        } else {
            holder.tvStatus.setTextColor(Color.parseColor("#4CAF50"))
            holder.tvWaktu.text = "Waktu: -"
        }

        holder.btnDetail.setOnClickListener {
            onDetailClick(position)
        }
    }

    override fun getItemCount() = listPS.size
}
