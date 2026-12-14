package io.ktor.utils.io.internal.jvm;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;

/* JADX INFO: compiled from: Errors.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ErrorsKt {
    public static final Void limitChangeError() {
        throw new IllegalStateException("Limit change is now allowed");
    }

    public static final Void negativeShiftError(int i2) {
        throw new IllegalStateException(j$a$$ExternalSyntheticOutline1.m(i2, "Wrong buffer position change: negative shift "));
    }

    public static final Void wrongBufferPositionChangeError(int i2, int i3) {
        throw new IllegalStateException("Wrong buffer position change: " + i2 + ". Position should be moved forward only by at most size bytes (size = " + i3 + ')');
    }
}
