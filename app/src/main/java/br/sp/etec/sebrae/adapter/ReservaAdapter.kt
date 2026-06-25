package br.sp.etec.sebrae.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.sp.etec.sebrae.R
import br.sp.etec.sebrae.model.Reserva

class ReservaAdapter(
    val reservas: List<Reserva>
) : RecyclerView.Adapter<ReservaAdapter.ReservaViewHolder>() {

    class ReservaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){

        val local = itemView.findViewById<TextView>(R.id.txtLocal)

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ReservaViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_reserva,parent,false)

        return ReservaViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ReservaViewHolder,
        position: Int
    ) {

        val reserva = reservas[position]

        holder.local.text = reserva.local

    }

    override fun getItemCount(): Int {
        return reservas.size
    }

}