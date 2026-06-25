package br.sp.etec.sebrae.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.sp.etec.sebrae.R
import br.sp.etec.sebrae.model.Mural

class MuralAdapter(
    val comunicados: List<Mural>
) : RecyclerView.Adapter<MuralAdapter.MuralViewHolder>() {

    class MuralViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titulo = itemView.findViewById<TextView>(R.id.txtComunicado)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MuralViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_mural, parent, false)

        return MuralViewHolder(view)
    }

    override fun onBindViewHolder(holder: MuralViewHolder, position: Int) {

        val comunicado = comunicados[position]

        holder.titulo.text = comunicado.titulo

    }

    override fun getItemCount(): Int {

        return comunicados.size

    }
}