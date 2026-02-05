package acsse.csc2a.nova.models;

/**
 * Class representing a moon
 * @author Mavundla S
 */
public class Moon extends CelestialBody {
    private String metal;

    /**
     * Creates a new moon
     * @param name Moon name
     * @param color Display color
     * @param radius Radius in thousands of kilometers
     * @param parentName Parent planet
     * @param metal Primary metal composition
     */
    public Moon(String name, String color, int radius, String parentName, String metal) {
        super(name, color, radius, parentName);
        this.metal = metal;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Metal: %s", metal);
    }

    /** @return Primary metal composition */
    public String getMetal() {
    	return metal; 
    	}
}