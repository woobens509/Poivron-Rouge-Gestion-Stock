package com.example.gestionstockpoivronrouge

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

/**
 * Real, persistent SQLite database using Android's built-in
 * SQLiteOpenHelper — the same low-level API Room itself is built on top
 * of. Room's annotated Entities/Daos were used first, but Room's code
 * generator (kapt) needs a Gradle-hosted annotation-processing plugin that
 * isn't available in the sandboxed environment this APK had to be
 * hand-built in (no Android Studio access). This gives the exact same
 * outcome — a real on-disk database that survives app restarts — with
 * code that's 100% hand-written and verifiable, instead of depending on
 * generated code that couldn't be exercised here. Swapping back to the
 * Room annotations is straightforward once you're building with Android
 * Studio/Gradle normally.
 */
class AppDatabase private constructor(context: Context) :
    SQLiteOpenHelper(context.applicationContext, DB_NAME, null, DB_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE comptes (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nom TEXT NOT NULL, prenom TEXT NOT NULL, email TEXT NOT NULL, " +
                "statut TEXT NOT NULL, password TEXT NOT NULL, image INTEGER NOT NULL)"
        )
        db.execSQL(
            "CREATE TABLE produits (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nom TEXT NOT NULL, quantite INTEGER NOT NULL, prix REAL NOT NULL)"
        )
        db.execSQL(
            "CREATE TABLE livraisons (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "produit TEXT NOT NULL, quantite INTEGER NOT NULL, " +
                "destination TEXT NOT NULL, date TEXT NOT NULL)"
        )
        db.execSQL(
            "CREATE TABLE commandes (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "client TEXT NOT NULL, produit TEXT NOT NULL, " +
                "quantite INTEGER NOT NULL, date TEXT NOT NULL)"
        )

        val seedAdmin = ContentValues().apply {
            put("nom", "Super")
            put("prenom", "Admin")
            put("email", "admin@gmail.com")
            put("statut", "Admin")
            put("password", "1234")
            put("image", R.drawable.logo)
        }
        db.insert("comptes", null, seedAdmin)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS comptes")
        db.execSQL("DROP TABLE IF EXISTS produits")
        db.execSQL("DROP TABLE IF EXISTS livraisons")
        db.execSQL("DROP TABLE IF EXISTS commandes")
        onCreate(db)
    }

    fun compteDao() = CompteDao(this)
    fun produitDao() = ProduitDao(this)
    fun livraisonDao() = LivraisonDao(this)
    fun commandeDao() = CommandeDao(this)

    companion object {
        private const val DB_NAME = "gestionstock.db"
        private const val DB_VERSION = 1

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            val existing = INSTANCE
            if (existing != null) return existing
            synchronized(this) {
                val again = INSTANCE
                if (again != null) return again
                val instance = AppDatabase(context)
                INSTANCE = instance
                return instance
            }
        }
    }
}

class CompteDao(private val helper: AppDatabase) {
    fun getAll(): List<CompteEntity> {
        val list = mutableListOf<CompteEntity>()
        helper.readableDatabase.rawQuery(
            "SELECT id, nom, prenom, email, statut, password, image FROM comptes ORDER BY id", null
        ).use { c ->
            while (c.moveToNext()) {
                list.add(
                    CompteEntity(
                        id = c.getLong(0),
                        nom = c.getString(1),
                        prenom = c.getString(2),
                        email = c.getString(3),
                        statut = c.getString(4),
                        password = c.getString(5),
                        image = c.getInt(6)
                    )
                )
            }
        }
        return list
    }

    fun insert(compte: CompteEntity): Long {
        val values = ContentValues().apply {
            put("nom", compte.nom)
            put("prenom", compte.prenom)
            put("email", compte.email)
            put("statut", compte.statut)
            put("password", compte.password)
            put("image", compte.image)
        }
        return helper.writableDatabase.insert("comptes", null, values)
    }
}

class ProduitDao(private val helper: AppDatabase) {
    fun getAll(): List<ProduitEntity> {
        val list = mutableListOf<ProduitEntity>()
        helper.readableDatabase.rawQuery(
            "SELECT id, nom, quantite, prix FROM produits ORDER BY id", null
        ).use { c ->
            while (c.moveToNext()) {
                list.add(ProduitEntity(c.getLong(0), c.getString(1), c.getInt(2), c.getDouble(3)))
            }
        }
        return list
    }

    fun insert(produit: ProduitEntity): Long {
        val values = ContentValues().apply {
            put("nom", produit.nom)
            put("quantite", produit.quantite)
            put("prix", produit.prix)
        }
        return helper.writableDatabase.insert("produits", null, values)
    }
}

class LivraisonDao(private val helper: AppDatabase) {
    fun getAll(): List<LivraisonEntity> {
        val list = mutableListOf<LivraisonEntity>()
        helper.readableDatabase.rawQuery(
            "SELECT id, produit, quantite, destination, date FROM livraisons ORDER BY id", null
        ).use { c ->
            while (c.moveToNext()) {
                list.add(LivraisonEntity(c.getLong(0), c.getString(1), c.getInt(2), c.getString(3), c.getString(4)))
            }
        }
        return list
    }

    fun insert(livraison: LivraisonEntity): Long {
        val values = ContentValues().apply {
            put("produit", livraison.produit)
            put("quantite", livraison.quantite)
            put("destination", livraison.destination)
            put("date", livraison.date)
        }
        return helper.writableDatabase.insert("livraisons", null, values)
    }
}

class CommandeDao(private val helper: AppDatabase) {
    fun getAll(): List<CommandeEntity> {
        val list = mutableListOf<CommandeEntity>()
        helper.readableDatabase.rawQuery(
            "SELECT id, client, produit, quantite, date FROM commandes ORDER BY id", null
        ).use { c ->
            while (c.moveToNext()) {
                list.add(CommandeEntity(c.getLong(0), c.getString(1), c.getString(2), c.getInt(3), c.getString(4)))
            }
        }
        return list
    }

    fun insert(commande: CommandeEntity): Long {
        val values = ContentValues().apply {
            put("client", commande.client)
            put("produit", commande.produit)
            put("quantite", commande.quantite)
            put("date", commande.date)
        }
        return helper.writableDatabase.insert("commandes", null, values)
    }
}
