package com.amazon.ion.impl;

import com.amazon.ion.util._Private_FastAppendable;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
final class AppendableFastAppendable implements _Private_FastAppendable, Closeable, Flushable {
    private final Appendable _out;

    public AppendableFastAppendable(Appendable appendable) {
        appendable.getClass();
        this._out = appendable;
    }

    @Override // java.lang.Appendable
    public Appendable append(char c2) throws IOException {
        this._out.append(c2);
        return this;
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence charSequence) throws IOException {
        this._out.append(charSequence);
        return this;
    }

    @Override // java.lang.Appendable
    public Appendable append(CharSequence charSequence, int i2, int i3) throws IOException {
        this._out.append(charSequence, i2, i3);
        return this;
    }

    @Override // com.amazon.ion.util._Private_FastAppendable
    public final void appendAscii(char c2) throws IOException {
        this._out.append(c2);
    }

    @Override // com.amazon.ion.util._Private_FastAppendable
    public final void appendAscii(CharSequence charSequence) throws IOException {
        this._out.append(charSequence);
    }

    @Override // com.amazon.ion.util._Private_FastAppendable
    public final void appendAscii(CharSequence charSequence, int i2, int i3) throws IOException {
        this._out.append(charSequence, i2, i3);
    }

    @Override // com.amazon.ion.util._Private_FastAppendable
    public final void appendUtf16(char c2) throws IOException {
        this._out.append(c2);
    }

    @Override // com.amazon.ion.util._Private_FastAppendable
    public final void appendUtf16Surrogate(char c2, char c3) throws IOException {
        this._out.append(c2);
        this._out.append(c3);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Appendable appendable = this._out;
        if (appendable instanceof Closeable) {
            ((Closeable) appendable).close();
        }
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        Appendable appendable = this._out;
        if (appendable instanceof Flushable) {
            ((Flushable) appendable).flush();
        }
    }
}
