package com.amazon.transportstops.model;

/* JADX INFO: loaded from: classes18.dex */
public class TransportVectorState {
    public static final String CANCELLED = "CANCELLED";
    public static final String CLOSED = "CLOSED";
    public static final String EXECUTING = "EXECUTING";
    public static final String OPEN = "OPEN";

    public static String[] values() {
        return new String[]{OPEN, EXECUTING, CLOSED, "CANCELLED"};
    }
}
