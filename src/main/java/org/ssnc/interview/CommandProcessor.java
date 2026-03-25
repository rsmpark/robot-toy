package org.ssnc.interview;

public class CommandProcessor {
    private final Robot robot;
    private final Table table;

    public CommandProcessor(Robot robot, Table table) {
        this.robot = robot;
        this.table = table;
    }

    public CommandResponse processCommand(String rawInput) {
        if (rawInput == null || rawInput.isBlank()) {
            return CommandResponse.error("Empty command received");
        }

        String input = rawInput.trim().toUpperCase();
        String[] parts = input.split("\\s+");
        String command = parts[0];

        try {
            if (command.equals("PLACE")) return handlePlace(input);

            if (!robot.isPlaced()) {
                return CommandResponse.error("Robot not placed: use PLACE X,Y,F first");
            }

            return switch (command) {
                case "MOVE" -> handleMove();
                case "LEFT" -> {
                    robot.rotateLeft();
                    yield CommandResponse.success();
                }
                case "RIGHT" -> {
                    robot.rotateRight();
                    yield CommandResponse.success();
                }
                case "REPORT" -> CommandResponse.report(formatReport());
                default -> CommandResponse.error("Unknown command: " + command);
            };
        } catch (Exception e) {
            return CommandResponse.error("Processing error: " + e.getMessage());
        }
    }

    private String formatReport() {
        return String.format("%d, %d, %s", robot.getX(), robot.getY(), robot.getDirection());
    }

    private CommandResponse handlePlace(String input) {
        try {
            String args = input.replace("PLACE", "").trim();
            String[] params = args.split(",");
            int x = Integer.parseInt(params[0].trim());
            int y = Integer.parseInt(params[1].trim());
            Direction dir = Direction.valueOf(params[2].trim());

            if (table.isValidPosition(x, y)) {
                robot.place(x, y, dir);
                return CommandResponse.success();
            }
            return CommandResponse.error("PLACE ignored: Out of bounds");
        } catch (Exception e) {
            return CommandResponse.error("Invalid PLACE format");
        }
    }

    private CommandResponse handleMove() {
        if (table.isValidPosition(robot.getNextX(), robot.getNextY())) {
            robot.move();
            return CommandResponse.success();
        }
        return CommandResponse.error("MOVE ignored: Edge reached");
    }
}