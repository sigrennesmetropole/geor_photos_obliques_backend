BEGIN;

ALTER TABLE backend_stats.statistiques_photos_obliques DROP COLUMN IF EXISTS who;

COMMIT;
