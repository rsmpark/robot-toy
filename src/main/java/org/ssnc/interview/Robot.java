package org.ssnc.interview;

public class Robot {
    private int x;
    private int y;
    private Direction direction;
    private boolean placed = false;

    public void place(int x, int y, Direction direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.placed = true;
    }

    public boolean isPlaced() {
        return placed;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Direction getDirection() {
        return direction;
    }

    public int getNextX() {
        return x + direction.getDx();
    }

    public int getNextY() {
        return y + direction.getDy();
    }

    public void move() {
        if (placed) {
            this.x = getNextX();
            this.y = getNextY();
        }
    }

    public void rotateLeft() {
        if (placed) direction = direction.rotateLeft();
    }

    public void rotateRight() {
        if (placed) direction = direction.rotateRight();
    }
}