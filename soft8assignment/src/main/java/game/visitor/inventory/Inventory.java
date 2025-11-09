package game.visitor.inventory;

import game.visitor.element.GameItem;
import game.visitor.visitor.GameItemVisitor;
import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private final List<GameItem> items = new ArrayList<>();

    public void addItem(GameItem item) {
        items.add(item);
    }

    public void showAll(GameItemVisitor visitor) {
        for (GameItem item : items) {
            item.accept(visitor);
        }
    }
}
