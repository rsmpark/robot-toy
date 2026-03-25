package org.ssnc.interview;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CommandProcessorTest {

    @Mock
    private Robot robot;
    @Mock
    private Table table;
    
    private CommandProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new CommandProcessor(robot, table);
    }

    @Test
    void testProcessCommand_EmptyInput() {
        CommandResponse response = processor.processCommand("");
        assertEquals(CommandResponse.Status.ERROR, response.status());
        assertEquals("Empty command received", response.message());
    }

    @Test
    void testProcessCommand_RobotNotPlaced() {
        when(robot.isPlaced()).thenReturn(false);
        CommandResponse response = processor.processCommand("MOVE");
        assertEquals(CommandResponse.Status.ERROR, response.status());
        assertEquals("Robot not placed: use PLACE X,Y,F first", response.message());
    }

    @Test
    void testHandlePlace_Valid() {
        when(table.isValidPosition(1, 2)).thenReturn(true);
        CommandResponse response = processor.processCommand("PLACE 1,2,NORTH");
        
        assertEquals(CommandResponse.Status.SUCCESS, response.status());
        verify(robot).place(1, 2, Direction.NORTH);
    }

    @Test
    void testHandlePlace_InvalidPosition() {
        when(table.isValidPosition(5, 5)).thenReturn(false);
        CommandResponse response = processor.processCommand("PLACE 5,5,NORTH");
        
        assertEquals(CommandResponse.Status.ERROR, response.status());
        assertEquals("PLACE ignored: Out of bounds", response.message());
        verify(robot, never()).place(anyInt(), anyInt(), any());
    }

    @Test
    void testHandleMove_Valid() {
        when(robot.isPlaced()).thenReturn(true);
        when(robot.getNextX()).thenReturn(1);
        when(robot.getNextY()).thenReturn(2);
        when(table.isValidPosition(1, 2)).thenReturn(true);
        
        CommandResponse response = processor.processCommand("MOVE");
        
        assertEquals(CommandResponse.Status.SUCCESS, response.status());
        verify(robot).move();
    }

    @Test
    void testHandleMove_Invalid() {
        when(robot.isPlaced()).thenReturn(true);
        when(robot.getNextX()).thenReturn(0);
        when(robot.getNextY()).thenReturn(5);
        when(table.isValidPosition(0, 5)).thenReturn(false);
        
        CommandResponse response = processor.processCommand("MOVE");
        
        assertEquals(CommandResponse.Status.ERROR, response.status());
        assertEquals("MOVE ignored: Edge reached", response.message());
        verify(robot, never()).move();
    }

    @Test
    void testHandleLeft() {
        when(robot.isPlaced()).thenReturn(true);
        processor.processCommand("LEFT");
        verify(robot).rotateLeft();
    }

    @Test
    void testHandleRight() {
        when(robot.isPlaced()).thenReturn(true);
        processor.processCommand("RIGHT");
        verify(robot).rotateRight();
    }

    @Test
    void testHandleReport() {
        when(robot.isPlaced()).thenReturn(true);
        when(robot.getX()).thenReturn(3);
        when(robot.getY()).thenReturn(4);
        when(robot.getDirection()).thenReturn(Direction.SOUTH);
        
        CommandResponse response = processor.processCommand("REPORT");
        
        assertEquals(CommandResponse.Status.REPORT, response.status());
        assertEquals("3, 4, SOUTH", response.message());
    }
}
