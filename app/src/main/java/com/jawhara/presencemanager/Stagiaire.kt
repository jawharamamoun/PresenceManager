package com.jawhara.presencemanager

data class Stagiaire(val id: Int,
                     val nom: String,
                     val prenom: String,
                     var present: Boolean = false )