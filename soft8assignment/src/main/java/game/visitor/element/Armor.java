package game.visitor.element;

import game.visitor.visitor.GameItemVisitor;

public class Armor implements GameItem {
    private final String name;
    private final double weight;
    private final int defense;
    private final int price;

    public Armor(String name, double weight, int defense, int price) {
        this.name = name;
        this.weight = weight;
        this.defense = defense;
        this.price = price;
    }

    public int getDefense() { return defense; }

    @Override
    public String getName() { return name; }

    @Override
    public double getWeight() { return weight; }

    @Override
    public int getPrice() { return price; }

    @Override
    public void accept(GameItemVisitor visitor) {
        visitor.visitArmor(this);
    }
}
