.PHONY: help install build test lint clean affected dev

help: ## Show this help message
	@echo "Enterprise Monorepo - Available targets:"
	@grep -E '^[a-zA-Z_-]+:.*?## .*$$' $(MAKEFILE_LIST) | awk 'BEGIN {FS = ":.*?## "}; {printf "  \033[36m%-15s\033[0m %s\n", $$1, $$2}'

install: ## Install all dependencies
	@echo "Installing dependencies..."
	npm install
	@echo "Installing Java dependencies..."
	cd teams/user-services && mvn install -DskipTests || true
	cd teams/business-services && mvn install -DskipTests || true

build: ## Build all services
	@echo "Building TypeScript services..."
	npm run build
	@echo "Building Java services..."
	cd teams/user-services && mvn clean package -DskipTests || true
	cd teams/business-services && mvn clean package -DskipTests || true

test: ## Run all tests
	@echo "Running TypeScript tests..."
	npm test
	@echo "Running Java tests..."
	cd teams/user-services && mvn test || true
	cd teams/business-services && mvn test || true

lint: ## Lint all code
	npm run lint

affected: ## Build and test only affected services
	@echo "Building affected services..."
	npm run affected:build
	@echo "Testing affected services..."
	npm run affected:test

clean: ## Clean build artifacts
	@echo "Cleaning TypeScript builds..."
	find . -name "dist" -type d -exec rm -rf {} + 2>/dev/null || true
	find . -name "node_modules" -type d -exec rm -rf {} + 2>/dev/null || true
	@echo "Cleaning Java builds..."
	find . -name "target" -type d -exec rm -rf {} + 2>/dev/null || true

dev: ## Start local development environment
	docker-compose up

stop: ## Stop local development environment
	docker-compose down

logs: ## Show logs from development environment
	docker-compose logs -f
