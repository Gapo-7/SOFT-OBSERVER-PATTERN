package game.visitor.element;

import game.visitor.visitor.GameItemVisitor;

public interface GameItem {
    String getName();
    double getWeight();
    int getPrice();

    void accept(GameItemVisitor visitor);
}
