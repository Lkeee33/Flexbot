package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractNonStreamingHashFunction extends AbstractHashFunction {

    public final class BufferingHasher extends AbstractHasher {
        public final ExposedByteArrayOutputStream stream;

        public BufferingHasher(int i2) {
            this.stream = new ExposedByteArrayOutputStream(i2);
        }

        @Override // com.google.common.hash.Hasher
        public final HashCode hash() {
            ExposedByteArrayOutputStream exposedByteArrayOutputStream = this.stream;
            byte[] bArrByteArray = exposedByteArrayOutputStream.byteArray();
            return AbstractNonStreamingHashFunction.this.hashBytes(exposedByteArrayOutputStream.length(), bArrByteArray);
        }

        @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        public final Hasher putByte(byte b2) throws IOException {
            this.stream.write(b2);
            return this;
        }

        @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        public final PrimitiveSink putByte(byte b2) throws IOException {
            this.stream.write(b2);
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        public final Hasher putBytes(int i2, int i3, byte[] bArr) throws IOException {
            this.stream.write(bArr, i2, i3);
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
        public final PrimitiveSink putBytes(int i2, int i3, byte[] bArr) throws IOException {
            this.stream.write(bArr, i2, i3);
            return this;
        }
    }

    public static final class ExposedByteArrayOutputStream extends ByteArrayOutputStream {
        public final byte[] byteArray() {
            return ((ByteArrayOutputStream) this).buf;
        }

        public final int length() {
            return ((ByteArrayOutputStream) this).count;
        }
    }

    @Override // com.google.common.hash.AbstractHashFunction, com.google.common.hash.HashFunction
    public abstract HashCode hashBytes(int i2, byte[] bArr);

    @Override // com.google.common.hash.AbstractHashFunction, com.google.common.hash.HashFunction
    public final HashCode hashString(String str, Charset charset) {
        byte[] bytes = str.toString().getBytes(charset);
        return hashBytes(bytes.length, bytes);
    }

    @Override // com.google.common.hash.HashFunction
    public final Hasher newHasher() {
        return newHasher(32);
    }

    @Override // com.google.common.hash.AbstractHashFunction, com.google.common.hash.HashFunction
    public final Hasher newHasher(int i2) {
        Preconditions.checkArgument(i2 >= 0);
        return new BufferingHasher(i2);
    }
}
