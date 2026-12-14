package com.google.crypto.tink.prf;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes12.dex */
public interface Prf {
    byte[] compute(int i2, byte[] bArr) throws GeneralSecurityException;
}
