package com.example.gestionstockpoivronrouge

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ListView
import android.widget.TextView

/**
 * Generic list screen reused by the three stock-management modules
 * (Produit, Livraison, Commande). Which module it shows is decided by the
 * EXTRA_MODULE extra so the three "Produit"/"Livraison"/"Commande" buttons
 * on the home screen each get a real, working screen instead of doing
 * nothing.
 */
class StockListActivity : Activity() {

    companion object {
        const val EXTRA_MODULE = "module"
        const val EXTRA_TITLE = "title"
    }

    private lateinit var module: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_stock_list)

        module = intent.getStringExtra(EXTRA_MODULE) ?: "produit"
        title = intent.getStringExtra(EXTRA_TITLE) ?: "Stock"
    }

    override fun onResume() {
        super.onResume()
        afficherListe()
    }

    private fun listeDuModule(): MutableList<StockItem> = when (module) {
        "produit" -> AppData.produits
        "livraison" -> AppData.livraisons
        "commande" -> AppData.commandes
        else -> AppData.produits
    }

    private fun afficherListe() {
        val listView = findViewById<ListView>(R.id.listviewStock)
        val textVide = findViewById<TextView>(R.id.textVide)
        val items = listeDuModule()

        textVide.visibility = if (items.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
        listView.adapter = StockAdapter(this, R.layout.item_stock, items)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.comptemenu, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.ajouterCompte) {
            val intent = Intent(this, AjoutStockActivity::class.java)
            intent.putExtra(StockListActivity.EXTRA_MODULE, module)
            startActivity(intent)
        }
        return super.onOptionsItemSelected(item)
    }
}
