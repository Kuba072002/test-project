#!/bin/bash

SONAR_HOST_URL_VALUE=""
PROJECT_PATH=""
SONAR_TOKEN_VALUE=""

docker run \
  --rm \
  -e SONAR_HOST_URL="$SONAR_HOST_URL_VALUE" \
  -v "$PROJECT_PATH:/usr/src" \
  -e SONAR_TOKEN="$SONAR_TOKEN_VALUE" \
  sonarsource/sonar-scanner-cli
