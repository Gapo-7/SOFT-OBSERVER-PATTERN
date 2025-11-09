package game.visitor.visitor;

import game.visitor.element.*;

public class BuffVisitor implements GameItemVisitor {
    @Override
    public void visitWeapon(Weapon weapon) {
        System.out.println("⚔ Buffed weapon: +" + (weapon.getDamage() * 0.2) + " damage");
    }

    @Override
    public void visitArmor(Armor armor) {
        System.out.println("🛡 Reinforced armor: +" + (armor.getDefense() * 0.15) + " defense");
    }

    @Override
    public void visitPotion(Potion potion) {
        System.out.println("🧪 Enhanced potion: +" + (potion.getHealingPower() * 0.3) + " healing power");
    }
}
