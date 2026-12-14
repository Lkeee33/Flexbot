package org.tensorflow.lite.support.common;

import org.tensorflow.lite.support.tensorbuffer.TensorBuffer;

/* JADX INFO: loaded from: classes21.dex */
public interface TensorOperator extends Operator<TensorBuffer> {
    TensorBuffer apply(TensorBuffer tensorBuffer);
}
