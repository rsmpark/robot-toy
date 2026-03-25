package org.ssnc.interview;

public enum Direction {
    NORTH(0, 1),
    EAST(1, 0),
    SOUTH(0, -1),
    WEST(-1, 0);

    private final int dx;
    private final int dy;

    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public Direction rotateLeft() {
        return values()[(this.ordinal() + 3) % 4];
    }

    public Direction rotateRight() {
        return values()[(this.ordinal() + 1) % 4];
    }

    public int getDx() {
        return dx;
    }

    public int getDy() {
        return dy;
    }
}