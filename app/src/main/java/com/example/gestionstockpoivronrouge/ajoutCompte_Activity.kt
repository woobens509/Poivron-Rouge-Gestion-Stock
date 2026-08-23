package com.example.gestionstockpoivronrouge

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Toast

class ajoutCompte_Activity: Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ajoutcompte)

        val edNom = findViewById<EditText>(R.id.edittextnom)
        val edPrenom = findViewById<EditText>(R.id.editTextprenom)
        val edEmail = findViewById<EditText>(R.id.edittextemail)
        val edPassword = findViewById<EditText>(R.id.edittextpassword)
        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)
        val btAjouter = findViewById<Button>(R.id.btajoutcompte)

        btAjouter.setOnClickListener {
            val nom = edNom.text.toString().trim()
            val prenom = edPrenom.text.toString().trim()
            val email = edEmail.text.toString().trim()
            val password = edPassword.text.toString()
            val statutId = radioGroup.checkedRadioButtonId

            if (nom.isEmpty() || prenom.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Merci de remplir tous les champs", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (statutId == -1) {
                Toast.makeText(this, "Merci de choisir un statut", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val statut = if (statutId == R.id.rbtstatutAdm) "Admin" else "Manager"

            AppData.ajouterCompte(nom, prenom, email, statut, password, R.drawable.logo)

            Toast.makeText(this, "Compte ajouté avec succès", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
