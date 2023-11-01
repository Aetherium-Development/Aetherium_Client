# Aetherium Client
Aetherium Client - The modern Minecraft experience: https://aetherium.club/

# How to setup

## Setting up
1. Go on IntelliJ IDEA, click Open Project and go to location (example: ~/Projects/Aetherium_Client).
2. "Run Gradle -> forgegradle -> setupDecompWorkspace" and "Gradle -> forgegradle -> setupDevWorkspace"
3. Reload all Gradle Projects and run genintellijruns
4. Edit configurations and edit "Minecraft Client" and change -cp to "Aetherium_Client.main"
5. Run the client using the "Minecraft Client" build configuration
   

If you get an error that there is no JDK specified for module 'Aetherium_Client.main', make sure that your JDK is setup properly (Java 8) and delete the .idea folder.

Any more questions about the client, or have problems setting up, contact refdev. on Discord.
