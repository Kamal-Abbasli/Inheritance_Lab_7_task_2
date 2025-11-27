public class Bird extends Animal implements AnimalMove {
    private String featherColor;

    // Constructor 1: Default
    public Bird() {
        super();
        this.featherColor = "White";
    }

    // Constructor 2: All parameters
    public Bird(String name, int age, double weight, String featherColor) {
        super(name, age, weight);
        this.featherColor = featherColor;
    }

    // Constructor 3: Some parameters
    public Bird(String name, String featherColor) {
        super(name);
        this.featherColor = featherColor;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " (Bird) is pecking at seeds.");
    }

    @Override
    public void getVoice() {
        System.out.println(getName() + " (Bird) chirps.");
    }

    // Specific method
    public void fly() {
        System.out.println(getName() + " is flying high in the sky.");
    }

    // Accessors
    public String getFeatherColor() { return featherColor; }
    public void setFeatherColor(String featherColor) { this.featherColor = featherColor; }

    @Override
    public String toString() {
        return super.toString() + ", Bird{featherColor='" + featherColor + "'}";
    }
}
