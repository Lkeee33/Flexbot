package org.tensorflow.lite;

import java.util.Map;

/* JADX INFO: loaded from: classes21.dex */
public class InterpreterImpl implements AutoCloseable {
    public NativeInterpreterWrapperExperimental wrapper;

    public static class Options extends InterpreterApi$Options {
    }

    public final void checkNotClosed() {
        if (this.wrapper == null) {
            throw new IllegalStateException("Internal error: The Interpreter has already been closed.");
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        NativeInterpreterWrapperExperimental nativeInterpreterWrapperExperimental = this.wrapper;
        if (nativeInterpreterWrapperExperimental != null) {
            nativeInterpreterWrapperExperimental.close();
            this.wrapper = null;
        }
    }

    public final void finalize() throws Throwable {
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    public final Tensor getInputTensor(int i2) {
        checkNotClosed();
        return this.wrapper.getInputTensor(i2);
    }

    public final int getInputTensorCount() {
        checkNotClosed();
        return this.wrapper.inputTensors.length;
    }

    public final Tensor getOutputTensor(int i2) {
        checkNotClosed();
        return this.wrapper.getOutputTensor(i2);
    }

    public final int getOutputTensorCount() {
        checkNotClosed();
        return this.wrapper.outputTensors.length;
    }

    public final void runForMultipleInputsOutputs(Map map, Object[] objArr) {
        checkNotClosed();
        this.wrapper.run(map, objArr);
    }
}
