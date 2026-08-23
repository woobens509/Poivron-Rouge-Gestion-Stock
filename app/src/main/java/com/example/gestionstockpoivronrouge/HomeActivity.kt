package com.example.gestionstockpoivronrouge

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.PopupMenu

class HomeActivity: Activity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)
//        var btback : Button? = findViewById(R.id.btBack)
        val intentCompte = Intent(this,Gestion_activity ::class.java)

        var btCompte : Button? = findViewById(R.id.btCompt)
        if (btCompte != null) {
            btCompte.setOnClickListener(View.OnClickListener {
                startActivity(intentCompte)
            })
        }

        val btProd: Button? = findViewById(R.id.btProd)
        btProd?.setOnClickListener {
            val intent = Intent(this, StockListActivity::class.java)
            intent.putExtra(StockListActivity.EXTRA_MODULE, "produit")
            intent.putExtra(StockListActivity.EXTRA_TITLE, "Produits")
            startActivity(intent)
        }

        val btLivr: Button? = findViewById(R.id.btLivr)
        btLivr?.setOnClickListener {
            val intent = Intent(this, StockListActivity::class.java)
            intent.putExtra(StockListActivity.EXTRA_MODULE, "livraison")
            intent.putExtra(StockListActivity.EXTRA_TITLE, "Livraisons")
            startActivity(intent)
        }

        val btComm: Button? = findViewById(R.id.btComm)
        btComm?.setOnClickListener {
            val intent = Intent(this, StockListActivity::class.java)
            intent.putExtra(StockListActivity.EXTRA_MODULE, "commande")
            intent.putExtra(StockListActivity.EXTRA_TITLE, "Commandes")
            startActivity(intent)
        }
    }// fin Oncreate

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu,menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId){
            R.id.menuHelp ->{

            }
            R.id.menuparametre ->{

            }
            R.id.menulogout ->{
                finish()
            }

        }

        return super.onOptionsItemSelected(item)
    }
}