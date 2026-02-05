provider "azurerm" {
  features {}
}

data "azurerm_client_config" "current" {}

# Resource Group
resource "azurerm_resource_group" "rg" {
  name     = "${var.project_name}-${var.environment}-rg"
  location = var.location
}

# PostgreSQL Flexible Server
resource "azurerm_postgresql_flexible_server" "postgres" {
  name                   = "${var.project_name}-${var.environment}-db"
  resource_group_name    = azurerm_resource_group.rg.name
  location               = azurerm_resource_group.rg.location
  version                = "14"
  administrator_login    = "adminuser"
  administrator_password = random_password.db_password.result
  sku_name               = "B_Standard_B1ms"
  storage_mb             = 32768
  backup_retention_days  = 7
  geo_redundant_backup   = "Disabled"
  public_network_access_enabled = true
}

# Generate strong password
resource "random_password" "db_password" {
  length           = 16
  special          = true
  override_characters = "!@#$%&*()_+-="
}

# Key Vault
resource "azurerm_key_vault" "kv" {
  name                        = "${var.project_name}-${var.environment}-kv"
  resource_group_name         = azurerm_resource_group.rg.name
  location                    = azurerm_resource_group.rg.location
  tenant_id                   = data.azurerm_client_config.current.tenant_id
  sku_name                    = "standard"
  purge_protection_enabled    = false
  soft_delete_enabled         = true
}

# Store DB password in Key Vault
resource "azurerm_key_vault_secret" "db_password_secret" {
  name         = "${var.project_name}-db-password"
  value        = random_password.db_password.result
  key_vault_id = azurerm_key_vault.kv.id
}
