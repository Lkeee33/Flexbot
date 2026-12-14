package com.amazon.geostudiogam.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetDeliveryStationDataResponse.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001c\u001dB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u0010H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001e"}, d2 = {"Lcom/amazon/geostudiogam/model/GetDeliveryStationDataResponse;", "", "Lcom/amazon/geostudiogam/model/GetDeliveryStationDataResponse$Builder;", "builder", "<init>", "(Lcom/amazon/geostudiogam/model/GetDeliveryStationDataResponse$Builder;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Function1;", "", "block", "copy", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/GetDeliveryStationDataResponse;", "", "stationCodes", "Ljava/util/List;", "getStationCodes", "()Ljava/util/List;", "stationGeoJsons", "getStationGeoJsons", "Companion", "Builder", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GetDeliveryStationDataResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<String> stationCodes;
    private final List<String> stationGeoJsons;

    /* JADX INFO: compiled from: GetDeliveryStationDataResponse.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0011¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010\u0011\u001a\u00020\u0005H\u0001J\r\u0010\u0012\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u0013R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/amazon/geostudiogam/model/GetDeliveryStationDataResponse$Builder;", "", "<init>", "()V", "x", "Lcom/amazon/geostudiogam/model/GetDeliveryStationDataResponse;", "(Lcom/amazon/geostudiogam/model/GetDeliveryStationDataResponse;)V", "stationCodes", "", "", "getStationCodes", "()Ljava/util/List;", "setStationCodes", "(Ljava/util/List;)V", "stationGeoJsons", "getStationGeoJsons", "setStationGeoJsons", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "correctErrors", "correctErrors$GeoStudioGAMKotlinClient", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private List<String> stationCodes;
        private List<String> stationGeoJsons;

        public Builder() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(GetDeliveryStationDataResponse x2) {
            this();
            Intrinsics.checkNotNullParameter(x2, "x");
            this.stationCodes = x2.getStationCodes();
            this.stationGeoJsons = x2.getStationGeoJsons();
        }

        public final GetDeliveryStationDataResponse build() {
            return new GetDeliveryStationDataResponse(this, null);
        }

        public final Builder correctErrors$GeoStudioGAMKotlinClient() {
            return this;
        }

        public final List<String> getStationCodes() {
            return this.stationCodes;
        }

        public final List<String> getStationGeoJsons() {
            return this.stationGeoJsons;
        }

        public final void setStationCodes(List<String> list) {
            this.stationCodes = list;
        }

        public final void setStationGeoJsons(List<String> list) {
            this.stationGeoJsons = list;
        }
    }

    /* JADX INFO: compiled from: GetDeliveryStationDataResponse.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudiogam/model/GetDeliveryStationDataResponse$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/amazon/geostudiogam/model/GetDeliveryStationDataResponse$Builder;", "", "block", "Lcom/amazon/geostudiogam/model/GetDeliveryStationDataResponse;", "invoke", "(Lkotlin/jvm/functions/Function1;)Lcom/amazon/geostudiogam/model/GetDeliveryStationDataResponse;", "GeoStudioGAMKotlinClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GetDeliveryStationDataResponse invoke(Function1<? super Builder, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }
    }

    private GetDeliveryStationDataResponse(Builder builder) {
        this.stationCodes = builder.getStationCodes();
        this.stationGeoJsons = builder.getStationGeoJsons();
    }

    public /* synthetic */ GetDeliveryStationDataResponse(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public static /* synthetic */ GetDeliveryStationDataResponse copy$default(GetDeliveryStationDataResponse getDeliveryStationDataResponse, Function1 block, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            block = new Function1<Builder, Unit>() { // from class: com.amazon.geostudiogam.model.GetDeliveryStationDataResponse.copy.1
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
        Builder builder = new Builder(getDeliveryStationDataResponse);
        block.invoke(builder);
        return builder.build();
    }

    public final GetDeliveryStationDataResponse copy(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder(this);
        block.invoke(builder);
        return builder.build();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || GetDeliveryStationDataResponse.class != other.getClass()) {
            return false;
        }
        GetDeliveryStationDataResponse getDeliveryStationDataResponse = (GetDeliveryStationDataResponse) other;
        return Intrinsics.areEqual(this.stationCodes, getDeliveryStationDataResponse.stationCodes) && Intrinsics.areEqual(this.stationGeoJsons, getDeliveryStationDataResponse.stationGeoJsons);
    }

    public final List<String> getStationCodes() {
        return this.stationCodes;
    }

    public final List<String> getStationGeoJsons() {
        return this.stationGeoJsons;
    }

    public int hashCode() {
        List<String> list = this.stationCodes;
        int iHashCode = (list != null ? list.hashCode() : 0) * 31;
        List<String> list2 = this.stationGeoJsons;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GetDeliveryStationDataResponse(");
        AttributeData$$ExternalSyntheticOutline0.m("stationCodes=", ",", sb, this.stationCodes);
        return AttributeSummary$$ExternalSyntheticOutline0.m("stationGeoJsons=", CrashDetailKeys.CLOSED_PARENTHESIS, sb, this.stationGeoJsons);
    }
}
