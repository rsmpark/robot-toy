package org.ssnc.interview;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RobotIntegrationTest {

    private Robot robot;
    private Table table;
    private CommandProcessor processor;

    @BeforeEach
    void setUp() {
        robot = new Robot();
        table = new Table(5, 5);
        processor = new CommandProcessor(robot, table);
    }

    @Test
    void testExample1() {
        processor.processCommand("PLACE 0,0,NORTH");
        processor.processCommand("MOVE");
        CommandResponse response = processor.processCommand("REPORT");
        assertEquals("0, 1, NORTH", response.message());
    }

    @Test
    void testExample2() {
        processor.processCommand("PLACE 0,0,NORTH");
        processor.processCommand("LEFT");
        CommandResponse response = processor.processCommand("REPORT");
        assertEquals("0, 0, WEST", response.message());
    }

    @Test
    void testExample3() {
        processor.processCommand("PLACE 1,2,EAST");
        processor.processCommand("MOVE");
        processor.processCommand("MOVE");
        processor.processCommand("LEFT");
        processor.processCommand("MOVE");
        CommandResponse response = processor.processCommand("REPORT");
        assertEquals("3, 3, NORTH", response.message());
    }
}
