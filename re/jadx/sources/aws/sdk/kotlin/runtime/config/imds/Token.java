package aws.sdk.kotlin.runtime.config.imds;

import aws.smithy.kotlin.runtime.time.Instant;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Token.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Token {
    public final Instant expires;
    public final byte[] value;

    public Token(byte[] value, Instant expires) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(expires, "expires");
        this.value = value;
        this.expires = expires;
    }

    public static Token copy$default(Token token, byte[] value, Instant expires, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            value = token.value;
        }
        if ((i2 & 2) != 0) {
            expires = token.expires;
        }
        token.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(expires, "expires");
        return new Token(value, expires);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Token.class != obj.getClass()) {
            return false;
        }
        Token token = (Token) obj;
        return Arrays.equals(this.value, token.value) && Intrinsics.areEqual(this.expires, token.expires);
    }

    public final int hashCode() {
        return this.expires.value.hashCode() + (Arrays.hashCode(this.value) * 31);
    }

    public final String toString() {
        return "Token(value=" + Arrays.toString(this.value) + ", expires=" + this.expires + ')';
    }
}
