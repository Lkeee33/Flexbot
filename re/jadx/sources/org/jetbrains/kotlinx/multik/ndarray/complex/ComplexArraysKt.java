package org.jetbrains.kotlinx.multik.ndarray.complex;

import coil3.EventListener$Factory$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: ComplexArrays.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class ComplexArraysKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkElementIndex(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(EventListener$Factory$$ExternalSyntheticLambda0.m(i2, i3, "index: ", ", size: "));
        }
    }
}
