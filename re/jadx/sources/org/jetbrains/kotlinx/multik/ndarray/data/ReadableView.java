package org.jetbrains.kotlinx.multik.ndarray.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewGettersAndSetters.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class ReadableView<T> {
    public final MultiArray<T, DN> base;

    public ReadableView(MultiArray<T, DN> base) {
        Intrinsics.checkNotNullParameter(base, "base");
        this.base = base;
    }
}
