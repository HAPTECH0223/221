#!/bin/bash
# Quick Redeploy Script for LoginWebApp

set -e  # Exit on error

echo "========================================="
echo "LoginWebApp - Rebuild & Redeploy"
echo "========================================="
echo ""

echo "Step 1: Building project with Maven..."
mvn clean package -q
if [ $? -eq 0 ]; then
    echo "✓ Build successful"
    WAR_SIZE=$(ls -lh target/LoginWebApp.war | awk '{print $5}')
    echo "  WAR file: $WAR_SIZE"
else
    echo "❌ Build failed!"
    exit 1
fi

echo ""
echo "Step 2: Checking GlassFish status..."
# Check if GlassFish is running
if ~/glassfish7/bin/asadmin list-domains 2>/dev/null | grep -q "running"; then
    echo "✓ GlassFish is running"
else
    echo "⚠️  GlassFish is not running. Starting it..."
    ~/glassfish7/bin/asadmin start-domain
    echo "✓ GlassFish started"
    sleep 3
fi

echo ""
echo "Step 3: Undeploying old version..."
if ~/glassfish7/bin/asadmin list-applications 2>/dev/null | grep -q "LoginWebApp"; then
    ~/glassfish7/bin/asadmin undeploy LoginWebApp
    echo "✓ Old version undeployed"
else
    echo "ℹ️  No previous deployment found (first time deploy)"
fi

echo ""
echo "Step 4: Deploying new version..."
~/glassfish7/bin/asadmin deploy /home/happyman/M_HW/javaLoginWebApp-main/javaLoginWebApp-main/target/LoginWebApp.war
echo "✓ New version deployed"

echo ""
echo "========================================="
echo "✅ REBUILD & DEPLOYMENT SUCCESSFUL!"
echo "========================================="
echo ""
echo "Your application is running at:"
echo "  🌐 http://localhost:8080/LoginWebApp/"
echo ""
echo "Login credentials:"
echo "  Username: admin"
echo "  Password: password"
echo ""
echo "GlassFish Admin Console:"
echo "  🔧 http://localhost:4848"
echo ""
echo "Useful commands:"
echo "  View logs:     tail -f ~/glassfish7/glassfish/domains/domain1/logs/server.log"
echo "  Stop server:   ~/glassfish7/bin/asadmin stop-domain"
echo "  View apps:     ~/glassfish7/bin/asadmin list-applications"
echo "========================================="
