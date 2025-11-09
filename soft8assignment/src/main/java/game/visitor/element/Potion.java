package game.visitor.element;

import game.visitor.visitor.GameItemVisitor;

public class Potion implements GameItem {
    private final String name;
    private final double weight;
    private final int healingPower;
    private final int price;

    public Potion(String name, double weight, int healingPower, int price) {
        this.name = name;
        this.weight = weight;
        this.healingPower = healingPower;
        this.price = price;
    }

    public int getHealingPower() { return healingPower; }

    @Override
    public String getName() { return name; }

    @Override
    public double getWeight() { return weight; }

    @Override
    public int getPrice() { return price; }

    @Override
    public void accept(GameItemVisitor visitor) {
        visitor.visitPotion(this);
    }
}
