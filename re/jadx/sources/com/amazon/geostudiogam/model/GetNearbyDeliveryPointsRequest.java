package com.amazon.geostudiogam.model;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetNearbyDeliveryPointsRequest.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d\u001eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001f"}, d2 = {"Lcom/amazon/geostudiogam/model/GetNearbyDeliveryPointsRequest;", "", "Lcom/amazon/geostudiogam/model/GetNearbyDeliveryPointsRequest$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/GetNearbyDeliveryPointsRequest$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/GetNearbyDeliveryPointsRequest;", "country", "Ljava/lang/String;", "getCountry", "Lcom/amazon/geostudiogam/model/Coordinates;", "currentCenterCoords", "Lcom/amazon/geostudiogam/model/Coordinates;", "getCurrentCenterCoords", "()Lcom/amazon/geostudiogam/model/Coordinates;", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GetNearbyDeliveryPointsRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String country;
    private final Coordinates currentCenterCoords;

    /* JADX INFO: compiled from: GetNearbyDeliveryPointsRequest.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\r\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/amazon/geostudiogam/model/GetNearbyDeliveryPointsRequest$Builder;", "", "<init>", "()V", "Lcom/amazon/geostudiogam/model/GetNearbyDeliveryPointsRequest;", "x", "(Lcom/amazon/geostudiogam/model/GetNearbyDeliveryPointsRequest;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/amazon/geostudiogam/model/GetNearbyDeliveryPointsRequest;", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/Coordinates$Builder;", "", "block", "currentCenterCoords", "(Lkotlin/jvm/functions/Function1;)V", "correctErrors$GeoStudioGAMKotlinClient", "()Lcom/amazon/geostudiogam/model/GetNearbyDeliveryPointsRequest$Builder;", "correctErrors", "", "country", "Ljava/lang/String;", "getCountry", "()Ljava/lang/String;", "setCountry", "(Ljava/lang/String;)V", "Lcom/amazon/geostudiogam/model/Coordinates;", "Lcom/amazon/geostudiogam/model/Coordinates;", "getCurrentCenterCoords", "()Lcom/amazon/geostudiogam/model/Coordinates;", "setCurrentCenterCoords", "(Lcom/amazon/geostudiogam/model/Coordinates;)V", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String country;
        private Coordinates currentCenterCoords;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(GetNearbyDeliveryPointsRequest x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.country = x2.getCountry();
            this.currentCenterCoords = x2.getCurrentCenterCoords();
        }

        public final GetNearbyDeliveryPointsRequest build() {
            return new GetNearbyDeliveryPointsRequest(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final void currentCenterCoords(Function1<? super Coordinates.Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            this.currentCenterCoords = GetNearbyDeliveryPointsRequestKt.comAmazonGeostudiogamModelCoordinatesDslBuilderRef.invoke(block);
        }

        public final String getCountry() {
            return this.country;
        }

        public final Coordinates getCurrentCenterCoords() {
            return this.currentCenterCoords;
        }

        public final void setCountry(String str) {
            this.country = str;
        }

        public final void setCurrentCenterCoords(Coordinates coordinates) {
            this.currentCenterCoords = coordinates;
        }
    }

    /* JADX INFO: compiled from: GetNearbyDeliveryPointsRequest.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/GetNearbyDeliveryPointsRequest$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/GetNearbyDeliveryPointsRequest$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/GetNearbyDeliveryPointsRequest;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/GetNearbyDeliveryPointsRequest;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GetNearbyDeliveryPointsRequest invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private GetNearbyDeliveryPointsRequest(Builder builder) {
        this.country = builder.getCountry();
        this.currentCenterCoords = builder.getCurrentCenterCoords();
    }

    public /* synthetic */ GetNearbyDeliveryPointsRequest(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ GetNearbyDeliveryPointsRequest copy$default(GetNearbyDeliveryPointsRequest getNearbyDeliveryPointsRequest, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.GetNearbyDeliveryPointsRequest.copy.1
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
        Builder builder = new Builder(getNearbyDeliveryPointsRequest);
        block.invoke(builder);
        return builder.build();
    }

    public final GetNearbyDeliveryPointsRequest copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || GetNearbyDeliveryPointsRequest.class != other.getClass()) {
            return false;
        }
        GetNearbyDeliveryPointsRequest getNearbyDeliveryPointsRequest = (GetNearbyDeliveryPointsRequest) other;
        return Intrinsics.areEqual(this.country, getNearbyDeliveryPointsRequest.country) && Intrinsics.areEqual(this.currentCenterCoords, getNearbyDeliveryPointsRequest.currentCenterCoords);
    }

    public final String getCountry() {
        return this.country;
    }

    public final Coordinates getCurrentCenterCoords() {
        return this.currentCenterCoords;
    }

    public int hashCode() {
        String str = this.country;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Coordinates coordinates = this.currentCenterCoords;
        return iHashCode + (coordinates != null ? coordinates.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GetNearbyDeliveryPointsRequest(");
        FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "country=", this.country, ",");
        sb.append("currentCenterCoords=" + this.currentCenterCoords);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
