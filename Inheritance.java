class Animal {
    void move() {
        System.out.println("Animal moves");
    }

    void makeSound() {
        System.out.println("Animal makes sound");
    }
}

class Bird extends Animal {

    void move() {
        System.out.println("Bird flies");
    }


    void makeSound() {
        System.out.println("Bird chirps");
    }
}

class Panthera extends Animal {

    void move() {
        System.out.println("Panthera walks");
    }


    void makeSound() {
        System.out.println("Panthera roars");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Bird b = new Bird();
        Panthera p = new Panthera();

        b.move();
        b.makeSound();

        p.move();
        p.makeSound();
    }
}