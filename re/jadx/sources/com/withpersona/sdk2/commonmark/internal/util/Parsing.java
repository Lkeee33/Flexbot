package com.withpersona.sdk2.commonmark.internal.util;

/* JADX INFO: loaded from: classes19.dex */
public class Parsing {
    public static int CODE_BLOCK_INDENT = 4;

    public static int columnsToNextTabStop(int i2) {
        return 4 - (i2 % 4);
    }
}
