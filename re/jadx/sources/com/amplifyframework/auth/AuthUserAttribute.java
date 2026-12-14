package com.amplifyframework.auth;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import androidx.core.util.ObjectsCompat;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public final class AuthUserAttribute {
    private AuthUserAttributeKey key;
    private String value;

    public AuthUserAttribute(AuthUserAttributeKey authUserAttributeKey, String str) {
        this.key = authUserAttributeKey;
        this.value = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && AuthUserAttribute.class == obj.getClass()) {
            AuthUserAttribute authUserAttribute = (AuthUserAttribute) obj;
            if (ObjectsCompat.equals(getKey(), authUserAttribute.getKey()) && ObjectsCompat.equals(getValue(), authUserAttribute.getValue())) {
                return true;
            }
        }
        return false;
    }

    public AuthUserAttributeKey getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        return ObjectsCompat.hash(getKey(), getValue());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AuthUserAttribute {key=");
        sb.append(this.key);
        sb.append(", value=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(AbstractJsonLexerKt.END_OBJ, this.value, sb);
    }
}
