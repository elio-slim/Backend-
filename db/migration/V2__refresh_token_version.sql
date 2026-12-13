-- Ejecutar una sola vez en PostgreSQL antes de desplegar esta versión
-- (o dejar que Hibernate ddl-auto=update lo gestione).
-- Permite invalidar Refresh Tokens antiguos al emitir uno nuevo.

ALTER TABLE IF EXISTS usuarios
    ADD COLUMN IF NOT EXISTS refresh_token_version BIGINT NOT NULL DEFAULT 0;
