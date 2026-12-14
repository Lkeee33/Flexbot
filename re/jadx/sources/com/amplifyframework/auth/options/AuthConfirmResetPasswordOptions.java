package com.amplifyframework.auth.options;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes18.dex */
public abstract class AuthConfirmResetPasswordOptions {

    public static abstract class Builder<T extends Builder<T>> {
        @NonNull
        public abstract AuthConfirmResetPasswordOptions build();

        public abstract T getThis();
    }

    public static final class DefaultAuthConfirmResetPasswordOptions extends AuthConfirmResetPasswordOptions {
        private DefaultAuthConfirmResetPasswordOptions() {
        }

        public /* synthetic */ DefaultAuthConfirmResetPasswordOptions(int i2) {
            this();
        }

        public boolean equals(@Nullable Object obj) {
            return obj instanceof DefaultAuthConfirmResetPasswordOptions;
        }

        public int hashCode() {
            return DefaultAuthConfirmResetPasswordOptions.class.hashCode();
        }

        @NonNull
        public String toString() {
            return DefaultAuthConfirmResetPasswordOptions.class.getSimpleName();
        }
    }

    public static DefaultAuthConfirmResetPasswordOptions defaults() {
        return new DefaultAuthConfirmResetPasswordOptions(0);
    }
}
