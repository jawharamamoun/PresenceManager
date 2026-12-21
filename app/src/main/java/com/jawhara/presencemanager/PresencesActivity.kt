
package com.jawhara.presencemanager

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class PresencesActivity : AppCompatActivity() {

    private val stagiaires = mutableListOf(
        Stagiaire(1, "Alami", "Ahmed", true),
        Stagiaire(2, "Idrissi", "Salma", true),
        Stagiaire(3, "Bennani", "Youssef", false),
        Stagiaire(4, "El Fassi", "Sara", true),
        Stagiaire(5, "Tazi", "Omar", false),
        Stagiaire(6, "Alaoui", "Meryem", true)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_presences)

        // Initialiser le RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.rvPresences)

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = StagiaireAdapter(stagiaires)

        // Afficher le nombre total de stagiaires
        findViewById<TextView>(R.id.txtTotal).text =
            "Total : ${stagiaires.size}"

        // Valider l'appel
        findViewById<Button>(R.id.btnValiderAppel).setOnClickListener {

            val presents = stagiaires.count { it.present }
            val absents = stagiaires.size - presents

            findViewById<TextView>(R.id.txtPresents).text =
                "Présents : $presents"

            findViewById<TextView>(R.id.txtAbsents).text =
                "Absents : $absents"
        }
    }
}
