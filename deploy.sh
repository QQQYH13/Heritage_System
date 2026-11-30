#!/usr/bin/env bash
# 一键部署打包：构建前端 -> 整合进后端 -> 打可执行 jar
# 用法（Git Bash / Linux / macOS）：bash deploy.sh
set -e

ROOT=$(cd "$(dirname "$0")" && pwd)

echo "==> [1/3] 构建前端"
cd "$ROOT/frontend"
npm install --silent
npm run build

echo "==> [2/3] 复制前端产物到后端 static"
rm -rf "$ROOT/backend/src/main/resources/static"
mkdir -p "$ROOT/backend/src/main/resources/static"
cp -r "$ROOT/frontend/dist/"* "$ROOT/backend/src/main/resources/static/"

echo "==> [3/3] 打包后端 jar"
cd "$ROOT/backend"
mvn -q -DskipTests package

echo ""
echo "=================================================="
echo "  部署完成：backend/target/heritage-backend-1.0.0.jar"
echo "  启动：MYSQL_PASSWORD=你的密码 java -jar backend/target/heritage-backend-1.0.0.jar"
echo "  访问：http://localhost:8080"
echo "=================================================="
