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
        override fun onCreateActionMode(mode: ActionMode, menu: Menu): Boolean {
            mode.menuInflater.inflate(R.menu.menu_cab_dashboard, menu)
            mode.title = "Actions contextuelles"
            return true
        }
        override fun onPrepareActionMode(mode: ActionMode, menu: Menu): Boolean = false
        override fun onActionItemClicked(mode: ActionMode, item: MenuItem): Boolean =
            when (item.itemId) {
                R.id.action_afficher -> {
                    androidx.appcompat.app.AlertDialog.Builder(this@DashboardActivity)
                        .setTitle("CAB").setMessage("Action Afficher exécutée.")
                        .setPositiveButton("OK", null).show()
                    true
                }
                R.id.action_terminer -> { mode.finish(); true }
                else -> false
            }
        override fun onDestroyActionMode(mode: ActionMode) { actionMode = null }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val cardGroupes = findViewById<android.view.View>(R.id.cardGroupes)
        val cardAppel = findViewById<android.view.View>(R.id.cardAppel)
        val cardHistorique = findViewById<android.view.View>(R.id.cardHistorique)
        val cardStatistiques = findViewById<android.view.View>(R.id.cardStatistiques)

        cardGroupes.setOnClickListener { startActivity(Intent(this, GroupesActivity::class.java)) }
        cardAppel.setOnClickListener { startActivity(Intent(this, AppelActivity::class.java)) }
        cardHistorique.setOnClickListener { startActivity(Intent(this, HistoriqueActivity::class.java)) }
        cardStatistiques.setOnClickListener { startActivity(Intent(this, StatistiquesActivity::class.java)) }

        cardGroupes.setOnLongClickListener {
            Toast.makeText(this, "Groupes : sélectionner ou consulter les groupes", Toast.LENGTH_SHORT).show()
            true
        }
        cardAppel.setOnLongClickListener {
            Toast.makeText(this, "Faire l'appel : démarrer une séance", Toast.LENGTH_SHORT).show()
            true
        }

        val imgProfil = findViewById<ImageView>(R.id.imgProfil)
        val detector = GestureDetector(this, object : GestureDetector.SimpleOnGestureListener() {
            override fun onDown(e: MotionEvent): Boolean = true
            override fun onDoubleTap(e: MotionEvent): Boolean {
                AlertDialog.Builder(this@DashboardActivity)
                    .setTitle("À propos de PrésenceManager")
                    .setMessage("Application de gestion des présences — Version 1.0")
                    .setPositiveButton("OK", null).show()
                return true
            }
        })
        imgProfil.setOnTouchListener { _, event -> detector.onTouchEvent(event); true }

        findViewById<TextView>(R.id.txtFooterDashboard).setOnClickListener { afficherInfosDeveloppeur() }

        findViewById<Button>(R.id.btnCab).setOnClickListener {
            if (actionMode == null) actionMode = startSupportActionMode(cabCallback)
        }
        val btnPopup = findViewById<Button>(R.id.btnPopup)
        btnPopup.setOnClickListener {
            val popup = PopupMenu(this, btnPopup)
            popup.menuInflater.inflate(R.menu.menu_popup_dashboard, popup.menu)
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.action_ouvrir_groupes -> {
                        startActivity(Intent(this, GroupesActivity::class.java)); true
                    }
                    R.id.action_informations -> {
                        AlertDialog.Builder(this).setTitle("PrésenceManager")
                            .setMessage("Menu contextuel flottant du tableau de bord.")
                            .setPositiveButton("OK", null).show()
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }
    }

    private fun afficherInfosDeveloppeur() {
        val dialog = androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Informations du développeur")
            .setMessage("Application : PrésenceManager\\nVersion : 1.0\\nDéveloppeur : À compléter\\nGitHub : https://github.com/jawharamamoun/Presence_Manager")
            .setPositiveButton("OK", null).show()
        dialog.findViewById<TextView>(android.R.id.message)?.let {
            Linkify.addLinks(it, Linkify.WEB_URLS)
            it.movementMethod = LinkMovementMethod.getInstance()
        }
    }
}
