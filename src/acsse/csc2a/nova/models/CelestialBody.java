package acsse.csc2a.nova.models;

/**
 * Abstract class representing a celestial body
 * @author Mavundla S
 */
public abstract class CelestialBody {
    protected String name;
    protected String color;
    protected int radius;
    protected String parentName;

    /**
     * Creates a celestial body
     * @param name Name of the body
     * @param color Display color
     * @param radius Radius in kilometers
     * @param parentName Name of parent body (or "None")
     */
    public CelestialBody(String name, String color, int radius, String parentName) {
        this.name = name;
        this.color = color;
        this.radius = radius;
        this.parentName = parentName;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | Radius: %,dkm | Orbiting: %s",
            this.getClass().getSimpleName().toUpperCase(),
            name,
            radius * 1000, // Convert to actual kilometers
            parentName
        );
    }

    // Getters/setters with JavaDoc comments
    /** @return Name of the celestial body */
    public String getName() {
    	return name; 
    	}
    
    /** @param name New name */
    public void setName(String name) { 
    	this.name = name;
    	}
    
    /** @return Display color */
    public String getColor() { 
    	return color;
    	}
    
    /** @param color New color */
    public void setColor(String color) { 
    	this.color = color; 
    	}
    
    /** @return Radius in thousands of kilometers */
    public int getRadius() { 
    	return radius; 
    	}
    
    /** @param radius New radius */
    public void setRadius(int radius) {
    	this.radius = radius; 
    	}
    
    /** @return Parent body name */
    public String getParentName() {
    	return parentName; 
    	}
    
    /** @param parentName New parent name */
    public void setParentName(String parentName) {
    	this.parentName = parentName; 
    	}
}