package game.visitor.visitor;

import game.visitor.element.Armor;
import game.visitor.element.Potion;
import game.visitor.element.Weapon;

public interface GameItemVisitor {
    void visitWeapon(Weapon weapon);
    void visitArmor(Armor armor);
    void visitPotion(Potion potion);
}
