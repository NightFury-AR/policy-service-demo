output "db_fqdn" {
  description = "Azure PostgreSQL FQDN"
  value       = azurerm_postgresql_flexible_server.postgres.fqdn
}

output "db_port" {
  description = "PostgreSQL port"
  value       = azurerm_postgresql_flexible_server.postgres.port

}

output "keyvault_secret_id" {
  description = "Key Vault secret ID for DB password"
  value       = azurerm_key_vault_secret.db_password_secret.id
}
