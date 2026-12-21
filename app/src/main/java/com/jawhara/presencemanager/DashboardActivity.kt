package com.jawhara.presencemanager

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.text.method.LinkMovementMethod
import android.text.util.Linkify
import android.view.GestureDetector
import android.view.Menu
import android.view.MenuItem
import android.view.MotionEvent
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.view.ActionMode

class DashboardActivity : AppCompatActivity() {

    private var actionMode: ActionMode? = null

    private val cabCallback = object : ActionMode.Callback {

        override fun onCreateActionMode(
            mode: ActionMode,
            menu: Menu
        ): Boolean {
            mode.menuInflater.inflate(R.menu.menu_cab_dashboard, menu)
            mode.title = "Actions contextuelles"
            return true
        }

        override fun onPrepareActionMode(
            mode: ActionMode,
            menu: Menu
        ): Boolean = false

        override fun onActionItemClicked(
            mode: ActionMode,
            item: MenuItem
        ): Boolean {
            return when (item.itemId) {

                R.id.action_afficher -> {
                    androidx.appcompat.app.AlertDialog.Builder(
                        this@DashboardActivity
                    )
                        .setTitle("CAB")
                        .setMessage("Action Afficher exécutée.")
                        .setPositiveButton("OK", null)
                        .show()
                    true
                }

                R.id.action_terminer -> {
                    mode.finish()
                    true
                }

                else -> false
            }
        }

        override fun onDestroyActionMode(mode: ActionMode) {
            actionMode = null
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // Récupération des cartes
        val cardGroupes = findViewById<View>(R.id.cardGroupes)
        val cardAppel = findViewById<View>(R.id.cardAppel)
        val cardHistorique = findViewById<View>(R.id.cardHistorique)
        val cardStatistiques = findViewById<View>(R.id.cardStatistiques)

        // Animation des cartes
        animateDashboard()

        // Clic sur les cartes
        cardGroupes.setOnClickListener {
            animateClick(it) {
                startActivity(Intent(this, GroupesActivity::class.java))
            }
        }

        cardAppel.setOnClickListener {
            animateClick(it) {
                startActivity(Intent(this, AppelActivity::class.java))
            }
        }

        cardHistorique.setOnClickListener {
            animateClick(it) {
                startActivity(Intent(this, HistoriqueActivity::class.java))
            }
        }

        cardStatistiques.setOnClickListener {
            animateClick(it) {
                startActivity(Intent(this, StatistiquesActivity::class.java))
            }
        }

        // Clic long sur les cartes
        cardGroupes.setOnLongClickListener {
            Toast.makeText(
                this,
                "Groupes : sélectionner ou consulter les groupes",
                Toast.LENGTH_SHORT
            ).show()
            true
        }

        cardAppel.setOnLongClickListener {
            Toast.makeText(
                this,
                "Faire l'appel : démarrer une séance",
                Toast.LENGTH_SHORT
            ).show()
            true
        }

        // Image de profil et double clic
        val imgProfil = findViewById<ImageView>(R.id.imgProfil)

        imgProfil.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(800)
            .start()

        val detector = GestureDetector(
            this,
            object : GestureDetector.SimpleOnGestureListener() {

                override fun onDown(e: MotionEvent): Boolean = true

                override fun onDoubleTap(e: MotionEvent): Boolean {
                    AlertDialog.Builder(this@DashboardActivity)
                        .setTitle("À propos de PrésenceManager")
                        .setMessage(
                            "Application de gestion des présences — Version 1.0"
                        )
                        .setPositiveButton("OK", null)
                        .show()
                    return true
                }
            }
        )

        imgProfil.setOnTouchListener { _, event ->
            detector.onTouchEvent(event)
            true
        }

        // Informations développeur
        findViewById<TextView>(R.id.txtFooterDashboard)
            .setOnClickListener {
                afficherInfosDeveloppeur()
            }

        // Menu CAB
        findViewById<Button>(R.id.btnCab).setOnClickListener {
            if (actionMode == null) {
                actionMode = startSupportActionMode(cabCallback)
            }
        }

        // PopupMenu
        val btnPopup = findViewById<Button>(R.id.btnPopup)

        btnPopup.setOnClickListener {
            val popup = PopupMenu(this, btnPopup)

            popup.menuInflater.inflate(
                R.menu.menu_popup_dashboard,
                popup.menu
            )

            popup.setOnMenuItemClickListener { item ->

                when (item.itemId) {

                    R.id.action_ouvrir_groupes -> {
                        startActivity(
                            Intent(this, GroupesActivity::class.java)
                        )
                        true
                    }

                    R.id.action_informations -> {
                        AlertDialog.Builder(this)
                            .setTitle("PrésenceManager")
                            .setMessage(
                                "Menu contextuel flottant du tableau de bord."
                            )
                            .setPositiveButton("OK", null)
                            .show()
                        true
                    }

                    else -> false
                }
            }

            popup.show()
        }
    }

    // Animation d'apparition successive
    private fun animateDashboard() {

        val cards = listOf(
            findViewById<View>(R.id.cardGroupes),
            findViewById<View>(R.id.cardAppel),
            findViewById<View>(R.id.cardHistorique),
            findViewById<View>(R.id.cardStatistiques)
        )

        cards.forEachIndexed { index, card ->

            card.visibility = View.INVISIBLE
            card.alpha = 0f
            card.scaleX = 0.7f
            card.scaleY = 0.7f
            card.translationY = 150f

            card.postDelayed({

                card.visibility = View.VISIBLE

                card.animate()
                    .alpha(1f)
                    .scaleX(1f)
                    .scaleY(1f)
                    .translationY(0f)
                    .setDuration(1000)
                    .start()

            }, index * 400L)
        }
    }

    // Animation au clic
    private fun animateClick(
        view: View,
        action: () -> Unit
    ) {
        view.animate()
            .scaleX(0.95f)
            .scaleY(0.95f)
            .setDuration(100)
            .withEndAction {
                view.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(100)
                    .withEndAction {
                        action()
                    }
                    .start()
            }
            .start()
    }

    // Informations développeur
    private fun afficherInfosDeveloppeur() {

        val dialog = androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Informations du développeur")
            .setMessage(
                "Application : PrésenceManager\n" +
                        "Version : 1.0\n" +
                        "Développeur : À compléter\n" +
                        "GitHub : https://github.com/jawharamamoun/Presence_Manager"
            )
            .setPositiveButton("OK", null)
            .show()

        dialog.findViewById<TextView>(android.R.id.message)?.let {

            Linkify.addLinks(it, Linkify.WEB_URLS)

            it.movementMethod = LinkMovementMethod.getInstance()
        }
    }
}
