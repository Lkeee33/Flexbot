package com.amazon.accesspoint.security.exception;

/* JADX INFO: loaded from: classes22.dex */
public class CommandExecutionException extends Exception {
    private CommandExecutionFailureReason failureReason;

    public enum CommandExecutionFailureReason {
        IOT_DEVICE_ERROR,
        CHALLENGE_TIME_OUT
    }

    public CommandExecutionException(String str, CommandExecutionFailureReason commandExecutionFailureReason) {
        super(str);
        this.failureReason = commandExecutionFailureReason;
    }

    public CommandExecutionException(String str, Throwable th, CommandExecutionFailureReason commandExecutionFailureReason) {
        super(str, th);
        this.failureReason = commandExecutionFailureReason;
    }

    public CommandExecutionFailureReason getFailureReason() {
        return this.failureReason;
    }
}
