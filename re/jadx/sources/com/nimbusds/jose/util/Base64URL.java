package com.nimbusds.jose.util;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes17.dex */
public final class Base64URL extends Base64 {
    public static Base64URL encode(String str) {
        return encode(str.getBytes(StandardCharset.UTF_8));
    }

    public static Base64URL encode(BigInteger bigInteger) {
        return encode(BigIntegerUtils.toBytesUnsigned(bigInteger));
    }

    public static Base64URL encode(byte[] bArr) {
        return new Base64URL(Base64Codec.encodeToString(bArr, true));
    }

    public static Base64URL from(String str) {
        if (str == null) {
            return null;
        }
        return new Base64URL(str);
    }

    @Override // com.nimbusds.jose.util.Base64
    public final boolean equals(Object obj) {
        if (obj instanceof Base64URL) {
            return this.value.equals(((Base64) obj).value);
        }
        return false;
    }
}
