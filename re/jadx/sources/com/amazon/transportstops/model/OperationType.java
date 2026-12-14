package com.amazon.transportstops.model;

/* JADX INFO: loaded from: classes18.dex */
public class OperationType {
    public static final String DELIVERY = "DELIVERY";
    public static final String PICKUP = "PICKUP";
    public static final String RETURN = "RETURN";

    private OperationType() {
    }

    public static String[] values() {
        return new String[]{"PICKUP", "DELIVERY", "RETURN"};
    }
}
