public interface AnimalMove {
    // Default method with general info
    default void move() {
        System.out.println(this.getClass().getSimpleName() + " is moving (General movement).");
    }
}
