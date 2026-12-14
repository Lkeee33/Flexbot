package com.amazon.rabbit.instruction.client.kotlin;

import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapData.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0013\u001a\u00020\rH\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/MapData;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/MapData$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/MapData$Builder;)V", "deliveryLatitude", "", "getDeliveryLatitude", "()D", "deliveryLongitude", "getDeliveryLongitude", "deliveryOrdinal", "", "getDeliveryOrdinal", "()I", "equals", "", "other", "hashCode", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapData {
    private final double deliveryLatitude;
    private final double deliveryLongitude;
    private final int deliveryOrdinal;

    /* JADX INFO: compiled from: MapData.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0015\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0019J\u0006\u0010\u001a\u001a\u00020\u001bR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/MapData$Builder;", "", "<init>", "()V", "internaldeliveryLatitude", "", "getInternaldeliveryLatitude$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Double;", "setInternaldeliveryLatitude$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "internaldeliveryLongitude", "getInternaldeliveryLongitude$RabbitInstructionServiceClient_Kotlin_release", "setInternaldeliveryLongitude$RabbitInstructionServiceClient_Kotlin_release", "internaldeliveryOrdinal", "", "getInternaldeliveryOrdinal$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Integer;", "setInternaldeliveryOrdinal$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "deliveryLatitude", "(Ljava/lang/Double;)Lcom/amazon/rabbit/instruction/client/kotlin/MapData$Builder;", "deliveryLongitude", "deliveryOrdinal", "(Ljava/lang/Integer;)Lcom/amazon/rabbit/instruction/client/kotlin/MapData$Builder;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/MapData;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Double internaldeliveryLatitude;
        private Double internaldeliveryLongitude;
        private Integer internaldeliveryOrdinal;

        public final MapData build() {
            return new MapData(this, null);
        }

        public final Builder deliveryLatitude(Double deliveryLatitude) {
            this.internaldeliveryLatitude = deliveryLatitude;
            return this;
        }

        public final Builder deliveryLongitude(Double deliveryLongitude) {
            this.internaldeliveryLongitude = deliveryLongitude;
            return this;
        }

        public final Builder deliveryOrdinal(Integer deliveryOrdinal) {
            this.internaldeliveryOrdinal = deliveryOrdinal;
            return this;
        }

        /* JADX INFO: renamed from: getInternaldeliveryLatitude$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Double getInternaldeliveryLatitude() {
            return this.internaldeliveryLatitude;
        }

        /* JADX INFO: renamed from: getInternaldeliveryLongitude$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Double getInternaldeliveryLongitude() {
            return this.internaldeliveryLongitude;
        }

        /* JADX INFO: renamed from: getInternaldeliveryOrdinal$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternaldeliveryOrdinal() {
            return this.internaldeliveryOrdinal;
        }

        public final void setInternaldeliveryLatitude$RabbitInstructionServiceClient_Kotlin_release(Double d2) {
            this.internaldeliveryLatitude = d2;
        }

        public final void setInternaldeliveryLongitude$RabbitInstructionServiceClient_Kotlin_release(Double d2) {
            this.internaldeliveryLongitude = d2;
        }

        public final void setInternaldeliveryOrdinal$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internaldeliveryOrdinal = num;
        }
    }

    private MapData(Builder builder) {
        Double internaldeliveryLatitude = builder.getInternaldeliveryLatitude();
        Intrinsics.checkNotNull(internaldeliveryLatitude);
        this.deliveryLatitude = internaldeliveryLatitude.doubleValue();
        Double internaldeliveryLongitude = builder.getInternaldeliveryLongitude();
        Intrinsics.checkNotNull(internaldeliveryLongitude);
        this.deliveryLongitude = internaldeliveryLongitude.doubleValue();
        Integer internaldeliveryOrdinal = builder.getInternaldeliveryOrdinal();
        Intrinsics.checkNotNull(internaldeliveryOrdinal);
        this.deliveryOrdinal = internaldeliveryOrdinal.intValue();
    }

    public /* synthetic */ MapData(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, MapData.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.MapData");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((MapData) other).hashCode()));
    }

    public final double getDeliveryLatitude() {
        return this.deliveryLatitude;
    }

    public final double getDeliveryLongitude() {
        return this.deliveryLongitude;
    }

    public final int getDeliveryOrdinal() {
        return this.deliveryOrdinal;
    }

    public int hashCode() {
        return Integer.hashCode(this.deliveryOrdinal) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.deliveryLongitude, Double.hashCode(this.deliveryLatitude) * 31, 31);
    }
}
