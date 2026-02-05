package acsse.csc2a.nova.file;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import acsse.csc2a.nova.models.Comet;
import acsse.csc2a.nova.models.Moon;
import acsse.csc2a.nova.models.Planet;
import acsse.csc2a.nova.models.Star;
import acsse.csc2a.nova.models.SolarSystem;

/**
 * Reads and validates celestial body data from files
 * @author Mavundla S
 */

public class CelestialBodyFileReader {
  
    private static final Pattern STAR_PATTERN = Pattern.compile(
        "^\\[([^\\]]+)\\]\\t(RED|BLUE|MAGENTA|GREEN|YELLOW|CYAN)\\t(\\d+)\\t(\\d+)\\t(None|\\w+)$"
    );
    private static final Pattern PLANET_PATTERN = Pattern.compile(
    	    "^\\[([^\\]]+)\\]\\t(RED|BLUE|MAGENTA|GREEN|YELLOW|CYAN)\\t(\\d+)\\t(\\d+\\.?\\d*)\\t(None|\\w+)$"
    	);
    private static final Pattern MOON_PATTERN = Pattern.compile(
        "^\\[([^\\]]+)\\]\\t(RED|BLUE|MAGENTA|GREEN|YELLOW|CYAN)\\t(\\d+)\\t(IRON|NICKEL|LEAD)\\t(\\w+)$"
    );
    private static final Pattern COMET_PATTERN = Pattern.compile(
        "^\\[([^\\]]+)\\]\\t(RED|BLUE|MAGENTA|GREEN|YELLOW|CYAN)\\t(\\d+)\\t(\\S+)\\t(None|\\w+)$"
    );
    
    /**
     * Reads a solar system configuration from file
     * @param dataFile File containing celestial body data
     * @return Populated SolarSystem instance
     */

    public static SolarSystem readSolarSystemFile(File dataFile) {
        SolarSystem system = new SolarSystem("Solar System", 20); // Assume constructor exists
        
        try (Scanner fileReader = new Scanner(dataFile)) {
            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine().trim();
                if (line.isEmpty()) continue;

                Matcher starMatcher = STAR_PATTERN.matcher(line);
                Matcher planetMatcher = PLANET_PATTERN.matcher(line);
                Matcher moonMatcher = MOON_PATTERN.matcher(line);
                Matcher cometMatcher = COMET_PATTERN.matcher(line);

                try {
                    if (starMatcher.matches()) {
                        system.addBody(convertToStar(line));
                    } else if (planetMatcher.matches()) {
                        system.addBody(convertToPlanet(line));
                    } else if (moonMatcher.matches()) {
                        system.addBody(convertToMoon(line));
                    } else if (cometMatcher.matches()) {
                        system.addBody(convertToComet(line));
                    } else {
                        System.err.println("Invalid entry: " + line);
                    }
                } catch (Exception e) {
                    System.err.println("Error processing line: " + line);
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        }
        return system;
    }

    // Conversion methods (unchanged logic)
    private static Star convertToStar(String line) {
        StringTokenizer tokens = new StringTokenizer(line, "\t");
        String name = tokens.nextToken().replaceAll("[\\[\\]]", "");
        String color = tokens.nextToken();
        int radius = Integer.parseInt(tokens.nextToken());
        int age = Integer.parseInt(tokens.nextToken());
        String parent = tokens.nextToken();
        return new Star(name, color, radius, parent, age);
    }

    private static Planet convertToPlanet(String line) {
        StringTokenizer tokens = new StringTokenizer(line, "\t");
        String name = tokens.nextToken().replaceAll("[\\[\\]]", "");
        String color = tokens.nextToken();
        int radius = Integer.parseInt(tokens.nextToken());
        double habitability = Double.parseDouble(tokens.nextToken());
        String parent = tokens.nextToken();
        return new Planet(name, color, radius, parent, habitability);
    }

    private static Moon convertToMoon(String line) {
        StringTokenizer tokens = new StringTokenizer(line, "\t");
        String name = tokens.nextToken().replaceAll("[\\[\\]]", "");
        String color = tokens.nextToken();
        int radius = Integer.parseInt(tokens.nextToken());
        String metal = tokens.nextToken();
        String parent = tokens.nextToken();
        return new Moon(name, color, radius, parent, metal);
    }

    private static Comet convertToComet(String line) {
        StringTokenizer tokens = new StringTokenizer(line, "\t");
        String name = tokens.nextToken().replaceAll("[\\[\\]]", "");
        String color = tokens.nextToken();
        int radius = Integer.parseInt(tokens.nextToken());
        String radiation = tokens.nextToken();
        String parent = tokens.nextToken();
        return new Comet(name, color, radius, parent, radiation);
    }
}