package Session09;

class Animal {
    public void sound() {
        System.out.println("Âm thanh");
    }
}

class Dog extends Animal {
    public void bark() {
        System.out.println("Gâu gâu");
    }
}

public class bai4 {
    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.sound();

        if (animal instanceof Dog) {
            ((Dog) animal).bark();
        }
    }
}
