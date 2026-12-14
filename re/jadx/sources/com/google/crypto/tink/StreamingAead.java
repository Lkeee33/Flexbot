package com.google.crypto.tink;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes12.dex */
public interface StreamingAead {
    InputStream newDecryptingStream(InputStream inputStream, byte[] bArr) throws GeneralSecurityException, IOException;

    OutputStream newEncryptingStream(FileOutputStream fileOutputStream, byte[] bArr) throws GeneralSecurityException, IOException;
}
