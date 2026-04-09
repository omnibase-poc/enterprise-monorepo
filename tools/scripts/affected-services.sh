#!/bin/bash
# Detect affected services using Nx

echo "Detecting affected services..."
npx nx affected:apps --base=origin/main --head=HEAD
