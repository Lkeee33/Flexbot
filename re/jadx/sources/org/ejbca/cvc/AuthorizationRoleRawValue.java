package org.ejbca.cvc;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes21.dex */
public final class AuthorizationRoleRawValue implements AuthorizationRole {
    public final byte value;

    public AuthorizationRoleRawValue(byte b2) {
        this.value = b2;
    }

    @Override // org.ejbca.cvc.AuthorizationRole
    public final byte getValue() {
        return this.value;
    }

    @Override // org.ejbca.cvc.AuthorizationRole
    public final boolean isCVCA() {
        return false;
    }

    public final String toString() {
        return "AuthorizationRoleRawValue(" + Integer.toString(this.value & 255, 16).toUpperCase() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
