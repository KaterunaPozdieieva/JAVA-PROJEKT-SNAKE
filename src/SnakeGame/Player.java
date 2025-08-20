package SnakeGame;

import java.awt.Point;

public class Player {
    private Point position;

    public Player(Point position) {
        this.position = position;
    }

    public Point getPosition() {
        return position;
    }

    public void setPosition(Point position) {
        this.position = position;
    }
}