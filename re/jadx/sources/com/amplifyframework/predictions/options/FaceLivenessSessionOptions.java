package com.amplifyframework.predictions.options;

import androidx.exifinterface.media.ExifInterface;
import com.amplifyframework.annotations.InternalAmplifyApi;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FaceLivenessSessionOptions.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0017\u0018\u0000 \u000b2\u00020\u0001:\u0003\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000e"}, d2 = {"Lcom/amplifyframework/predictions/options/FaceLivenessSessionOptions;", "", "<init>", "()V", "hashCode", "", "equals", "", "other", "toString", "", "Companion", "Builder", "CoreBuilder", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@InternalAmplifyApi
public class FaceLivenessSessionOptions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: FaceLivenessSessionOptions.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00002\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/amplifyframework/predictions/options/FaceLivenessSessionOptions$Builder;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "getThis", "()Lcom/amplifyframework/predictions/options/FaceLivenessSessionOptions$Builder;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amplifyframework/predictions/options/FaceLivenessSessionOptions;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Builder<T extends Builder<T>> {
        public FaceLivenessSessionOptions build() {
            return new FaceLivenessSessionOptions();
        }

        public abstract T getThis();
    }

    /* JADX INFO: compiled from: FaceLivenessSessionOptions.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\f\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/amplifyframework/predictions/options/FaceLivenessSessionOptions$Companion;", "", "<init>", "()V", "defaults", "Lcom/amplifyframework/predictions/options/FaceLivenessSessionOptions;", "builder", "Lcom/amplifyframework/predictions/options/FaceLivenessSessionOptions$Builder;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
        public final FaceLivenessSessionOptions defaults() {
            return new FaceLivenessSessionOptions();
        }
    }

    /* JADX INFO: compiled from: FaceLivenessSessionOptions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0000H\u0016¨\u0006\u0005"}, d2 = {"Lcom/amplifyframework/predictions/options/FaceLivenessSessionOptions$CoreBuilder;", "Lcom/amplifyframework/predictions/options/FaceLivenessSessionOptions$Builder;", "<init>", "()V", "getThis", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CoreBuilder extends Builder<CoreBuilder> {
        @Override // com.amplifyframework.predictions.options.FaceLivenessSessionOptions.Builder
        public CoreBuilder getThis() {
            return this;
        }
    }

    @JvmStatic
    public static final Builder<?> builder() {
        return INSTANCE.builder();
    }

    @JvmStatic
    public static final FaceLivenessSessionOptions defaults() {
        return INSTANCE.defaults();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return other != null && Intrinsics.areEqual(getClass(), other.getClass());
    }

    public int hashCode() {
        return getClass().hashCode();
    }

    public String toString() {
        return "FaceLivenessSessionOptions()";
    }
}
