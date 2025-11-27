public class Pigeon extends Bird implements AnimalBehaviour, AnimalMove {
    private String species;

    // Constructor 1: Default
    public Pigeon() {
        super();
        this.species = "City Pigeon";
    }

    // Constructor 2: All parameters
    public Pigeon(String name, int age, double weight, String featherColor, String species) {
        super(name, age, weight, featherColor);
        this.species = species;
    }

    // Constructor 3: Some parameters
    public Pigeon(String name, String species) {
        super(name, "Grey");
        this.species = species;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " (Pigeon) is eating bread crumbs.");
    }

    @Override
    public void getVoice() {
        System.out.println(getName() + " (Pigeon) coos: Coo coo!");
    }

    // Specific method
    public void bobHead() {
        System.out.println(getName() + " is bobbing its head while walking.");
    }

    // Accessors
    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }

    @Override
    public String toString() {
        return super.toString() + ", Pigeon{species='" + species + "'}";
    }

    @Override
    public void sleep() {
        System.out.println(getName() + " is sleeping.");
    }

    @Override
    public void move() {
        System.out.println("Pigeon : "+ getName() + " is flying around.");
    }
}
