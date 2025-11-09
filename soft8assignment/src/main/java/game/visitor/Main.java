package game.visitor;

import game.visitor.element.Armor;
import game.visitor.element.Potion;
import game.visitor.element.Weapon;
import game.visitor.inventory.Inventory;
import game.visitor.visitor.BuffVisitor;
import game.visitor.visitor.PriceVisitor;
import game.visitor.visitor.RenderVisitor;

public class Main {
    public static void main(String[] args) {
        // Создаём инвентарь
        Inventory inventory = new Inventory();

        // Добавляем разные предметы
        inventory.addItem(new Weapon("Dragon Slayer", 5.4, 80, 1200));
        inventory.addItem(new Armor("Steel Chestplate", 7.8, 60, 850));
        inventory.addItem(new Potion("Mega Health Potion", 0.5, 100, 200));
        inventory.addItem(new Weapon("Elf Bow", 2.1, 45, 600));
        inventory.addItem(new Potion("Small Mana Potion", 0.3, 40, 90));

        // 1) Рендерим (визуализируем) все предметы
        System.out.println("=== 🎨 Rendering all items ===");
        RenderVisitor renderVisitor = new RenderVisitor();
        inventory.showAll(renderVisitor);

        // 2) Применяем баффы (усиления)
        System.out.println("\n=== ⚡ Applying buffs to all items ===");
        BuffVisitor buffVisitor = new BuffVisitor();
        inventory.showAll(buffVisitor);

        // 3) Считаем общую стоимость
        System.out.println("\n=== 💰 Calculating total price of inventory ===");
        PriceVisitor priceVisitor = new PriceVisitor();
        inventory.showAll(priceVisitor);
        System.out.println("Total price: " + priceVisitor.getTotalPrice() + " gold");
    }
}
