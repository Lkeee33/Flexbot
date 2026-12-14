package com.amplifyframework.auth.options;

import androidx.exifinterface.media.ExifInterface;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AuthAssociateWebAuthnCredentialsOptions.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b&\u0018\u0000 \u00042\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/amplifyframework/auth/options/AuthAssociateWebAuthnCredentialsOptions;", "", "<init>", "()V", "Companion", "Builder", "DefaultAuthAssociateWebAuthnCredentialOptions", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AuthAssociateWebAuthnCredentialsOptions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: AuthAssociateWebAuthnCredentialsOptions.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00002\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/amplifyframework/auth/options/AuthAssociateWebAuthnCredentialsOptions$Builder;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "getThis", "()Lcom/amplifyframework/auth/options/AuthAssociateWebAuthnCredentialsOptions$Builder;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amplifyframework/auth/options/AuthAssociateWebAuthnCredentialsOptions;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Builder<T extends Builder<T>> {
        public abstract AuthAssociateWebAuthnCredentialsOptions build();

        public abstract T getThis();
    }

    /* JADX INFO: compiled from: AuthAssociateWebAuthnCredentialsOptions.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/amplifyframework/auth/options/AuthAssociateWebAuthnCredentialsOptions$Companion;", "", "<init>", "()V", "defaults", "Lcom/amplifyframework/auth/options/AuthAssociateWebAuthnCredentialsOptions;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final AuthAssociateWebAuthnCredentialsOptions defaults() {
            return new DefaultAuthAssociateWebAuthnCredentialOptions();
        }
    }

    /* JADX INFO: compiled from: AuthAssociateWebAuthnCredentialsOptions.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007H\u0016J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002¨\u0006\r"}, d2 = {"Lcom/amplifyframework/auth/options/AuthAssociateWebAuthnCredentialsOptions$DefaultAuthAssociateWebAuthnCredentialOptions;", "Lcom/amplifyframework/auth/options/AuthAssociateWebAuthnCredentialsOptions;", "<init>", "()V", "hashCode", "", "toString", "", "kotlin.jvm.PlatformType", "equals", "", "other", "", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultAuthAssociateWebAuthnCredentialOptions extends AuthAssociateWebAuthnCredentialsOptions {
        public boolean equals(Object other) {
            return other instanceof DefaultAuthAssociateWebAuthnCredentialOptions;
        }

        public int hashCode() {
            return DefaultAuthAssociateWebAuthnCredentialOptions.class.hashCode();
        }

        public String toString() {
            return DefaultAuthAssociateWebAuthnCredentialOptions.class.getSimpleName();
        }
    }

    @JvmStatic
    public static final AuthAssociateWebAuthnCredentialsOptions defaults() {
        return INSTANCE.defaults();
    }
}
