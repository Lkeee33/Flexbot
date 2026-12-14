package com.nimbusds.jose;

import com.nimbusds.jose.util.Base64Codec;
import com.nimbusds.jose.util.Base64URL;
import com.nimbusds.jose.util.StandardCharset;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes17.dex */
public final class Payload implements Serializable {
    private static final long serialVersionUID = 1;
    public final Base64URL base64URL;

    public enum Origin {
        JSON,
        STRING,
        BYTE_ARRAY,
        BASE64URL,
        JWS_OBJECT,
        SIGNED_JWT
    }

    public Payload(Base64URL base64URL) {
        Objects.requireNonNull(base64URL, "The Base64URL-encoded object must not be null");
        this.base64URL = base64URL;
        Origin origin = Origin.JSON;
    }

    private static String byteArrayToString(byte[] bArr) {
        if (bArr != null) {
            return new String(bArr, StandardCharset.UTF_8);
        }
        return null;
    }

    private static byte[] stringToByteArray(String str) {
        if (str != null) {
            return str.getBytes(StandardCharset.UTF_8);
        }
        return null;
    }

    public final Base64URL toBase64URL() {
        Base64URL base64URL = this.base64URL;
        if (base64URL != null) {
            return base64URL;
        }
        return Base64URL.encode(base64URL != null ? Base64Codec.decode(base64URL.value) : stringToByteArray(toString()));
    }

    public final String toString() {
        Base64URL base64URL = this.base64URL;
        if (base64URL != null) {
            return base64URL.decodeToString();
        }
        return null;
    }
}
