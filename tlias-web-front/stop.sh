#!/bin/sh
# 停止练习用的 Nginx
cd "$(dirname "$0")" && /opt/homebrew/bin/nginx -p "$PWD" -c nginx.conf -s stop && echo "已停止"
