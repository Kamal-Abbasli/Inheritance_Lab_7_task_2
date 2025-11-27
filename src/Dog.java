public class Dog extends Mammal implements AnimalBehaviour {
    private String breed;

    // Constructor 1: Default
    public Dog() {
        super();
        this.breed = "Mixed";
    }

    // Constructor 2: All parameters
    public Dog(String name, int age, double weight, String furColor, String breed) {
        super(name, age, weight, furColor);
        this.breed = breed;
    }

    // Constructor 3: Some parameters
    public Dog(String name, String breed) {
        super(name, "Unknown Color");
        this.breed = breed;
    }

    @Override
    public void eat() {
        System.out.println(getName() + " (Dog) is eating kibble.");
    }

    @Override
    public void getVoice() {
        System.out.println(getName() + " (Dog) barks: Woof!");
    }

    // Specific method
    public void performTrick() {
        System.out.println(getName() + " is rolling over.");
    }

    // Accessors
    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }

    @Override
    public String toString() {
        return super.toString() + ", Dog{breed='" + breed + "'}";
    }

    @Override
    public void sleep() {
    System.out.println(getName() + " is sleeping.");
    }
    @Override
    public void move() {
        System.out.println("Dog : "+ getName() + " is running around.");
    }
}