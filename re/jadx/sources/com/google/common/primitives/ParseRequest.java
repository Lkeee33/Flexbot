package com.google.common.primitives;

/* JADX INFO: loaded from: classes12.dex */
public final class ParseRequest {
    public final int radix;
    public final String rawValue;

    public ParseRequest(String str, int i2) {
        this.rawValue = str;
        this.radix = i2;
    }

    public static ParseRequest fromString(String str) {
        if (str.length() == 0) {
            throw new NumberFormatException("empty string");
        }
        char cCharAt = str.charAt(0);
        int i2 = 16;
        if (str.startsWith("0x") || str.startsWith("0X")) {
            str = str.substring(2);
        } else if (cCharAt == '#') {
            str = str.substring(1);
        } else if (cCharAt != '0' || str.length() <= 1) {
            i2 = 10;
        } else {
            str = str.substring(1);
            i2 = 8;
        }
        return new ParseRequest(str, i2);
    }
}
