package com.google.crypto.tink.tinkkey;

import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.Registry;
import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.tinkkey.internal.ProtoKey;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public final class KeyHandle {
    public final TinkKey key;
    public final KeyStatusType status = KeyStatusType.ENABLED;
    public final int id = Util.randKeyId();

    public enum KeyStatusType {
        ENABLED,
        DISABLED,
        DESTROYED
    }

    public KeyHandle(TinkKey tinkKey) {
        this.key = tinkKey;
    }

    @Deprecated
    public static KeyHandle createFromKey(KeyData keyData, KeyTemplate.OutputPrefixType outputPrefixType) {
        return new KeyHandle(new ProtoKey(keyData, outputPrefixType));
    }

    public static KeyHandle createFromKey(TinkKey tinkKey, KeyAccess keyAccess) throws GeneralSecurityException {
        KeyHandle keyHandle = new KeyHandle(tinkKey);
        if (!((ProtoKey) tinkKey).hasSecret || keyAccess.canAccessSecret) {
            return keyHandle;
        }
        throw new GeneralSecurityException("No access");
    }

    public static KeyHandle generateNew(KeyTemplate keyTemplate) throws GeneralSecurityException {
        return new KeyHandle(new ProtoKey(Registry.newKeyData(keyTemplate), KeyTemplate.fromProto(keyTemplate.kt.getOutputPrefixType())));
    }
}
