package acsse.csc2a.nova.models;

/**
 * Class representing a star
 * @author Mavundla S
 */
public class Star extends CelestialBody {
    private int age;

    /**
     * Creates a new star
     * @param name Star name
     * @param color Display color
     * @param radius Radius in thousands of kilometers
     * @param parentName Parent body (usually "None")
     * @param age Age in millions of years
     */
    public Star(String name, String color, int radius, String parentName, int age) {
        super(name, color, radius, parentName);
        this.age = age;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Age: %,d million yrs", age);
    }

    /** @return Star's age in millions of years */
    public int getAge() {
    	return age; 
    	}
}