package org.tensorflow.lite;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes21.dex */
public final class Interpreter extends InterpreterImpl {

    public static class Options extends InterpreterImpl.Options {
    }

    public Interpreter(ByteBuffer byteBuffer, Options options) {
        this.wrapper = new NativeInterpreterWrapperExperimental(byteBuffer, options);
        checkNotClosed();
        this.wrapper.getSignatureKeys();
    }
}
