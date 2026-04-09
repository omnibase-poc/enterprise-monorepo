# Getting Started

## Prerequisites

- Node.js 18+
- Java 17+
- Maven 3.8+
- Docker & Docker Compose

## Setup

1. Clone the repository
2. Install dependencies: `make install`
3. Start local services: `make dev`
4. Build all: `make build`
5. Run tests: `make test`

## Common Commands

- `make build` - Build all services
- `make test` - Run all tests
- `make affected` - Build/test only affected services
- `make lint` - Lint all code
- `make clean` - Clean build artifacts

## Development Workflow

1. Create feature branch
2. Make changes
3. Run affected tests: `make affected`
4. Commit with conventional commits
5. Create pull request
