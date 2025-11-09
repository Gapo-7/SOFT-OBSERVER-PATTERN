package game.visitor.visitor;

import game.visitor.element.*;

public class RenderVisitor implements GameItemVisitor {
    @Override
    public void visitWeapon(Weapon weapon) {
        System.out.println("⚔ Weapon: " + weapon.getName() +
                " | Damage: " + weapon.getDamage() +
                " | Weight: " + weapon.getWeight() +
                "kg | Price: " + weapon.getPrice());
    }

    @Override
    public void visitArmor(Armor armor) {
        System.out.println("🛡 Armor: " + armor.getName() +
                " | Defense: " + armor.getDefense() +
                " | Weight: " + armor.getWeight() +
                "kg | Price: " + armor.getPrice());
    }

    @Override
    public void visitPotion(Potion potion) {
        System.out.println("🧪 Potion: " + potion.getName() +
                " | Heal: " + potion.getHealingPower() +
                " | Weight: " + potion.getWeight() +
                "kg | Price: " + potion.getPrice());
    }
}
