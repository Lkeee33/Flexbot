package com.amazon.geostudiogam.model;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CreateNodeResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001f B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\bR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006!"}, d2 = {"Lcom/amazon/geostudiogam/model/CreateNodeResponse;", "", "Lcom/amazon/geostudiogam/model/CreateNodeResponse$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/CreateNodeResponse$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/CreateNodeResponse;", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "Ljava/lang/String;", "getPlaceId", "trackingId", "getTrackingId", "Lcom/amazon/geostudiogam/model/ValidationResult;", "validationResult", "Lcom/amazon/geostudiogam/model/ValidationResult;", "getValidationResult", "()Lcom/amazon/geostudiogam/model/ValidationResult;", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CreateNodeResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String placeId;
    private final String trackingId;
    private final ValidationResult validationResult;

    /* JADX INFO: compiled from: CreateNodeResponse.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R$\u0010\r\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/amazon/geostudiogam/model/CreateNodeResponse$Builder;", "", "<init>", "()V", "Lcom/amazon/geostudiogam/model/CreateNodeResponse;", "x", "(Lcom/amazon/geostudiogam/model/CreateNodeResponse;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/amazon/geostudiogam/model/CreateNodeResponse;", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/ValidationResult$Builder;", "", "block", "validationResult", "(Lkotlin/jvm/functions/Function1;)V", "correctErrors$GeoStudioGAMKotlinClient", "()Lcom/amazon/geostudiogam/model/CreateNodeResponse$Builder;", "correctErrors", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "Ljava/lang/String;", "getPlaceId", "()Ljava/lang/String;", "setPlaceId", "(Ljava/lang/String;)V", "trackingId", "getTrackingId", "setTrackingId", "Lcom/amazon/geostudiogam/model/ValidationResult;", "Lcom/amazon/geostudiogam/model/ValidationResult;", "getValidationResult", "()Lcom/amazon/geostudiogam/model/ValidationResult;", "setValidationResult", "(Lcom/amazon/geostudiogam/model/ValidationResult;)V", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String placeId;
        private String trackingId;
        private ValidationResult validationResult;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(CreateNodeResponse x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.placeId = x2.getPlaceId();
            this.trackingId = x2.getTrackingId();
            this.validationResult = x2.getValidationResult();
        }

        public final CreateNodeResponse build() {
            return new CreateNodeResponse(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final String getPlaceId() {
            return this.placeId;
        }

        public final String getTrackingId() {
            return this.trackingId;
        }

        public final ValidationResult getValidationResult() {
            return this.validationResult;
        }

        public final void setPlaceId(String str) {
            this.placeId = str;
        }

        public final void setTrackingId(String str) {
            this.trackingId = str;
        }

        public final void setValidationResult(ValidationResult validationResult) {
            this.validationResult = validationResult;
        }

        public final void validationResult(Function1<? super ValidationResult.Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            this.validationResult = CreateNodeResponseKt.comAmazonGeostudiogamModelValidationResultDslBuilderRef.invoke(block);
        }
    }

    /* JADX INFO: compiled from: CreateNodeResponse.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/CreateNodeResponse$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/CreateNodeResponse$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/CreateNodeResponse;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/CreateNodeResponse;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CreateNodeResponse invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private CreateNodeResponse(Builder builder) {
        this.placeId = builder.getPlaceId();
        this.trackingId = builder.getTrackingId();
        this.validationResult = builder.getValidationResult();
    }

    public /* synthetic */ CreateNodeResponse(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ CreateNodeResponse copy$default(CreateNodeResponse createNodeResponse, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.CreateNodeResponse.copy.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Builder builder) {
                    invoke2(builder);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Builder builder) {
                    Intrinsics.checkNotNullParameter(builder, "<this>");
                }
            };
        }
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(createNodeResponse);
        block.invoke(builder);
        return builder.build();
    }

    public final CreateNodeResponse copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || CreateNodeResponse.class != other.getClass()) {
            return false;
        }
        CreateNodeResponse createNodeResponse = (CreateNodeResponse) other;
        return Intrinsics.areEqual(this.placeId, createNodeResponse.placeId) && Intrinsics.areEqual(this.trackingId, createNodeResponse.trackingId) && Intrinsics.areEqual(this.validationResult, createNodeResponse.validationResult);
    }

    public final String getPlaceId() {
        return this.placeId;
    }

    public final String getTrackingId() {
        return this.trackingId;
    }

    public final ValidationResult getValidationResult() {
        return this.validationResult;
    }

    public int hashCode() {
        String str = this.placeId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.trackingId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        ValidationResult validationResult = this.validationResult;
        return iHashCode2 + (validationResult != null ? validationResult.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CreateNodeResponse(");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "placeId=", this.placeId, ",");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "trackingId=", this.trackingId, ",");
        sb.append("validationResult=" + this.validationResult);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
