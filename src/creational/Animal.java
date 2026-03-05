package creational;

interface Animal { void speak(); }

class Dog implements Animal {
    public void speak() { System.out.println("Гав-гав!"); }
}

class AnimalFactory {
    public Animal createAnimal() { return new Dog(); }
}