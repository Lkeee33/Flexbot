package com.amazon.ion.impl.bin.utf8;

import com.amazon.ion.IonException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;

/* JADX INFO: loaded from: classes24.dex */
public class Utf8StringDecoder extends Poolable<Utf8StringDecoder> {
    private static final int UTF8_BUFFER_SIZE_IN_BYTES = 4096;
    private final CharBuffer reusableUtf8DecodingBuffer;
    private final CharsetDecoder utf8CharsetDecoder;
    private CharBuffer utf8DecodingBuffer;

    public Utf8StringDecoder(Pool<Utf8StringDecoder> pool) {
        super(pool);
        this.reusableUtf8DecodingBuffer = CharBuffer.allocate(4096);
        this.utf8CharsetDecoder = Charset.forName("UTF-8").newDecoder();
    }

    @Override // com.amazon.ion.impl.bin.utf8.Poolable, java.io.Closeable, java.lang.AutoCloseable
    public /* bridge */ /* synthetic */ void close() {
        super.close();
    }

    public String decode(ByteBuffer byteBuffer, int i2) {
        prepareDecode(i2);
        this.utf8DecodingBuffer.position(0);
        CharBuffer charBuffer = this.utf8DecodingBuffer;
        charBuffer.limit(charBuffer.capacity());
        partialDecode(byteBuffer, true);
        return finishDecode();
    }

    public String finishDecode() {
        this.utf8DecodingBuffer.flip();
        return this.utf8DecodingBuffer.toString();
    }

    public void partialDecode(ByteBuffer byteBuffer, boolean z2) {
        CoderResult coderResultDecode = this.utf8CharsetDecoder.decode(byteBuffer, this.utf8DecodingBuffer, z2);
        if (coderResultDecode.isError()) {
            throw new IonException("Illegal value encountered while validating UTF-8 data in input stream. " + coderResultDecode.toString());
        }
    }

    public void prepareDecode(int i2) {
        this.utf8CharsetDecoder.reset();
        CharBuffer charBuffer = this.reusableUtf8DecodingBuffer;
        this.utf8DecodingBuffer = charBuffer;
        if (i2 > charBuffer.capacity()) {
            this.utf8DecodingBuffer = CharBuffer.allocate(i2);
        }
    }
}
