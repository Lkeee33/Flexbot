package org.jetbrains.kotlinx.multik.ndarray.data;

import org.jetbrains.kotlinx.multik.ndarray.data.Dimension;

/* JADX INFO: compiled from: MutableMultiArrays.kt */
/* JADX INFO: loaded from: classes21.dex */
public interface MutableMultiArray<T, D extends Dimension> extends MultiArray<T, D> {

    /* JADX INFO: compiled from: MutableMultiArrays.kt */
    public static final class DefaultImpls {
        public static <T, D extends Dimension> DataType getDtype(MutableMultiArray<T, D> mutableMultiArray) {
            return MultiArray.DefaultImpls.getDtype(mutableMultiArray);
        }
    }

    MemoryView<T> getData$1();
}
