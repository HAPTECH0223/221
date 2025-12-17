# Helper Scripts for LoginWebApp

Quick reference for all the helper scripts in this project.

---

## 🚀 Deployment Scripts

### `./redeploy.sh`
**What it does:** Redeploys the existing WAR file to GlassFish

**Use when:**
- You already have `target/LoginWebApp.war` built
- You just want to quickly redeploy without rebuilding
- Testing the same build multiple times

**What it does:**
1. Checks if GlassFish is running (starts it if not)
2. Undeploys old version
3. Deploys the WAR from target/
4. Shows you the URL to access the app

**Example:**
```bash
./redeploy.sh
```

---

### `./rebuild-deploy.sh`
**What it does:** Rebuilds the project with Maven AND redeploys to GlassFish

**Use when:**
- You made code changes and want to test them
- You want a fresh build from scratch
- Starting from a clean state

**What it does:**
1. Runs `mvn clean package` to rebuild
2. Checks if GlassFish is running (starts it if not)
3. Undeploys old version
4. Deploys the new WAR file
5. Shows you the URL to access the app

**Example:**
```bash
./rebuild-deploy.sh
```

---

### `./setup-glassfish.sh`
**What it does:** First-time setup for GlassFish server

**Use when:**
- GlassFish is not installed yet
- Setting up the project for the first time

**What it does:**
1. Downloads GlassFish 7.0.10 if not present
2. Extracts it to ~/glassfish7
3. Starts GlassFish
4. Deploys LoginWebApp
5. Shows access URLs

**Example:**
```bash
./setup-glassfish.sh
```

---

## 📋 Utility Scripts

### `./view-logs.sh`
**What it does:** Shows live GlassFish server logs

**Use when:**
- Debugging issues
- Watching server activity in real-time
- Checking for errors or exceptions

**What it does:**
- Runs `tail -f` on the GlassFish server log
- Press Ctrl+C to stop viewing

**Example:**
```bash
./view-logs.sh
```

---

## 🔄 Typical Workflow

### First Time Setup:
```bash
# 1. Install GlassFish and deploy
./setup-glassfish.sh

# 2. Access the application
# Open browser: http://localhost:8080/LoginWebApp/
# Login: admin / password
```

### After Making Code Changes:
```bash
# 1. Rebuild and redeploy
./rebuild-deploy.sh

# 2. Test your changes in browser
```

### Just Redeploying (No Code Changes):
```bash
# If you just want to restart the app
./redeploy.sh
```

### Debugging Issues:
```bash
# Terminal 1: View logs in real-time
./view-logs.sh

# Terminal 2: Make requests to your app
# Watch errors appear in Terminal 1
```

---

## 🛠️ Manual Commands (If Scripts Don't Work)

### Start GlassFish:
```bash
~/glassfish7/bin/asadmin start-domain
```

### Stop GlassFish:
```bash
~/glassfish7/bin/asadmin stop-domain
```

### Deploy Manually:
```bash
~/glassfish7/bin/asadmin deploy target/LoginWebApp.war
```

### Undeploy Manually:
```bash
~/glassfish7/bin/asadmin undeploy LoginWebApp
```

### List Deployed Apps:
```bash
~/glassfish7/bin/asadmin list-applications
```

### Build Manually:
```bash
mvn clean package
```

---

## 📝 Quick Reference Table

| Task | Command | Description |
|------|---------|-------------|
| First setup | `./setup-glassfish.sh` | Install & deploy everything |
| After code changes | `./rebuild-deploy.sh` | Rebuild + redeploy |
| Quick redeploy | `./redeploy.sh` | Just redeploy existing WAR |
| View logs | `./view-logs.sh` | Watch server logs live |
| Start server | `~/glassfish7/bin/asadmin start-domain` | Start GlassFish |
| Stop server | `~/glassfish7/bin/asadmin stop-domain` | Stop GlassFish |
| List apps | `~/glassfish7/bin/asadmin list-applications` | Show deployed apps |

---

## 🌐 Access URLs

After deployment, access these URLs:

- **Main App:** http://localhost:8080/LoginWebApp/
- **Admin Console:** http://localhost:4848
- **Login:** admin / password

---

## 🐛 Troubleshooting

### Script says "Permission denied"
```bash
chmod +x *.sh
```

### GlassFish won't start
```bash
# Check if port 8080 is already in use
lsof -i :8080

# Or try a different port
~/glassfish7/bin/asadmin set server.http-service.http-listener.http-listener-1.port=8081
```

### "Application already deployed" error
```bash
# Undeploy first
~/glassfish7/bin/asadmin undeploy LoginWebApp

# Then try deploying again
./redeploy.sh
```

### Can't find glassfish7 directory
```bash
# Check if it exists
ls -la ~/glassfish7

# If not, run setup
./setup-glassfish.sh
```

---

## 💡 Pro Tips

1. **Keep logs open while testing:**
   ```bash
   # Terminal 1
   ./view-logs.sh

   # Terminal 2
   ./rebuild-deploy.sh
   ```

2. **Quick edit-test cycle:**
   ```bash
   # Edit code in your IDE
   # Then just run:
   ./rebuild-deploy.sh
   # Refresh browser
   ```

3. **Check deployment status:**
   ```bash
   ~/glassfish7/bin/asadmin list-applications
   ```

4. **If something breaks, check logs:**
   ```bash
   ./view-logs.sh
   # or
   cat ~/glassfish7/glassfish/domains/domain1/logs/server.log
   ```

---

**Happy coding! 🎉**
