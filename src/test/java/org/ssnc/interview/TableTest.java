package org.ssnc.interview;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TableTest {

    @Test
    void testValidPosition() {
        Table table = new Table(5, 5);
        assertTrue(table.isValidPosition(0, 0));
        assertTrue(table.isValidPosition(4, 4));
        assertTrue(table.isValidPosition(2, 3));
    }

    @Test
    void testInvalidPosition() {
        Table table = new Table(5, 5);
        assertFalse(table.isValidPosition(-1, 0));
        assertFalse(table.isValidPosition(0, -1));
        assertFalse(table.isValidPosition(5, 0));
        assertFalse(table.isValidPosition(0, 5));
    }
}
