# Azarloo's Crystal Optimizer (Fabric, Minecraft 1.21.11)

Removes an end crystal on your screen as soon as you hit it, without waiting for
the server. It does not click, aim, place or switch items for you.

## Build the .jar (free, on GitHub)
1. Make a new repository on github.com.
2. Upload everything inside this folder.
3. Check that `.github/workflows/build.yml` is there. It is a hidden folder and
   is easy to miss. If it is missing: Add file > Create new file, type that path
   as the name, and paste the file's contents.
4. Open the Actions tab, wait for "build" to finish, and download the artifact.
5. Unzip it. Use the jar WITHOUT "sources" in its name.

On your own PC instead: install Java 21 and Gradle 9.2.1, then run `gradle build`.

## Install
1. Install Fabric Loader for 1.21.11.
2. REMOVE Marlow's Crystal Optimizer (both do the same job).
3. Put the jar in `.minecraft/mods`.

## Good to know
- Some servers ban crystal optimizers. This mod has no server opt-out, so check
  the rules before you use it.
- If a crystal disappears but the server rejected your hit (protected area,
  anti-cheat), you can get an invisible crystal until you rejoin the area.
