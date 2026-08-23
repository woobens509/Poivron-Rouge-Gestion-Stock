package com.example.gestionstockpoivronrouge

/**
 * Row types for the SQLite database (see AppDatabase.kt). These used to be
 * Room @Entity classes; Room's code generator (kapt) can't run in the
 * sandboxed environment this APK had to be built in without Android
 * Studio/Gradle, so the database layer is now a hand-written
 * SQLiteOpenHelper instead — these stay plain data classes describing the
 * same columns.
 */
data class CompteEntity(
    val id: Long = 0,
    val nom: String,
    val prenom: String,
    val email: String,
    val statut: String,
    val password: String,
    val image: Int
)

data class ProduitEntity(
    val id: Long = 0,
    val nom: String,
    val quantite: Int,
    val prix: Double
)

data class LivraisonEntity(
    val id: Long = 0,
    val produit: String,
    val quantite: Int,
    val destination: String,
    val date: String
)

data class CommandeEntity(
    val id: Long = 0,
    val client: String,
    val produit: String,
    val quantite: Int,
    val date: String
)
