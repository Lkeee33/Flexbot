package org.tensorflow.lite;

import org.tensorflow.lite.annotations.UsedByReflection;

/* JADX INFO: loaded from: classes21.dex */
@UsedByReflection
class InterpreterFactoryImpl implements InterpreterFactoryApi {
    private static native String nativeRuntimeVersion();

    private static native String nativeSchemaVersion();

    @Override // org.tensorflow.lite.InterpreterFactoryApi
    public final String runtimeVersion() {
        TensorFlowLite.init();
        return nativeRuntimeVersion();
    }

    @Override // org.tensorflow.lite.InterpreterFactoryApi
    public final String schemaVersion() {
        TensorFlowLite.init();
        return nativeSchemaVersion();
    }
}
