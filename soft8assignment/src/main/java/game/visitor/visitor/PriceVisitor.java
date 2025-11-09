package game.visitor.visitor;

import game.visitor.element.*;

public class PriceVisitor implements GameItemVisitor {
    private int totalPrice = 0;

    @Override
    public void visitWeapon(Weapon weapon) {
        totalPrice += weapon.getPrice();
    }

    @Override
    public void visitArmor(Armor armor) {
        totalPrice += armor.getPrice();
    }

    @Override
    public void visitPotion(Potion potion) {
        totalPrice += potion.getPrice();
    }

    public int getTotalPrice() {
        return totalPrice;
    }
}
