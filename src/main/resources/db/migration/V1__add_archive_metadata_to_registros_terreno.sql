ALTER TABLE registros_terreno
    ADD COLUMN admin_username_archived VARCHAR(255) NULL,
    ADD COLUMN archived_at TIMESTAMP NULL;