package com.fasterxml.jackson.core.util;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes5.dex */
public class BufferRecycler {
    public static final int BYTE_BASE64_CODEC_BUFFER = 3;
    public static final int BYTE_READ_IO_BUFFER = 0;
    public static final int BYTE_WRITE_CONCAT_BUFFER = 2;
    public static final int BYTE_WRITE_ENCODING_BUFFER = 1;
    public static final int CHAR_CONCAT_BUFFER = 1;
    public static final int CHAR_NAME_COPY_BUFFER = 3;
    public static final int CHAR_TEXT_BUFFER = 2;
    public static final int CHAR_TOKEN_BUFFER = 0;
    protected final AtomicReferenceArray<byte[]> _byteBuffers;
    protected final AtomicReferenceArray<char[]> _charBuffers;
    private static final int[] BYTE_BUFFER_LENGTHS = {8000, 8000, 2000, 2000};
    private static final int[] CHAR_BUFFER_LENGTHS = {4000, 4000, 200, 200};

    public BufferRecycler() {
        this(4, 4);
    }

    public BufferRecycler(int i2, int i3) {
        this._byteBuffers = new AtomicReferenceArray<>(i2);
        this._charBuffers = new AtomicReferenceArray<>(i3);
    }

    public final byte[] allocByteBuffer(int i2) {
        return allocByteBuffer(i2, 0);
    }

    public byte[] allocByteBuffer(int i2, int i3) {
        int iByteBufferLength = byteBufferLength(i2);
        if (i3 < iByteBufferLength) {
            i3 = iByteBufferLength;
        }
        byte[] andSet = this._byteBuffers.getAndSet(i2, null);
        return (andSet == null || andSet.length < i3) ? balloc(i3) : andSet;
    }

    public final char[] allocCharBuffer(int i2) {
        return allocCharBuffer(i2, 0);
    }

    public char[] allocCharBuffer(int i2, int i3) {
        int iCharBufferLength = charBufferLength(i2);
        if (i3 < iCharBufferLength) {
            i3 = iCharBufferLength;
        }
        char[] andSet = this._charBuffers.getAndSet(i2, null);
        return (andSet == null || andSet.length < i3) ? calloc(i3) : andSet;
    }

    public byte[] balloc(int i2) {
        return new byte[i2];
    }

    public int byteBufferLength(int i2) {
        return BYTE_BUFFER_LENGTHS[i2];
    }

    public char[] calloc(int i2) {
        return new char[i2];
    }

    public int charBufferLength(int i2) {
        return CHAR_BUFFER_LENGTHS[i2];
    }

    public void releaseByteBuffer(int i2, byte[] bArr) {
        this._byteBuffers.set(i2, bArr);
    }

    public void releaseCharBuffer(int i2, char[] cArr) {
        this._charBuffers.set(i2, cArr);
    }
}
