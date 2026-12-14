package com.google.common.io;

import java.nio.Buffer;

/* JADX INFO: loaded from: classes12.dex */
public final class Java8Compatibility {
    private Java8Compatibility() {
    }

    public static void clear(Buffer buffer) {
        buffer.clear();
    }

    public static void flip(Buffer buffer) {
        buffer.flip();
    }

    public static void limit(Buffer buffer, int i2) {
        buffer.limit(i2);
    }

    public static void mark(Buffer buffer) {
        buffer.mark();
    }

    public static void position(Buffer buffer, int i2) {
        buffer.position(i2);
    }

    public static void reset(Buffer buffer) {
        buffer.reset();
    }
}
