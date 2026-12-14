package com.google.crypto.tink;

import com.google.crypto.tink.proto.KeyData;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes12.dex */
public interface PrivateKeyManager<P> extends KeyManager<P> {
    KeyData getPublicKeyData() throws GeneralSecurityException;
}
