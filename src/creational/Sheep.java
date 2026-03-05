package creational;

public class Sheep implements Cloneable {
    private String name;
    public Sheep(String name) { this.name = name; }
    public void setName(String name) { this.name = name; }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
    public void show() { System.out.println("Вівця: " + name); }
}