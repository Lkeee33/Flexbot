package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeoCoordinates.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/GeoCoordinates;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/GeoCoordinates$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/GeoCoordinates$Builder;)V", "latitude", "", "getLatitude", "()D", "longitude", "getLongitude", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GeoCoordinates {
    private final double latitude;
    private final double longitude;

    /* JADX INFO: compiled from: GeoCoordinates.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u000e\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000fJ\u0006\u0010\u0011\u001a\u00020\u0012R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/GeoCoordinates$Builder;", "", "<init>", "()V", "internallatitude", "", "getInternallatitude$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Double;", "setInternallatitude$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "internallongitude", "getInternallongitude$RabbitInstructionServiceClient_Kotlin_release", "setInternallongitude$RabbitInstructionServiceClient_Kotlin_release", "latitude", "(Ljava/lang/Double;)Lcom/amazon/rabbit/instruction/client/kotlin/GeoCoordinates$Builder;", "longitude", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/GeoCoordinates;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Double internallatitude;
        private Double internallongitude;

        public final GeoCoordinates build() {
            return new GeoCoordinates(this, null);
        }

        /* JADX INFO: renamed from: getInternallatitude$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Double getInternallatitude() {
            return this.internallatitude;
        }

        /* JADX INFO: renamed from: getInternallongitude$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Double getInternallongitude() {
            return this.internallongitude;
        }

        public final Builder latitude(Double latitude) {
            this.internallatitude = latitude;
            return this;
        }

        public final Builder longitude(Double longitude) {
            this.internallongitude = longitude;
            return this;
        }

        public final void setInternallatitude$RabbitInstructionServiceClient_Kotlin_release(Double d2) {
            this.internallatitude = d2;
        }

        public final void setInternallongitude$RabbitInstructionServiceClient_Kotlin_release(Double d2) {
            this.internallongitude = d2;
        }
    }

    private GeoCoordinates(Builder builder) {
        Double internallatitude = builder.getInternallatitude();
        Intrinsics.checkNotNull(internallatitude);
        this.latitude = internallatitude.doubleValue();
        Double internallongitude = builder.getInternallongitude();
        Intrinsics.checkNotNull(internallongitude);
        this.longitude = internallongitude.doubleValue();
    }

    public /* synthetic */ GeoCoordinates(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, GeoCoordinates.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.GeoCoordinates");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((GeoCoordinates) other).hashCode()));
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        return Double.hashCode(this.longitude) + (Double.hashCode(this.latitude) * 31);
    }
}
