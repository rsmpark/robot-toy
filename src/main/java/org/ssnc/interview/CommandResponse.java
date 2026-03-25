package org.ssnc.interview;

public record CommandResponse(Status status, String message) {
    public enum Status {SUCCESS, REPORT, ERROR}

    public static CommandResponse success() {
        return new CommandResponse(Status.SUCCESS, "");
    }

    public static CommandResponse report(String msg) {
        return new CommandResponse(Status.REPORT, msg);
    }

    public static CommandResponse error(String msg) {
        return new CommandResponse(Status.ERROR, msg);
    }
}