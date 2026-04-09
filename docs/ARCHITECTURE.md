# Architecture Overview

## Monorepo Structure

This is an enterprise monorepo containing all services organized by team.

### Build System

- **TypeScript/Node/React**: Nx workspace with affected detection
- **Java**: Maven multi-module with parent POMs
- **Orchestration**: Makefile for unified commands

### Teams and Services

- **data-platform**: Database schemas and migrations
- **user-services**: User management (Java/Spring Boot)
- **business-services**: Core business logic (Java/Spring Boot)
- **bff**: Backend-for-Frontend services (Node/TypeScript)
- **web-frontend**: Web applications (React/Vite)
- **mobile**: Mobile applications (iOS/Android)
- **platform**: Infrastructure as Code (Terraform)

### Shared Libraries

- `shared/typescript/common-utils`: Common utilities
- `shared/typescript/domain-models`: Shared data models
- `shared/java/common-lib`: Java common library

### CI/CD

- Affected services detection
- Parallel builds and tests
- Docker containerization
