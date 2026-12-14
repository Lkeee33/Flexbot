package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes12.dex */
public final class LineReader {
    public final char[] buf;
    public final CharBuffer cbuf;
    public final AnonymousClass1 lineBuf;
    public final ArrayDeque lines;
    public final Readable readable;
    public final Reader reader;

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.common.io.LineReader$1] */
    public LineReader(Readable readable) {
        CharBuffer charBufferCreateBuffer = CharStreams.createBuffer();
        this.cbuf = charBufferCreateBuffer;
        this.buf = charBufferCreateBuffer.array();
        this.lines = new ArrayDeque();
        this.lineBuf = new LineBuffer() { // from class: com.google.common.io.LineReader.1
            @Override // com.google.common.io.LineBuffer
            public final void handleLine(String str) {
                LineReader.this.lines.add(str);
            }
        };
        this.readable = (Readable) Preconditions.checkNotNull(readable);
        this.reader = readable instanceof Reader ? (Reader) readable : null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    public final String readLine() throws IOException {
        ArrayDeque arrayDeque;
        int i2;
        while (true) {
            arrayDeque = this.lines;
            if (arrayDeque.peek() != null) {
                break;
            }
            CharBuffer charBuffer = this.cbuf;
            Java8Compatibility.clear(charBuffer);
            char[] cArr = this.buf;
            Reader reader = this.reader;
            int i3 = reader != null ? reader.read(cArr, 0, cArr.length) : this.readable.read(charBuffer);
            AnonymousClass1 anonymousClass1 = this.lineBuf;
            if (i3 == -1) {
                if (!anonymousClass1.sawReturn && anonymousClass1.line.length() <= 0) {
                    break;
                }
                anonymousClass1.finishLine(false);
                break;
            }
            if (!anonymousClass1.sawReturn || i3 <= 0) {
                i2 = 0;
            } else {
                boolean z2 = cArr[0] == '\n';
                anonymousClass1.finishLine(z2);
                if (z2) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
            }
            int i4 = i2;
            while (i2 < i3) {
                char c2 = cArr[i2];
                if (c2 != '\n') {
                    if (c2 == '\r') {
                        anonymousClass1.line.append(cArr, i4, i2 - i4);
                        anonymousClass1.sawReturn = true;
                        int i5 = i2 + 1;
                        if (i5 < i3) {
                            boolean z3 = cArr[i5] == '\n';
                            anonymousClass1.finishLine(z3);
                            if (z3) {
                                i2 = i5;
                            }
                        }
                    }
                    i2++;
                } else {
                    anonymousClass1.line.append(cArr, i4, i2 - i4);
                    anonymousClass1.finishLine(true);
                }
                i4 = i2 + 1;
                i2++;
            }
            anonymousClass1.line.append(cArr, i4, i3 - i4);
        }
        return (String) arrayDeque.poll();
    }
}
