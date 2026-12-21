package com.jawhara.presencemanager

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StagiaireAdapter(
    private val stagiaires: MutableList<Stagiaire>
) : RecyclerView.Adapter<StagiaireAdapter.StagiaireViewHolder>() {

    class StagiaireViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val txtNomComplet: TextView =
            view.findViewById(R.id.txtNomComplet)

        val txtNumero: TextView =
            view.findViewById(R.id.txtNumero)

        val chkPresent: CheckBox =
            view.findViewById(R.id.chkPresent)
        
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): StagiaireViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_stagiaire, parent, false)

        return StagiaireViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: StagiaireViewHolder,
        position: Int
    ) {
        val stagiaire = stagiaires[position]

        holder.txtNomComplet.text =
            "${stagiaire.prenom} ${stagiaire.nom}"

        holder.txtNumero.text = "N° ${stagiaire.id}"

        holder.chkPresent.setOnCheckedChangeListener(null)
        holder.chkPresent.isChecked = stagiaire.present

        holder.chkPresent.setOnCheckedChangeListener { _, isChecked ->
            val index = holder.bindingAdapterPosition

            if (index != RecyclerView.NO_POSITION) {
                stagiaires[index].present = isChecked
            }
        }
    }

    override fun getItemCount(): Int {
        return stagiaires.size
    }
}