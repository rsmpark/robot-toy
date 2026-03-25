package org.ssnc.interview;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ToyRobotApp {
    public static void main(String[] args) {
        CommandProcessor processor = new CommandProcessor(new Robot(), new Table(5, 5));
        Scanner scanner = null;

        try {
            if (args.length > 0) {
                File file = new File(args[0]);
                scanner = new Scanner(file);
                System.out.println("Processing commands from file: " + args[0]);
            } else {
                scanner = new Scanner(System.in);
                System.out.println("Toy Robot Simulator Ready");
                System.out.println("Enter commands (Type EXIT to quit): ");
            }

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (line.equalsIgnoreCase("EXIT")) break;

                CommandResponse res = processor.processCommand(line);

                if (res.status() == CommandResponse.Status.REPORT) {
                    System.out.println("Output: " + res.message());
                } else if (res.status() == CommandResponse.Status.ERROR) {
                    System.out.println(res.message());
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: The file '" + args[0] + "' was not found");
        } finally {
            if (scanner != null) {
                scanner.close();
            }
        }
    }
}