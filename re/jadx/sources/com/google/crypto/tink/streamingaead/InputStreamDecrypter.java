package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.CryptoFormat;
import com.google.crypto.tink.PrimitiveSet;
import com.google.crypto.tink.StreamingAead;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes12.dex */
public final class InputStreamDecrypter extends InputStream {
    public byte[] associatedData;
    public boolean attemptedMatching;
    public InputStream ciphertextStream;
    public InputStream matchingStream;
    public PrimitiveSet<StreamingAead> primitives;

    @Override // java.io.InputStream
    public final synchronized int available() throws IOException {
        InputStream inputStream = this.matchingStream;
        if (inputStream == null) {
            return 0;
        }
        return inputStream.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        this.ciphertextStream.close();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public final synchronized int read() throws IOException {
        byte[] bArr = new byte[1];
        if (read(bArr) != 1) {
            return -1;
        }
        return bArr[0];
    }

    @Override // java.io.InputStream
    public final synchronized int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final synchronized int read(byte[] bArr, int i2, int i3) throws IOException {
        if (i3 == 0) {
            return 0;
        }
        InputStream inputStream = this.matchingStream;
        if (inputStream != null) {
            return inputStream.read(bArr, i2, i3);
        }
        if (this.attemptedMatching) {
            throw new IOException("No matching key found for the ciphertext in the stream.");
        }
        this.attemptedMatching = true;
        Iterator<PrimitiveSet.Entry<StreamingAead>> it = this.primitives.getPrimitive(CryptoFormat.RAW_PREFIX).iterator();
        while (it.hasNext()) {
            try {
                try {
                    InputStream inputStreamNewDecryptingStream = it.next().primitive.newDecryptingStream(this.ciphertextStream, this.associatedData);
                    int i4 = inputStreamNewDecryptingStream.read(bArr, i2, i3);
                    if (i4 == 0) {
                        throw new IOException("Could not read bytes from the ciphertext stream");
                    }
                    this.matchingStream = inputStreamNewDecryptingStream;
                    this.ciphertextStream.mark(0);
                    return i4;
                } catch (IOException unused) {
                    this.ciphertextStream.reset();
                }
            } catch (GeneralSecurityException unused2) {
                this.ciphertextStream.reset();
            }
        }
        throw new IOException("No matching key found for the ciphertext in the stream.");
    }
}
