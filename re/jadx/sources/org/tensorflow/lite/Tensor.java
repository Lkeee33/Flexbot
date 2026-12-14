package org.tensorflow.lite;

/* JADX INFO: loaded from: classes21.dex */
public interface Tensor {
    DataType dataType();

    String name();

    int[] shape();
}
