package org.jetbrains.kotlinx.multik.ndarray.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Dimensions.kt */
/* JADX INFO: loaded from: classes21.dex */
public abstract class D1 implements Dimension {
    public static final Companion Companion = new Companion(0);

    /* JADX INFO: compiled from: Dimensions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lorg/jetbrains/kotlinx/multik/ndarray/data/D1$Companion;", "Lorg/jetbrains/kotlinx/multik/ndarray/data/D1;", "()V", "multik-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion extends D1 {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() != obj.getClass()) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.jetbrains.kotlinx.multik.ndarray.data.DN");
            if (1 != ((DN) obj).f9618d) {
                return false;
            }
        }
        return true;
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.data.Dimension
    public final int getD() {
        return 1;
    }

    public final int hashCode() {
        return 31;
    }

    public final String toString() {
        return "dimension: 1";
    }
}
