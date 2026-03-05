package creational;

public class Singleton {
    private static Singleton instance;
    private Singleton() {} // приватний конструктор

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
    public void showMessage() { System.out.println("Singleton працює!"); }
}