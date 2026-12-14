package com.amazon.ion.util;

import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
public interface _Private_FastAppendable extends Appendable {
    void appendAscii(char c2) throws IOException;

    void appendAscii(CharSequence charSequence) throws IOException;

    void appendAscii(CharSequence charSequence, int i2, int i3) throws IOException;

    void appendUtf16(char c2) throws IOException;

    void appendUtf16Surrogate(char c2, char c3) throws IOException;
}
