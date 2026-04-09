#!/bin/bash
# Run tests for a specific service or all affected

SERVICE=$1

if [ -z "$SERVICE" ]; then
    echo "Running tests for affected services..."
    npm run affected:test
elif [ "$SERVICE" = "all" ]; then
    echo "Running all tests..."
    npm test
else
    echo "Running tests for $SERVICE..."
    npm test --scope="$SERVICE"
fi
