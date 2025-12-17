#!/bin/bash
# GlassFish 7 Setup and Deployment Script

set -e  # Exit on error

echo "========================================="
echo "GlassFish 7 Setup and Deployment"
echo "========================================="

# Download GlassFish if not already present
if [ ! -d "$HOME/glassfish7" ]; then
    echo "Step 1: Downloading GlassFish 7.0.10..."
    cd ~
    if [ ! -f "glassfish-7.0.10.zip" ]; then
        wget https://download.eclipse.org/ee4j/glassfish/glassfish-7.0.10.zip
    fi

    echo "Step 2: Extracting GlassFish..."
    unzip -q glassfish-7.0.10.zip
    echo "✅ GlassFish installed at ~/glassfish7"
else
    echo "✅ GlassFish already installed at ~/glassfish7"
fi

# Set JAVA_HOME
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
echo "✅ JAVA_HOME set to $JAVA_HOME"

# Start GlassFish
echo ""
echo "Step 3: Starting GlassFish server..."
~/glassfish7/bin/asadmin start-domain

# Wait a moment for server to start
sleep 5

# Deploy application
echo ""
echo "Step 4: Deploying LoginWebApp..."
~/glassfish7/bin/asadmin deploy /home/happyman/M_HW/javaLoginWebApp-main/javaLoginWebApp-main/target/LoginWebApp.war

echo ""
echo "========================================="
echo "✅ DEPLOYMENT SUCCESSFUL!"
echo "========================================="
echo ""
echo "Your application is now running at:"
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
echo "  Stop server:  ~/glassfish7/bin/asadmin stop-domain"
echo "  View apps:    ~/glassfish7/bin/asadmin list-applications"
echo "  Undeploy:     ~/glassfish7/bin/asadmin undeploy LoginWebApp"
echo "========================================="
