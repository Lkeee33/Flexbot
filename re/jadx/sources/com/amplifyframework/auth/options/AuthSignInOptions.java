package com.amplifyframework.auth.options;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes18.dex */
public abstract class AuthSignInOptions {

    public static abstract class Builder<T extends Builder<T>> {
        @NonNull
        public abstract AuthSignInOptions build();

        public abstract T getThis();
    }

    public static final class DefaultAuthSignInOptions extends AuthSignInOptions {
        private DefaultAuthSignInOptions() {
        }

        public /* synthetic */ DefaultAuthSignInOptions(int i2) {
            this();
        }

        public boolean equals(@Nullable Object obj) {
            return obj instanceof DefaultAuthSignInOptions;
        }

        public int hashCode() {
            return DefaultAuthSignInOptions.class.hashCode();
        }

        @NonNull
        public String toString() {
            return DefaultAuthSignInOptions.class.getSimpleName();
        }
    }

    public static DefaultAuthSignInOptions defaults() {
        return new DefaultAuthSignInOptions(0);
    }
}
