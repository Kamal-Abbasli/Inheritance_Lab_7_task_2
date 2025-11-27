public class Fish extends Animal implements AnimalMove {
    private boolean isSaltWater;

    // Constructor 1: Default
    public Fish() {
        super();
        this.isSaltWater = false;
    }

    // Constructor 2: All parameters
    public Fish(String name, int age, double weight, boolean isSaltWater) {
        super(name, age, weight);
        this.isSaltWater = isSaltWater;
    }

    // Constructor 3: Some parameters
    public Fish(String name) {
        super(name);
        this.isSaltWater = true;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " (Fish) is swallowing plankton.");
    }

    @Override
    public void getVoice() {
        System.out.println(getName() + " (Fish) blubs silently.");
    }

    // Specific method
    public void swim() {
        System.out.println(getName() + " is swimming swiftly.");
    }

    // Accessors
    public boolean isSaltWater() { return isSaltWater; }
    public void setSaltWater(boolean saltWater) { isSaltWater = saltWater; }

    @Override
    public String toString() {
        return super.toString() + ", Fish{isSaltWater=" + isSaltWater + "}";
    }

}
