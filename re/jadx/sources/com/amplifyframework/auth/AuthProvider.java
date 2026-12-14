package com.amplifyframework.auth;

import androidx.annotation.NonNull;
import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import androidx.core.util.ObjectsCompat;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public class AuthProvider {
    private static final String AMAZON = "amazon";
    private static final String APPLE = "apple";
    private static final String FACEBOOK = "facebook";
    private static final String GOOGLE = "google";
    private final String providerKey;

    public AuthProvider(String str) {
        this.providerKey = str;
    }

    public static AuthProvider amazon() {
        return new AuthProvider("amazon");
    }

    public static AuthProvider apple() {
        return new AuthProvider(APPLE);
    }

    public static AuthProvider custom(String str) {
        return new AuthProvider(str);
    }

    public static AuthProvider facebook() {
        return new AuthProvider(FACEBOOK);
    }

    public static AuthProvider google() {
        return new AuthProvider(GOOGLE);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return ObjectsCompat.equals(getProviderKey(), ((AuthProvider) obj).getProviderKey());
    }

    @NonNull
    public String getProviderKey() {
        return this.providerKey;
    }

    public int hashCode() {
        return ObjectsCompat.hash(getProviderKey());
    }

    public String toString() {
        return TwilightCalculator$$ExternalSyntheticOutline0.m(AbstractJsonLexerKt.END_OBJ, this.providerKey, new StringBuilder("AuthProvider{providerKey="));
    }
}
