
import acsse.csc2a.nova.file.CelestialBodyFileReader;
import acsse.csc2a.nova.models.SolarSystem;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        File file = new File("data/heliocentric_system.txt");
        SolarSystem system = CelestialBodyFileReader.readSolarSystemFile(file);
        System.out.println(system);
        Tester.test();
    }
}
