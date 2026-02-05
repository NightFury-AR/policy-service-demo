provider "aws" {
  region = var.region
}

# Create VPC Security Group for DB
resource "aws_security_group" "db_sg" {
  name        = "${var.project_name}-${var.environment}-db-sg"
  description = "Security group for RDS DB"
  vpc_id      = data.aws_vpc.default.id

  ingress {
    from_port   = 5432
    to_port     = 5432
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"] # For testing only, lock down in prod
  }

  egress {
    from_port   = 0
    to_port     = 0
    protocol    = "-1"
    cidr_blocks = ["0.0.0.0/0"]
  }
}

# Create DB Secret
resource "aws_secretsmanager_secret" "db_secret" {
  name = "${var.project_name}-${var.environment}-db-secret"
}

resource "aws_secretsmanager_secret_version" "db_secret_value" {
  secret_id     = aws_secretsmanager_secret.db_secret.id
  secret_string = jsonencode({
    username = "admin"
    password = random_password.db_password.result
  })
}

# Generate strong random password
resource "random_password" "db_password" {
  length           = 16
  special          = true
  override_characters = "!@#$%&*()_+-="
}

# RDS PostgreSQL
resource "aws_db_instance" "postgres" {
  identifier             = "${var.project_name}-${var.environment}-db"
  engine                 = "postgres"
  instance_class         = "db.t3.micro"
  allocated_storage      = 20
  storage_type           = "gp2"
  db_subnet_group_name   = data.aws_db_subnet_group.default.name
  vpc_security_group_ids = [aws_security_group.db_sg.id]
  name                   = "${var.project_name}_${var.environment}"
  username               = jsondecode(aws_secretsmanager_secret_version.db_secret_value.secret_string)["username"]
  password               = jsondecode(aws_secretsmanager_secret_version.db_secret_value.secret_string)["password"]
  skip_final_snapshot    = true
}

