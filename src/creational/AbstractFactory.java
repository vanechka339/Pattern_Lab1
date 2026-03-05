package creational;

interface Chair { void sitOn(); }
class ModernChair implements Chair { public void sitOn() { System.out.println("Сидимо на модерновому стільці"); } }

interface FurnitureFactory { Chair createChair(); }
class ModernFurnitureFactory implements FurnitureFactory {
    public Chair createChair() { return new ModernChair(); }
}