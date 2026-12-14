package com.amplifyframework.auth.options;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes18.dex */
public abstract class AuthResetPasswordOptions {

    public static abstract class Builder<T extends Builder<T>> {
        @NonNull
        public abstract AuthResetPasswordOptions build();

        public abstract T getThis();
    }

    public static final class DefaultAuthResetPasswordOptions extends AuthResetPasswordOptions {
        private DefaultAuthResetPasswordOptions() {
        }

        public /* synthetic */ DefaultAuthResetPasswordOptions(int i2) {
            this();
        }

        public boolean equals(@Nullable Object obj) {
            return obj instanceof DefaultAuthResetPasswordOptions;
        }

        public int hashCode() {
            return DefaultAuthResetPasswordOptions.class.hashCode();
        }

        @NonNull
        public String toString() {
            return DefaultAuthResetPasswordOptions.class.getSimpleName();
        }
    }

    public static DefaultAuthResetPasswordOptions defaults() {
        return new DefaultAuthResetPasswordOptions(0);
    }
}
