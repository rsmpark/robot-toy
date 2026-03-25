package org.ssnc.interview;

public class Table {
    private final int columns;
    private final int rows;

    public Table(int columns, int rows) {
        this.columns = columns;
        this.rows = rows;
    }

    public boolean isValidPosition(int x, int y) {
        return x >= 0 && x < columns && y >= 0 && y < rows;
    }
}