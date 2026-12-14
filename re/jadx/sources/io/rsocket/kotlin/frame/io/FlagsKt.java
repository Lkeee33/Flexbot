package io.rsocket.kotlin.frame.io;

/* JADX INFO: compiled from: Flags.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class FlagsKt {
    public static final boolean check(byte b2, byte b3) {
        return ((byte) (b2 & b3)) == b3;
    }

    public static final boolean check(int i2, int i3) {
        return (i2 & i3) == i3;
    }
}
