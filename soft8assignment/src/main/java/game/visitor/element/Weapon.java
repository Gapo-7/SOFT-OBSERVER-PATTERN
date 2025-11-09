package game.visitor.element;

import game.visitor.visitor.GameItemVisitor;

public class Weapon implements GameItem {
    private final String name;
    private final double weight;
    private final int damage;
    private final int price;

    public Weapon(String name, double weight, int damage, int price) {
        this.name = name;
        this.weight = weight;
        this.damage = damage;
        this.price = price;
    }

    public int getDamage() { return damage; }

    @Override
    public String getName() { return name; }

    @Override
    public double getWeight() { return weight; }

    @Override
    public int getPrice() { return price; }

    @Override
    public void accept(GameItemVisitor visitor) {
        visitor.visitWeapon(this);
    }
}
