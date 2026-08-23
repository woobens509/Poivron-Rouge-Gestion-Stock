package com.example.gestionstockpoivronrouge

import android.app.Activity
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast

/**
 * Generic "add item" form reused by the Produit, Livraison and Commande
 * modules. The set of fields shown depends on the module passed in via
 * StockListActivity.EXTRA_MODULE.
 */
class AjoutStockActivity : Activity() {

    private lateinit var module: String
    private val editTexts = mutableListOf<EditText>()
    private lateinit var fieldLabels: List<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ajout_stock)

        module = intent.getStringExtra(StockListActivity.EXTRA_MODULE) ?: "produit"
        fieldLabels = champsDuModule(module)
        title = "Ajouter - ${nomDuModule(module)}"

        val container = findViewById<LinearLayout>(R.id.formContainer)
        fieldLabels.forEach { label ->
            val edit = EditText(this)
            edit.hint = label
            edit.inputType = if (label.contains("Quantité") || label.contains("Prix"))
                InputType.TYPE_CLASS_NUMBER else InputType.TYPE_CLASS_TEXT
            container.addView(edit)
            editTexts.add(edit)
        }

        findViewById<Button>(R.id.btAjouterStock).setOnClickListener {
            val valeurs = editTexts.map { it.text.toString().trim() }
            if (valeurs.any { it.isEmpty() }) {
                Toast.makeText(this, "Merci de remplir tous les champs", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val fields = LinkedHashMap<String, String>()
            fieldLabels.forEachIndexed { index, label -> fields[label] = valeurs[index] }

            try {
                AppData.ajouterStockItem(module, fields)
            } catch (e: IllegalArgumentException) {
                Toast.makeText(this, e.message ?: "Valeur invalide", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "${nomDuModule(module)} ajouté avec succès", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun nomDuModule(module: String): String = when (module) {
        "produit" -> "Produit"
        "livraison" -> "Livraison"
        "commande" -> "Commande"
        else -> "Produit"
    }

    private fun champsDuModule(module: String): List<String> = when (module) {
        "produit" -> listOf("Nom du produit", "Quantité", "Prix unitaire")
        "livraison" -> listOf("Produit", "Quantité", "Destination", "Date")
        "commande" -> listOf("Client", "Produit", "Quantité", "Date")
        else -> listOf("Nom du produit", "Quantité", "Prix unitaire")
    }
}
