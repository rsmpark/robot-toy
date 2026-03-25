package org.ssnc.interview;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RobotTest {

    private void assertRobotState(Robot robot, int expectedX, int expectedY, Direction expectedDirection) {
        assertTrue(robot.isPlaced(), "Robot should be placed");
        assertEquals(expectedX, robot.getX(), "Incorrect X coordinate");
        assertEquals(expectedY, robot.getY(), "Incorrect Y coordinate");
        assertEquals(expectedDirection, robot.getDirection(), "Incorrect direction");
    }

    @Test
    void testInitialState() {
        Robot robot = new Robot();
        assertFalse(robot.isPlaced(), "Robot should not be placed initially");
    }

    @Test
    void testPlace() {
        Robot robot = new Robot();
        robot.place(1, 2, Direction.NORTH);
        assertRobotState(robot, 1, 2, Direction.NORTH);
    }

    @Test
    void testMoveNorth() {
        Robot robot = new Robot();
        robot.place(0, 0, Direction.NORTH);
        robot.move();
        assertRobotState(robot, 0, 1, Direction.NORTH);
    }

    @Test
    void testMoveSouth() {
        Robot robot = new Robot();
        robot.place(2, 2, Direction.SOUTH);
        robot.move();
        assertRobotState(robot, 2, 1, Direction.SOUTH);
    }

    @Test
    void testMoveEast() {
        Robot robot = new Robot();
        robot.place(2, 2, Direction.EAST);
        robot.move();
        assertRobotState(robot, 3, 2, Direction.EAST);
    }

    @Test
    void testMoveWest() {
        Robot robot = new Robot();
        robot.place(2, 2, Direction.WEST);
        robot.move();
        assertRobotState(robot, 1, 2, Direction.WEST);
    }

    @Test
    void testRotateLeft() {
        Robot robot = new Robot();
        robot.place(0, 0, Direction.NORTH);
        
        robot.rotateLeft();
        assertRobotState(robot, 0, 0, Direction.WEST);
        
        robot.rotateLeft();
        assertRobotState(robot, 0, 0, Direction.SOUTH);
        
        robot.rotateLeft();
        assertRobotState(robot, 0, 0, Direction.EAST);
        
        robot.rotateLeft();
        assertRobotState(robot, 0, 0, Direction.NORTH);
    }

    @Test
    void testRotateRight() {
        Robot robot = new Robot();
        robot.place(0, 0, Direction.NORTH);
        
        robot.rotateRight();
        assertRobotState(robot, 0, 0, Direction.EAST);
        
        robot.rotateRight();
        assertRobotState(robot, 0, 0, Direction.SOUTH);
        
        robot.rotateRight();
        assertRobotState(robot, 0, 0, Direction.WEST);
        
        robot.rotateRight();
        assertRobotState(robot, 0, 0, Direction.NORTH);
    }

    @Test
    void testGetNextXAndY() {
        Robot robot = new Robot();
        robot.place(1, 1, Direction.EAST);
        assertEquals(2, robot.getNextX());
        assertEquals(1, robot.getNextY());

        robot.rotateRight();
        assertEquals(1, robot.getNextX());
        assertEquals(0, robot.getNextY());
    }
}
