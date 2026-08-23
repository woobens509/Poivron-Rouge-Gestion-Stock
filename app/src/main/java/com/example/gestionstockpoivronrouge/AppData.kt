package com.example.gestionstockpoivronrouge

/**
 * Simple item used by the stock (Produit), Livraison and Commande modules
 * for display. Backed by ProduitEntity/LivraisonEntity/CommandeEntity in
 * Room — kept as a label->value map here so the existing generic
 * StockAdapter / StockListActivity / AjoutStockActivity screens (written
 * before this module had a real schema) don't need to change.
 */
data class StockItem(
    val id: String,
    val fields: LinkedHashMap<String, String>
)

/**
 * In-memory cache shared across Activities, now backed by the Room
 * database (see AppDatabase). AppData.init(db) is called once from
 * GestionStockApp.onCreate, before any Activity starts, so by the time a
 * screen reads AppData.comptes/produits/livraisons/commandes the cache has
 * already been loaded from disk. Every "ajouter…" call writes through to
 * Room first, then updates the cache so the UI reflects it immediately.
 */
object AppData {

    private lateinit var db: AppDatabase

    val comptes = mutableListOf<GestionCompte_data>()
    val produits = mutableListOf<StockItem>()
    val livraisons = mutableListOf<StockItem>()
    val commandes = mutableListOf<StockItem>()

    fun init(database: AppDatabase) {
        db = database
        refreshAll()
    }

    fun refreshAll() {
        comptes.clear()
        comptes.addAll(db.compteDao().getAll().map { it.toGestionCompteData() })

        produits.clear()
        produits.addAll(db.produitDao().getAll().map { it.toStockItem() })

        livraisons.clear()
        livraisons.addAll(db.livraisonDao().getAll().map { it.toStockItem() })

        commandes.clear()
        commandes.addAll(db.commandeDao().getAll().map { it.toStockItem() })
    }

    fun ajouterCompte(nom: String, prenom: String, email: String, statut: String, password: String, image: Int): GestionCompte_data {
        val entity = CompteEntity(nom = nom, prenom = prenom, email = email, statut = statut, password = password, image = image)
        val id = db.compteDao().insert(entity)
        val compte = entity.copy(id = id).toGestionCompteData()
        comptes.add(compte)
        return compte
    }

    /**
     * Validates and persists an item for the given module ("produit",
     * "livraison" or "commande"). `fields` must contain exactly the labels
     * returned by AjoutStockActivity.champsDuModule() for that module.
     * Throws IllegalArgumentException if a numeric field can't be parsed,
     * so the caller can show a Toast instead of silently storing 0.
     */
    fun ajouterStockItem(module: String, fields: LinkedHashMap<String, String>): StockItem {
        return when (module) {
            "produit" -> {
                val nom = fields["Nom du produit"].orEmpty()
                val quantite = fields["Quantité"].orEmpty().toIntOrNull()
                    ?: throw IllegalArgumentException("Quantité invalide")
                val prix = fields["Prix unitaire"].orEmpty().toDoubleOrNull()
                    ?: throw IllegalArgumentException("Prix unitaire invalide")
                val entity = ProduitEntity(nom = nom, quantite = quantite, prix = prix)
                val id = db.produitDao().insert(entity)
                val item = StockItem(id.toString(), fields)
                produits.add(item)
                item
            }
            "livraison" -> {
                val produit = fields["Produit"].orEmpty()
                val quantite = fields["Quantité"].orEmpty().toIntOrNull()
                    ?: throw IllegalArgumentException("Quantité invalide")
                val destination = fields["Destination"].orEmpty()
                val date = fields["Date"].orEmpty()
                val entity = LivraisonEntity(produit = produit, quantite = quantite, destination = destination, date = date)
                val id = db.livraisonDao().insert(entity)
                val item = StockItem(id.toString(), fields)
                livraisons.add(item)
                item
            }
            "commande" -> {
                val client = fields["Client"].orEmpty()
                val produit = fields["Produit"].orEmpty()
                val quantite = fields["Quantité"].orEmpty().toIntOrNull()
                    ?: throw IllegalArgumentException("Quantité invalide")
                val date = fields["Date"].orEmpty()
                val entity = CommandeEntity(client = client, produit = produit, quantite = quantite, date = date)
                val id = db.commandeDao().insert(entity)
                val item = StockItem(id.toString(), fields)
                commandes.add(item)
                item
            }
            else -> throw IllegalArgumentException("Module inconnu: $module")
        }
    }
}

private fun CompteEntity.toGestionCompteData(): GestionCompte_data =
    GestionCompte_data(id.toString(), nom, prenom, email, statut, password, image)

private fun ProduitEntity.toStockItem(): StockItem {
    val fields = LinkedHashMap<String, String>()
    fields["Nom du produit"] = nom
    fields["Quantité"] = quantite.toString()
    fields["Prix unitaire"] = prix.toString()
    return StockItem(id.toString(), fields)
}

private fun LivraisonEntity.toStockItem(): StockItem {
    val fields = LinkedHashMap<String, String>()
    fields["Produit"] = produit
    fields["Quantité"] = quantite.toString()
    fields["Destination"] = destination
    fields["Date"] = date
    return StockItem(id.toString(), fields)
}

private fun CommandeEntity.toStockItem(): StockItem {
    val fields = LinkedHashMap<String, String>()
    fields["Client"] = client
    fields["Produit"] = produit
    fields["Quantité"] = quantite.toString()
    fields["Date"] = date
    return StockItem(id.toString(), fields)
}
