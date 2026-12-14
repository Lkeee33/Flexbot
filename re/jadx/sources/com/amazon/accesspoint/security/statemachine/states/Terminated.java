package com.amazon.accesspoint.security.statemachine.states;

import com.amazon.accesspoint.security.commons.utils.LoggerUtil;
import com.amazon.accesspoint.security.status.NetworkConnectionStatus;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes22.dex */
public class Terminated extends State {
    private static LoggerUtil log = LoggerUtil.getInstance();

    public static class TerminatedBuilder {
        public Terminated build() {
            return new Terminated();
        }

        public String toString() {
            return "Terminated.TerminatedBuilder()";
        }
    }

    public static TerminatedBuilder builder() {
        return new TerminatedBuilder();
    }

    @Override // com.amazon.accesspoint.security.statemachine.states.State
    public ListenableFuture<Void> networkDataChange(byte[] bArr) {
        log.debug("In Terminated State Ignoring the event");
        return null;
    }

    @Override // com.amazon.accesspoint.security.statemachine.states.State
    public ListenableFuture<Void> networkStateChange(NetworkConnectionStatus networkConnectionStatus) {
        log.debug("In Terminated State Ignoring the event");
        return null;
    }
}
