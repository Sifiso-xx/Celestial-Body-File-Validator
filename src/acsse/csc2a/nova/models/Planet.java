package acsse.csc2a.nova.models;

/**
 * Class representing a planet
 * @author Mavundla S
 */
public class Planet extends CelestialBody {
    private double habitability;

    /**
     * Creates a new planet
     * @param name Planet name
     * @param color Display color
     * @param radius Radius in thousands of kilometers
     * @param parentName Parent star
     * @param habitability Habitability percentage (0.0-1.0)
     */
    public Planet(String name, String color, int radius, String parentName, double habitability) {
        super(name, color, radius, parentName);
        this.habitability = habitability;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Habitability: %.1f%%", habitability * 100);
    }

    /** @return Habitability percentage (0-100%) */
    public double getHabitability() { 
    	return habitability; 
    	}
}