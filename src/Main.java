public class Main {
    public static void main(String[] args) {
        Animal[] animals = new Animal[6];



        animals[0] = new Mammal("Generic Bear", 5, 200.5, "Brown");

        animals[1] = new Dog("Buddy", "Golden Retriever");

        animals[2] = new Bird();
        animals[2].setName("Tweety"); // Setting name manually

        animals[3] = new Pigeon("Percy", 2, 0.5, "Grey", "Rock Dove");

        animals[4] = new Fish();
        animals[4].setName("Goldie");

        animals[5] = new Blowfish("Puff", 15);

        System.out.println("--- Animal Details and Methods ---");

        for (Animal animal : animals) {
            System.out.println(animal.toString());
            animal.eat();
            animal.getVoice();
        }

        AnimalBehaviour[] animalBehaviours = new AnimalBehaviour[3];

        animalBehaviours[0] = new Dog("Max", "Bulldog");
        animalBehaviours[1] = new Pigeon("Polly", "Homing Pigeon");
        animalBehaviours[2] = new Blowfish("Spike", 10);

       AnimalMove[] animalMoves = new AnimalMove[3];

        animalMoves[0] = new Fish("Nemo");
        animalMoves[1] = new Pigeon("Sky", "Rock Pigeon");
        animalMoves[2] = new Blowfish("Bubbles", 12);

        for (AnimalMove animalMove : animalMoves) {
            animalMove.move();
        }

        for (AnimalBehaviour animalBehaviour : animalBehaviours) {
            animalBehaviour.sleep();
        }

    }
}