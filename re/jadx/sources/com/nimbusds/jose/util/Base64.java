package com.nimbusds.jose.util;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: loaded from: classes17.dex */
public class Base64 implements Serializable {
    private static final long serialVersionUID = 1;
    public final String value;

    public Base64(String str) {
        Objects.requireNonNull(str);
        this.value = str;
    }

    public static Base64 encode(String str) {
        return encode(str.getBytes(StandardCharset.UTF_8));
    }

    public static Base64 encode(BigInteger bigInteger) {
        return encode(BigIntegerUtils.toBytesUnsigned(bigInteger));
    }

    public static Base64 encode(byte[] bArr) {
        return new Base64(Base64Codec.encodeToString(bArr, false));
    }

    public static Base64 from(String str) {
        if (str == null) {
            return null;
        }
        return new Base64(str);
    }

    public final BigInteger decodeToBigInteger() {
        return new BigInteger(1, Base64Codec.decode(this.value));
    }

    public final String decodeToString() {
        return new String(Base64Codec.decode(this.value), StandardCharset.UTF_8);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Base64) {
            return this.value.equals(((Base64) obj).value);
        }
        return false;
    }

    public final int hashCode() {
        return this.value.hashCode();
    }

    public final String toString() {
        return this.value;
    }
}
