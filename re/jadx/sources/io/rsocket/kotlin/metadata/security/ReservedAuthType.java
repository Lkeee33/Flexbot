package io.rsocket.kotlin.metadata.security;

import androidx.compose.animation.core.ArcMode$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: AuthType.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class ReservedAuthType implements AuthTypeWithId {
    public final byte identifier;

    public ReservedAuthType(byte b2) {
        this.identifier = b2;
        if (1 > b2 || b2 >= 129) {
            throw new IllegalArgumentException(ArcMode$$ExternalSyntheticOutline0.m('\'', b2, "Mime-type identifier must be in range 1..128 but was '").toString());
        }
    }

    public static ReservedAuthType copy$default(ReservedAuthType reservedAuthType, byte b2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            b2 = reservedAuthType.identifier;
        }
        reservedAuthType.getClass();
        return new ReservedAuthType(b2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ReservedAuthType) && this.identifier == ((ReservedAuthType) obj).identifier;
    }

    @Override // io.rsocket.kotlin.metadata.security.AuthTypeWithId
    public final byte getIdentifier() {
        return this.identifier;
    }

    public final int hashCode() {
        return Byte.hashCode(this.identifier);
    }

    public final String toString() {
        return "ID: " + ((int) this.identifier);
    }
}
