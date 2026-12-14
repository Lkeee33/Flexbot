package com.amazon.camel.droid.fragmentation.model;

/* JADX INFO: loaded from: classes23.dex */
public final class FragmentationConstants {
    public static final long MAX_MESSAGE_ID;
    public static final Integer MAX_MESSAGE_SIZE;
    public static final Integer MESSAGE_ID_LENGTH_IN_BITS;
    public static final Integer MESSAGE_SIZE_LENGTH_IN_BYTES;
    public static final Integer MESSAGE_SIZE_OFFSET;
    public static final Integer PAYLOAD_TYPE_LENGTH_IN_BITS;
    public static final Integer PREAMBLE_LENGTH_IN_BITS;
    public static final Integer PREAMBLE_LENGTH_IN_BYTES;
    public static final Integer PREAMBLE_MESSAGE_ID_MASK;
    public static final Integer PREAMBLE_OFFSET = 0;

    static {
        Integer num = 1;
        PREAMBLE_LENGTH_IN_BYTES = num;
        Integer num2 = 4;
        PAYLOAD_TYPE_LENGTH_IN_BITS = num2;
        Integer num3 = 3;
        MESSAGE_SIZE_LENGTH_IN_BYTES = num3;
        MESSAGE_SIZE_OFFSET = num;
        Integer numValueOf = Integer.valueOf(num.intValue() * 8);
        PREAMBLE_LENGTH_IN_BITS = numValueOf;
        Integer numValueOf2 = Integer.valueOf(numValueOf.intValue() - num2.intValue());
        MESSAGE_ID_LENGTH_IN_BITS = numValueOf2;
        MAX_MESSAGE_SIZE = Integer.valueOf(((int) Math.pow(2.0d, num3.intValue() * 8)) - 1);
        PREAMBLE_MESSAGE_ID_MASK = Integer.valueOf(((int) Math.pow(2.0d, numValueOf2.intValue())) - 1);
        MAX_MESSAGE_ID = (long) Math.pow(2.0d, numValueOf2.intValue());
    }

    private FragmentationConstants() {
    }
}
