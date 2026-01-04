#!/bin/bash

# Script to run Spring AI with Ollama using Podman
# This script starts Ollama locally (outside Docker) and runs Spring AI in a container

set -e

PROJECT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$PROJECT_DIR"

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

echo -e "${BLUE}================================================${NC}"
echo -e "${BLUE}Spring AI Docker Setup with Ollama${NC}"
echo -e "${BLUE}================================================${NC}"

# Check if Ollama is running locally
echo -e "\n${YELLOW}Checking for local Ollama service...${NC}"
if command -v ollama &> /dev/null; then
    echo -e "${GREEN}✓ Ollama is installed${NC}"

    # Start Ollama in background if not running
    if ! pgrep -f "ollama serve" > /dev/null; then
        echo -e "${YELLOW}Starting Ollama service...${NC}"
        nohup ollama serve > /tmp/ollama.log 2>&1 &
        sleep 5
        echo -e "${GREEN}✓ Ollama service started${NC}"
    else
        echo -e "${GREEN}✓ Ollama is already running${NC}"
    fi
else
    echo -e "${YELLOW}⚠ Ollama is not installed locally${NC}"
    echo -e "${YELLOW}Install Ollama from: https://ollama.ai${NC}"
    exit 1
fi

# Check if Spring AI image exists
echo -e "\n${YELLOW}Checking Docker image...${NC}"
if podman images | grep -q "spring-ai-first.*latest"; then
    echo -e "${GREEN}✓ Spring AI image found${NC}"
else
    echo -e "${YELLOW}Building Spring AI image...${NC}"
    podman build -t spring-ai-first:latest .
    echo -e "${GREEN}✓ Image built${NC}"
fi

# Stop existing container if running
echo -e "\n${YELLOW}Cleaning up old containers...${NC}"
podman stop spring-ai-first 2>/dev/null || true
podman rm spring-ai-first 2>/dev/null || true
echo -e "${GREEN}✓ Cleanup complete${NC}"

# Run Spring AI container
echo -e "\n${YELLOW}Starting Spring AI container...${NC}"
podman run -d \
    --name spring-ai-first \
    -p 8080:8080 \
    -e SPRING_AI_OLLAMA_BASE_URL=http://host.docker.internal:11434 \
    -e SPRING_AI_OLLAMA_CHAT_MODEL=llama3 \
    -e SPRING_AI_OLLAMA_CHAT_OPTIONS_TEMPERATURE=0.7 \
    spring-ai-first:latest

sleep 3

# Check if container is running
if podman ps | grep -q spring-ai-first; then
    echo -e "${GREEN}✓ Spring AI container started${NC}"
else
    echo -e "${RED}✗ Container failed to start${NC}"
    podman logs spring-ai-first
    exit 1
fi

echo -e "\n${BLUE}================================================${NC}"
echo -e "${GREEN}Setup Complete!${NC}"
echo -e "${BLUE}================================================${NC}"
echo ""
echo -e "${YELLOW}Services Running:${NC}"
echo -e "  ${BLUE}Ollama:${NC}      http://localhost:11434"
echo -e "  ${BLUE}Spring AI:${NC}   http://localhost:8080"
echo ""
echo -e "${YELLOW}Test the API:${NC}"
echo -e "  ${BLUE}curl -X POST http://localhost:8080/ai-response \\\\"
echo -e "    -H \"Content-Type: application/json\" \\\\"
echo -e "    -d '{\"prompt\": \"What is Spring AI?\"}'${NC}"
echo ""
echo -e "${YELLOW}View logs:${NC}"
echo -e "  ${BLUE}podman logs -f spring-ai-first${NC}"
echo ""
echo -e "${YELLOW}Stop services:${NC}"
echo -e "  ${BLUE}podman stop spring-ai-first${NC}"
echo -e "  ${BLUE}killall ollama${NC}"
echo ""
echo -e "${BLUE}================================================${NC}"

