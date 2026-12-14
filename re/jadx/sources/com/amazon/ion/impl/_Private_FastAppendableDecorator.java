package com.amazon.ion.impl;

import com.amazon.ion.util._Private_FastAppendable;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
public abstract class _Private_FastAppendableDecorator implements _Private_FastAppendable, Closeable, Flushable {
    private final _Private_FastAppendable myOutput;

    public _Private_FastAppendableDecorator(_Private_FastAppendable _private_fastappendable) {
        this.myOutput = _private_fastappendable;
    }

    @Override // java.lang.Appendable
    public Appendable append(char c2) throws IOException {
        this.myOutput.append(c2);
        return this;
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence charSequence) throws IOException {
        this.myOutput.append(charSequence);
        return this;
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence charSequence, int i2, int i3) throws IOException {
        this.myOutput.append(charSequence, i2, i3);
        return this;
    }

    @Override // com.amazon.ion.util._Private_FastAppendable
    public void appendAscii(char c2) throws IOException {
        this.myOutput.appendAscii(c2);
    }

    @Override // com.amazon.ion.util._Private_FastAppendable
    public void appendAscii(CharSequence charSequence) throws IOException {
        this.myOutput.appendAscii(charSequence);
    }

    @Override // com.amazon.ion.util._Private_FastAppendable
    public void appendAscii(CharSequence charSequence, int i2, int i3) throws IOException {
        this.myOutput.appendAscii(charSequence, i2, i3);
    }

    @Override // com.amazon.ion.util._Private_FastAppendable
    public void appendUtf16(char c2) throws IOException {
        this.myOutput.appendUtf16(c2);
    }

    @Override // com.amazon.ion.util._Private_FastAppendable
    public void appendUtf16Surrogate(char c2, char c3) throws IOException {
        this.myOutput.appendUtf16Surrogate(c2, c3);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        _Private_FastAppendable _private_fastappendable = this.myOutput;
        if (_private_fastappendable instanceof Closeable) {
            ((Closeable) _private_fastappendable).close();
        }
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        _Private_FastAppendable _private_fastappendable = this.myOutput;
        if (_private_fastappendable instanceof Flushable) {
            ((Flushable) _private_fastappendable).flush();
        }
    }
}
