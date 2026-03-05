package creational;

public class Pizza {
    private String dough;
    private String sauce;

    public void setDough(String dough) { this.dough = dough; }
    public void setSauce(String sauce) { this.sauce = sauce; }

    public void show() { System.out.println("Піца з тістом: " + dough + " та соусом: " + sauce); }

    public static class Builder {
        private Pizza pizza = new Pizza();
        public Builder addDough(String d) { pizza.setDough(d); return this; }
        public Builder addSauce(String s) { pizza.setSauce(s); return this; }
        public Pizza build() { return pizza; }
    }
}