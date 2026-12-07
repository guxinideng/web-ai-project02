#!/bin/sh
# 改了 nginx.conf 后重新加载
cd "$(dirname "$0")" && /opt/homebrew/bin/nginx -p "$PWD" -c nginx.conf -t && /opt/homebrew/bin/nginx -p "$PWD" -c nginx.conf -s reload && echo "已重新加载"
