package com.amplifyframework.auth.options;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.ObjectsCompat;
import com.amplifyframework.util.Immutable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes18.dex */
public class AuthWebUISignInOptions {
    private final Boolean preferPrivateSession;
    private final List<String> scopes;

    public static abstract class Builder<T extends Builder<T>> {
        private Boolean preferPrivateSession;
        private List<String> scopes = new ArrayList();

        @NonNull
        public AuthWebUISignInOptions build() {
            return new AuthWebUISignInOptions(Immutable.of(this.scopes), this.preferPrivateSession);
        }

        @Nullable
        public Boolean getPreferPrivateSession() {
            return this.preferPrivateSession;
        }

        public List<String> getScopes() {
            return this.scopes;
        }

        public abstract T getThis();

        public T preferPrivateSession(@NonNull Boolean bool) {
            this.preferPrivateSession = bool;
            return (T) getThis();
        }

        @NonNull
        public T scopes(@NonNull List<String> list) {
            Objects.requireNonNull(list);
            this.scopes.clear();
            this.scopes.addAll(list);
            return (T) getThis();
        }
    }

    public static final class CoreBuilder extends Builder<CoreBuilder> {
        @Override // com.amplifyframework.auth.options.AuthWebUISignInOptions.Builder
        public CoreBuilder getThis() {
            return this;
        }
    }

    public AuthWebUISignInOptions(List<String> list, Boolean bool) {
        this.scopes = list;
        this.preferPrivateSession = bool;
    }

    @NonNull
    public static Builder<?> builder() {
        return new CoreBuilder();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AuthWebUISignInOptions authWebUISignInOptions = (AuthWebUISignInOptions) obj;
            if (ObjectsCompat.equals(getScopes(), authWebUISignInOptions.getScopes()) && ObjectsCompat.equals(getPreferPrivateSession(), authWebUISignInOptions.getPreferPrivateSession())) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public Boolean getPreferPrivateSession() {
        return this.preferPrivateSession;
    }

    @NonNull
    public List<String> getScopes() {
        return this.scopes;
    }

    public int hashCode() {
        return ObjectsCompat.hash(getScopes(), getPreferPrivateSession());
    }

    public String toString() {
        return "AuthWebUISignInOptions{scopes=" + getScopes() + ", preferPrivateSession=" + getPreferPrivateSession() + AbstractJsonLexerKt.END_OBJ;
    }
}
