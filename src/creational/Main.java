package creational;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        System.out.println("--- Лабораторна робота №1 ---");

        // 1. Singleton
        Singleton.getInstance().showMessage();

        // 2. Factory Method
        AnimalFactory AnimalFactory = new AnimalFactory();
        AnimalFactory.createAnimal().speak();

        // 3. Abstract Factory
        FurnitureFactory furnitureFactory = new ModernFurnitureFactory();
        furnitureFactory.createChair().sitOn();

        // 4. Builder
        Pizza pizza = new Pizza.Builder().addDough("Тонке").addSauce("Томатний").build();
        pizza.show();

        // 5. Prototype
        Sheep original = new Sheep("Доллі");
        Sheep clone = (Sheep) original.clone();
        clone.setName("Клон Доллі");
        original.show();
        clone.show();

        // 6. Object Pool
        ObjectPool pool = new ObjectPool();
        String obj = pool.acquire();
        System.out.println("Взяли з пулу: " + obj);
        pool.release(obj);
        System.out.println("Об'єкт повернуто в пул.");
    }
}