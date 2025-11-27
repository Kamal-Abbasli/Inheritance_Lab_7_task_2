public class Blowfish extends Fish implements AnimalBehaviour, AnimalMove {
    private int diameter;

    // Constructor 1: Default
    public Blowfish() {
        super();
        this.diameter = 10;
    }

    // Constructor 2: All parameters
    public Blowfish(String name, int age, double weight, boolean isSaltWater, int diameter) {
        super(name, age, weight, isSaltWater);
        this.diameter = diameter;
    }

    // Constructor 3: Some parameters
    public Blowfish(String name, int diameter) {
        super(name);
        this.diameter = diameter;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " (Blowfish) is crunching on coral.");
    }

    @Override
    public void getVoice() {
        System.out.println(getName() + " (Blowfish) clicks.");
    }

    // Specific method
    public void inflate() {
        System.out.println(getName() + " puffed up to " + diameter + "cm diameter!");
    }

    // Accessors
    public int getDiameter() { return diameter; }
    public void setDiameter(int diameter) { this.diameter = diameter; }

    @Override
    public String toString() {
        return super.toString() + ", Blowfish{diameter=" + diameter + "}";
    }

    @Override
    public void sleep() {
        System.out.println(getName() + " is sleeping.");
    }

    @Override
    public void move() {
        System.out.println("Blowfish : "+ getName() + " is swimming around.");
    }
}
