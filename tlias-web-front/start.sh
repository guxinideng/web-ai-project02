#!/bin/sh
# 启动练习用的 Nginx(端口 90)
cd "$(dirname "$0")" && mkdir -p logs && /opt/homebrew/bin/nginx -p "$PWD" -c nginx.conf && echo "已启动:打开 http://localhost:90"
