package org.ejbca.cvc;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import org.bouncycastle.util.encoders.Hex;

/* JADX INFO: loaded from: classes21.dex */
public final class AccessRightsRawValue implements AccessRights {
    public final byte[] bytes;

    public AccessRightsRawValue(byte[] bArr) {
        this.bytes = bArr;
    }

    @Override // org.ejbca.cvc.AccessRights
    public final byte[] getEncoded() {
        return this.bytes;
    }

    public final String toString() {
        return "AccessRightsRawValue(" + Hex.toHexString(this.bytes).toUpperCase() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
