package com.amplifyframework.auth.options;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes18.dex */
public abstract class AuthConfirmSignInOptions {

    public static abstract class Builder<T extends Builder<T>> {
        @NonNull
        public abstract AuthConfirmSignInOptions build();

        public abstract T getThis();
    }

    public static final class DefaultAuthConfirmSignInOptions extends AuthConfirmSignInOptions {
        private DefaultAuthConfirmSignInOptions() {
        }

        public /* synthetic */ DefaultAuthConfirmSignInOptions(int i2) {
            this();
        }

        public boolean equals(@Nullable Object obj) {
            return obj instanceof DefaultAuthConfirmSignInOptions;
        }

        public int hashCode() {
            return DefaultAuthConfirmSignInOptions.class.hashCode();
        }

        @NonNull
        public String toString() {
            return DefaultAuthConfirmSignInOptions.class.getSimpleName();
        }
    }

    public static DefaultAuthConfirmSignInOptions defaults() {
        return new DefaultAuthConfirmSignInOptions(0);
    }
}
