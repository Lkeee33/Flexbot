package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.PrimitiveSet;
import com.google.crypto.tink.StreamingAead;
import java.io.BufferedInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes12.dex */
public final class StreamingAeadHelper implements StreamingAead {
    public PrimitiveSet<StreamingAead> primitives;

    @Override // com.google.crypto.tink.StreamingAead
    public final InputStream newDecryptingStream(InputStream inputStream, byte[] bArr) throws GeneralSecurityException, IOException {
        PrimitiveSet<StreamingAead> primitiveSet = this.primitives;
        InputStreamDecrypter inputStreamDecrypter = new InputStreamDecrypter();
        inputStreamDecrypter.attemptedMatching = false;
        inputStreamDecrypter.matchingStream = null;
        inputStreamDecrypter.primitives = primitiveSet;
        if (inputStream.markSupported()) {
            inputStreamDecrypter.ciphertextStream = inputStream;
        } else {
            inputStreamDecrypter.ciphertextStream = new BufferedInputStream(inputStream);
        }
        inputStreamDecrypter.ciphertextStream.mark(Integer.MAX_VALUE);
        inputStreamDecrypter.associatedData = (byte[]) bArr.clone();
        return inputStreamDecrypter;
    }

    @Override // com.google.crypto.tink.StreamingAead
    public final OutputStream newEncryptingStream(FileOutputStream fileOutputStream, byte[] bArr) throws GeneralSecurityException, IOException {
        return this.primitives.primary.primitive.newEncryptingStream(fileOutputStream, bArr);
    }
}
