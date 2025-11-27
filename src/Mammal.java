public class Mammal extends Animal implements AnimalMove {
    private String furColor;

    // Constructor 1: Default
    public Mammal() {
        super();
        this.furColor = "Brown";
    }

    // Constructor 2: All parameters
    public Mammal(String name, int age, double weight, String furColor) {
        super(name, age, weight);
        this.furColor = furColor;
    }

    // Constructor 3: Some parameters
    public Mammal(String name, String furColor) {
        super(name);
        this.furColor = furColor;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " (Mammal) is chewing food.");
    }

    @Override
    public void getVoice() {
        System.out.println(getName() + " (Mammal) makes a grunt.");
    }

    // Specific method
    public void run() {
        System.out.println(getName() + " is running on four legs.");
    }

    // Accessors
    public String getFurColor() { return furColor; }
    public void setFurColor(String furColor) { this.furColor = furColor; }

    @Override
    public String toString() {
        return super.toString() + ", Mammal{furColor='" + furColor + "'}";
    }
}