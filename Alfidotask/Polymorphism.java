
class Animal {

    public void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {

    @Override
    public void sound() {
        System.out.println("Dog barks");
    }
}

public class Polymorphism {

    public static void main(String[] args) {

        Animal a = new Dog();

        a.sound();
    }
}


    

