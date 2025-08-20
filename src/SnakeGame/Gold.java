package SnakeGame;

import java.awt.Point;

public class Gold {
    private Point position;
    private boolean collected = false;

    public Gold(Point position) {
        this.position = position;
    }

    public Point getPosition() {
        return position;
    }

    public boolean isCollected() {
        return collected;
    }

    public void setCollected(boolean collected) {
        this.collected = collected;
    }
}