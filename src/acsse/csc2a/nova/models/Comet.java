package acsse.csc2a.nova.models;

/**
 * Class representing a comet
 * @author Mavundla S
 */
public class Comet extends CelestialBody {
    private String radiation;

    /**
     * Creates a new comet
     * @param name Comet name
     * @param color Display color
     * @param radius Radius in thousands of kilometers
     * @param parentName Parent star
     * @param radiation Radiation level
     */
    public Comet(String name, String color, int radius, String parentName, String radiation) {
        super(name, color, radius, parentName);
        this.radiation = radiation;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Radiation: %s", radiation);
    }

    /** @return Radiation level */
    public String getRadiation() {
    	return radiation;
    	}
}