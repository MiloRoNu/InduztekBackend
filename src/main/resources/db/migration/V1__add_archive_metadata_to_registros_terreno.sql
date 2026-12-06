ALTER TABLE registros_terreno
    ADD COLUMN IF NOT EXISTS admin_username_archived VARCHAR(255) NULL,
    ADD COLUMN IF NOT EXISTS archived_at TIMESTAMP NULL;