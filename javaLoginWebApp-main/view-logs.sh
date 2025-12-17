#!/bin/bash
# View GlassFish Server Logs

echo "========================================="
echo "GlassFish Server Logs"
echo "========================================="
echo "Press Ctrl+C to stop viewing logs"
echo ""
sleep 1

tail -f ~/glassfish7/glassfish/domains/domain1/logs/server.log
