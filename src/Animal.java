public abstract class Animal implements AnimalMove {
        private String name;
        private int age;
        private double weight;

        // Constructor 1: Default
        public Animal() {
            this.name = "Unknown";
            this.age = 0;
            this.weight = 0.0;
        }

        // Constructor 2: All parameters
        public Animal(String name, int age, double weight) {
            this.name = name;
            this.age = age;
            this.weight = weight;
        }

        // Constructor 3: Some parameters (Name only)
        public Animal(String name) {
            this.name = name;
            this.age = 1;
            this.weight = 1.0;
        }

        // Abstract methods
        public abstract void eat();
        public abstract void getVoice();

        // Accessors (Getters and Setters)
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public int getAge() { return age; }
        public void setAge(int age) { this.age = age; }

        public double getWeight() { return weight; }
        public void setWeight(double weight) { this.weight = weight; }

        @Override
        public String toString() {
            return "Animal{name='" + name + "', age=" + age + ", weight=" + weight + "}";
        }
    }

