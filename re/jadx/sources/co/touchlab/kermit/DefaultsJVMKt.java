package co.touchlab.kermit;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultsJVM.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DefaultsJVMKt {
    private static volatile String internalDefaultTag = "";
    private static final Object lock = new Object();

    public static final String getDefaultTag() {
        return internalDefaultTag;
    }

    public static final void setDefaultTag(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (lock) {
            internalDefaultTag = value;
            Unit unit = Unit.INSTANCE;
        }
    }
}
