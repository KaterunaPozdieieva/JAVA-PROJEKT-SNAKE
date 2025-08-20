package SnakeGame;

import java.awt.Point;

public class Door {
    private Point position;

    public Door(Point position) {
        this.position = position;
    }

    public Point getPosition() {
        return position;
    }
}