package com.amplifyframework.auth.result;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.ObjectsCompat;
import com.amplifyframework.auth.AuthException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public final class AuthSessionResult<T> {
    private final AuthException error;
    private final Type type;
    private final T value;

    public enum Type {
        SUCCESS,
        FAILURE
    }

    private AuthSessionResult(T t2, AuthException authException, Type type) {
        this.value = t2;
        this.error = authException;
        this.type = type;
    }

    public static <T> AuthSessionResult<T> failure(AuthException authException) {
        return new AuthSessionResult<>(null, authException, Type.FAILURE);
    }

    public static <T> AuthSessionResult<T> success(T t2) {
        return new AuthSessionResult<>(t2, null, Type.SUCCESS);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof AuthSessionResult)) {
            AuthSessionResult authSessionResult = (AuthSessionResult) obj;
            if (ObjectsCompat.equals(getValue(), authSessionResult.getValue()) && ObjectsCompat.equals(getError(), authSessionResult.getError()) && ObjectsCompat.equals(getType(), authSessionResult.getType())) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public AuthException getError() {
        return this.error;
    }

    @NonNull
    public Type getType() {
        return this.type;
    }

    @Nullable
    public T getValue() {
        return this.value;
    }

    public int hashCode() {
        return ObjectsCompat.hash(getValue(), getError(), getType());
    }

    public String toString() {
        return "AuthSessionResult{value=" + getValue() + ", error=" + getError() + ", type=" + getType() + AbstractJsonLexerKt.END_OBJ;
    }
}
