# Migrations de version

Les migrations sont présentées dans l'ordre antéchronologique, de la plus récente à la plus ancienne. Chaque titre de niveau 2 indique la version d'origine et la version cible sous la forme `x.y.z vers x.y.z`. Ajouter chaque nouvelle migration en tête de ce fichier et y regrouper les étapes dans leur ordre d'exécution.

## 1.2.0 vers 1.3.0

### Suppression de la colonne `who` des statistiques

Les nouvelles installations ne créent plus la colonne `who`. Pour une base existante, rejouer le script d'initialisation ne suffit pas : appliquer le script [suppression_who.sql](resources/bdd/statistiques/suppression_who.sql).

1. Arrêter toutes les instances du backend afin qu'aucune ancienne version ne tente d'utiliser la colonne pendant ou après sa suppression.
2. Relever le nombre de statistiques avant la migration :

   ```sql
   SELECT COUNT(*) FROM backend_stats.statistiques_photos_obliques;
   ```

3. Depuis la racine du dépôt, exécuter la migration avec le propriétaire de la table (adapter la connexion et le schéma si nécessaire) :

   ```powershell
   psql -h <hote> -U <proprietaire_table> -d <base> -v ON_ERROR_STOP=1 -f resources\bdd\statistiques\suppression_who.sql
   ```

   Le script est transactionnel et réexécutable. Il supprime uniquement `who`, sans recréer la table ni modifier les identifiants, les autres colonnes, leurs valeurs ou la séquence.

4. Vérifier que le nombre de lignes est inchangé avec la requête précédente et que la requête suivante ne retourne aucune ligne :

   ```sql
   SELECT column_name
   FROM information_schema.columns
   WHERE table_schema = 'backend_stats'
     AND table_name = 'statistiques_photos_obliques'
     AND column_name = 'who';
   ```

5. Déployer puis démarrer la nouvelle version du backend.

Les anciens logins ne sont pas restaurables par ce script. Pour revenir à une ancienne version de l'application, il faudrait d'abord recréer une colonne vide avec `ALTER TABLE backend_stats.statistiques_photos_obliques ADD COLUMN who varchar(50);`. Cette ancienne version recommencerait à collecter les logins.

PostgreSQL ne purge pas immédiatement les anciennes valeurs des fichiers physiques lors d'un `DROP COLUMN`. Si une purge physique est requise, faire planifier par l'administrateur un `VACUUM FULL backend_stats.statistiques_photos_obliques;` hors transaction (verrou exclusif et espace disque supplémentaire nécessaires). Appliquer également la politique de rétention aux sauvegardes, WAL et exports contenant l'ancienne colonne.
