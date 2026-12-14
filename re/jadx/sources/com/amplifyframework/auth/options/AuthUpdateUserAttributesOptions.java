package com.amplifyframework.auth.options;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes18.dex */
public abstract class AuthUpdateUserAttributesOptions {

    public static abstract class Builder<T extends Builder<T>> {
        @NonNull
        public abstract AuthUpdateUserAttributesOptions build();

        public abstract T getThis();
    }

    public static final class DefaultAuthUpdateUserAttributesOptions extends AuthUpdateUserAttributesOptions {
        private DefaultAuthUpdateUserAttributesOptions() {
        }

        public /* synthetic */ DefaultAuthUpdateUserAttributesOptions(int i2) {
            this();
        }

        public boolean equals(@Nullable Object obj) {
            return obj instanceof DefaultAuthUpdateUserAttributesOptions;
        }

        public int hashCode() {
            return DefaultAuthUpdateUserAttributesOptions.class.hashCode();
        }

        @NonNull
        public String toString() {
            return DefaultAuthUpdateUserAttributesOptions.class.getSimpleName();
        }
    }

    public static DefaultAuthUpdateUserAttributesOptions defaults() {
        return new DefaultAuthUpdateUserAttributesOptions(0);
    }
}
