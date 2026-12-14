package com.amplifyframework.auth.options;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes18.dex */
public abstract class AuthVerifyTOTPSetupOptions {

    public static abstract class Builder<T extends Builder<T>> {
        public abstract AuthVerifyTOTPSetupOptions build();

        public abstract T getThis();
    }

    public static final class DefaultAuthVerifyTOTPSetupOptions extends AuthVerifyTOTPSetupOptions {
        private DefaultAuthVerifyTOTPSetupOptions() {
        }

        public /* synthetic */ DefaultAuthVerifyTOTPSetupOptions(int i2) {
            this();
        }

        public boolean equals(@Nullable Object obj) {
            return obj instanceof DefaultAuthVerifyTOTPSetupOptions;
        }

        public int hashCode() {
            return DefaultAuthVerifyTOTPSetupOptions.class.hashCode();
        }

        @NonNull
        public String toString() {
            return DefaultAuthVerifyTOTPSetupOptions.class.getSimpleName();
        }
    }

    public static DefaultAuthVerifyTOTPSetupOptions defaults() {
        return new DefaultAuthVerifyTOTPSetupOptions(0);
    }
}
