package com.amplifyframework.auth.options;

import androidx.core.util.ObjectsCompat;
import androidx.exifinterface.media.ExifInterface;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: AuthFetchSessionOptions.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0016\u0018\u0000 \u000e2\u00020\u0001:\u0003\u000e\u000f\u0010B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amplifyframework/auth/options/AuthFetchSessionOptions;", "", "forceRefresh", "", "<init>", "(Z)V", "getForceRefresh", "()Z", "hashCode", "", "equals", "other", "toString", "", "Companion", "Builder", "CoreBuilder", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class AuthFetchSessionOptions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean forceRefresh;

    /* JADX INFO: compiled from: AuthFetchSessionOptions.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00002\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\n\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u000bJ\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\f\u001a\u00020\rH\u0016R\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/amplifyframework/auth/options/AuthFetchSessionOptions$Builder;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "value", "", "forceRefresh", "getForceRefresh", "()Z", "getThis", "()Lcom/amplifyframework/auth/options/AuthFetchSessionOptions$Builder;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amplifyframework/auth/options/AuthFetchSessionOptions;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Builder<T extends Builder<T>> {
        private boolean forceRefresh;

        public AuthFetchSessionOptions build() {
            return new AuthFetchSessionOptions(this.forceRefresh);
        }

        public Builder<T> forceRefresh(boolean forceRefresh) {
            this.forceRefresh = forceRefresh;
            return this;
        }

        public final boolean getForceRefresh() {
            return this.forceRefresh;
        }

        public abstract T getThis();
    }

    /* JADX INFO: compiled from: AuthFetchSessionOptions.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\f\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/amplifyframework/auth/options/AuthFetchSessionOptions$Companion;", "", "<init>", "()V", "defaults", "Lcom/amplifyframework/auth/options/AuthFetchSessionOptions;", "builder", "Lcom/amplifyframework/auth/options/AuthFetchSessionOptions$Builder;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Builder<?> builder() {
            return new CoreBuilder();
        }

        @JvmStatic
        public final AuthFetchSessionOptions defaults() {
            return new AuthFetchSessionOptions(false);
        }
    }

    /* JADX INFO: compiled from: AuthFetchSessionOptions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0000H\u0016¨\u0006\u0005"}, d2 = {"Lcom/amplifyframework/auth/options/AuthFetchSessionOptions$CoreBuilder;", "Lcom/amplifyframework/auth/options/AuthFetchSessionOptions$Builder;", "<init>", "()V", "getThis", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CoreBuilder extends Builder<CoreBuilder> {
        @Override // com.amplifyframework.auth.options.AuthFetchSessionOptions.Builder
        public CoreBuilder getThis() {
            return this;
        }
    }

    public AuthFetchSessionOptions(boolean z2) {
        this.forceRefresh = z2;
    }

    @JvmStatic
    public static final Builder<?> builder() {
        return INSTANCE.builder();
    }

    @JvmStatic
    public static final AuthFetchSessionOptions defaults() {
        return INSTANCE.defaults();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !Intrinsics.areEqual(getClass(), other.getClass())) {
            return false;
        }
        return ObjectsCompat.equals(Boolean.valueOf(this.forceRefresh), Boolean.valueOf(((AuthFetchSessionOptions) other).forceRefresh));
    }

    public final boolean getForceRefresh() {
        return this.forceRefresh;
    }

    public int hashCode() {
        return ObjectsCompat.hash(Boolean.valueOf(this.forceRefresh));
    }

    public String toString() {
        return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("AuthFetchSessionOptions{forceRefresh=", VectorFormat.DEFAULT_SUFFIX, this.forceRefresh);
    }
}
