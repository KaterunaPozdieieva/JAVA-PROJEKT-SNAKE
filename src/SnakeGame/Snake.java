package SnakeGame;

import java.awt.Point;

public class Snake {
    private Point position;

    public Snake(Point position) {
        this.position = position;
    }

    public Point getPosition() {
        return position;
    }

    public void setPosition(Point position) {
        this.position = position;
    }
}
