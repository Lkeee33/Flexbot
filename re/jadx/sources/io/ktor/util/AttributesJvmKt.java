package io.ktor.util;

/* JADX INFO: compiled from: AttributesJvm.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class AttributesJvmKt {
    public static final Attributes Attributes(boolean z2) {
        return z2 ? new ConcurrentSafeAttributes() : new HashMapAttributes();
    }

    public static /* synthetic */ Attributes Attributes$default(boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        return Attributes(z2);
    }
}
