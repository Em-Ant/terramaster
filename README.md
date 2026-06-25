## TerraMaster — Custom URL fork
### GUI for managing FlightGear scenery collections

This is a fork of [Portree-Kid/terramaster](https://github.com/Portree-Kid/terramaster) v2.07.
The original v3 is broken on Linux with Java 21.

**Changes from upstream:**
- Removed DNS-based server discovery (NAPTR queries and WeightedUrl concept)
- Server URL is now mandatory in settings (no automatic fallback)
- Removed version checker
- Simplified scenery version field (text input instead of DNS-populated list)

This software makes use of:

1. The Java Map Projection Library
http://www.jhlabs.com/java/maps/proj/
2. JarClassLoader from JDotSoft
http://jdotsoft.com/JarClassLoader.php
3. Free icons from Aha-Soft
http://www.small-icons.com/packs/24x24-free-application-icons.htm
4. The Global Self-consistent, Hierarchical, High-resolution Geography Database (GSHHG)
https://www.ngdc.noaa.gov/mgg/shorelines/gshhs.html
5. FlightGear multiplayer map server for airport & navaid lookup
http://mpmap02.flightgear.org

#### Build instructions:
0. You need Apache Maven to build.
1. Grab the source code.
2. mvn clean install

#### Run instructions:
1. Start the program using the command "java -jar terramaster.jar"
   (double-clicking the terramaster.jar file may also work)
2. Click the 'Settings' icon to set the path to your FlightGear scenery folder
   and enter a scenery server URL.
3. User preferences are stored in the file "terramaster.properties".
