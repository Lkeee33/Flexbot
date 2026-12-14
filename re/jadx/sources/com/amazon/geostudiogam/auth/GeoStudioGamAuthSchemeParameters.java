package com.amazon.geostudiogam.auth;

import androidx.compose.foundation.ProgressSemanticsKt$$ExternalSyntheticLambda1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeoStudioGamAuthSchemeParameters.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00020\u00002\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/amazon/geostudiogam/auth/GeoStudioGamAuthSchemeParameters;", "", "Lcom/amazon/geostudiogam/auth/GeoStudioGamAuthSchemeParameters$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/auth/GeoStudioGamAuthSchemeParameters$Builder;)V", "toBuilder", "()Lcom/amazon/geostudiogam/auth/GeoStudioGamAuthSchemeParameters$Builder;", "", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/auth/GeoStudioGamAuthSchemeParameters;", "operationName", "Ljava/lang/String;", "getOperationName", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GeoStudioGamAuthSchemeParameters {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String operationName;

    /* JADX INFO: compiled from: GeoStudioGamAuthSchemeParameters.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/amazon/geostudiogam/auth/GeoStudioGamAuthSchemeParameters$Builder;", "", "<init>", "()V", "operationName", "", "getOperationName", "()Ljava/lang/String;", "setOperationName", "(Ljava/lang/String;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/geostudiogam/auth/GeoStudioGamAuthSchemeParameters;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String operationName;

        public final GeoStudioGamAuthSchemeParameters build() {
            return new GeoStudioGamAuthSchemeParameters(this, null);
        }

        public final String getOperationName() {
            return this.operationName;
        }

        public final void setOperationName(String str) {
            this.operationName = str;
        }
    }

    /* JADX INFO: compiled from: GeoStudioGamAuthSchemeParameters.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\nø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/auth/GeoStudioGamAuthSchemeParameters$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/auth/GeoStudioGamAuthSchemeParameters$Builder;", "", "block", "Lcom/amazon/geostudiogam/auth/GeoStudioGamAuthSchemeParameters;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/auth/GeoStudioGamAuthSchemeParameters;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GeoStudioGamAuthSchemeParameters invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private GeoStudioGamAuthSchemeParameters(Builder builder) {
        String operationName = builder.getOperationName();
        if (operationName == null) {
            throw new IllegalArgumentException("operationName is a required auth scheme parameter");
        }
        this.operationName = operationName;
    }

    public /* synthetic */ GeoStudioGamAuthSchemeParameters(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GeoStudioGamAuthSchemeParameters copy$default(GeoStudioGamAuthSchemeParameters geoStudioGamAuthSchemeParameters, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            function1 = new ProgressSemanticsKt$$ExternalSyntheticLambda1(3);
        }
        return geoStudioGamAuthSchemeParameters.copy(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit copy$lambda$0(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        return Unit.INSTANCE;
    }

    public final GeoStudioGamAuthSchemeParameters copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder();
        builder.setOperationName(this.operationName);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GeoStudioGamAuthSchemeParameters) && Intrinsics.areEqual(this.operationName, ((GeoStudioGamAuthSchemeParameters) other).operationName);
    }

    public final String getOperationName() {
        return this.operationName;
    }

    public int hashCode() {
        String str = this.operationName;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.setOperationName(this.operationName);
        return builder;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GeoStudioGamAuthSchemeParameters(");
        sb.append("operationName=" + this.operationName + CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
