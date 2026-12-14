package com.amazon.rabbit.instruction.client.kotlin;

import com.amazon.rabbit.geostudio.gateway.RabbitIncidentContextProvider;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckInArrivalEventContent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0082\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u0096\u0080\u0004R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CheckInArrivalEventContent;", "Lcom/amazon/rabbit/instruction/client/kotlin/EventContent;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInArrivalEventContent$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/CheckInArrivalEventContent$Builder;)V", "reservationId", "", "getReservationId", "()Ljava/lang/String;", "travelMode", "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInArrivalEventContent$TravelMode;", "getTravelMode", "()Lcom/amazon/rabbit/instruction/client/kotlin/CheckInArrivalEventContent$TravelMode;", "equals", "", "other", "", "hashCode", "", "TravelMode", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CheckInArrivalEventContent extends EventContent {
    private final String reservationId;
    private final TravelMode travelMode;

    /* JADX INFO: compiled from: CheckInArrivalEventContent.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\u0012\u001a\u00020\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CheckInArrivalEventContent$Builder;", "", "<init>", "()V", "internalreservationId", "", "getInternalreservationId$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalreservationId$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internaltravelMode", "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInArrivalEventContent$TravelMode;", "getInternaltravelMode$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/CheckInArrivalEventContent$TravelMode;", "setInternaltravelMode$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/CheckInArrivalEventContent$TravelMode;)V", "reservationId", "travelMode", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInArrivalEventContent;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalreservationId;
        private TravelMode internaltravelMode;

        public final CheckInArrivalEventContent build() {
            return new CheckInArrivalEventContent(this, null);
        }

        /* JADX INFO: renamed from: getInternalreservationId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalreservationId() {
            return this.internalreservationId;
        }

        /* JADX INFO: renamed from: getInternaltravelMode$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final TravelMode getInternaltravelMode() {
            return this.internaltravelMode;
        }

        public final Builder reservationId(String reservationId) {
            this.internalreservationId = reservationId;
            return this;
        }

        public final void setInternalreservationId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalreservationId = str;
        }

        public final void setInternaltravelMode$RabbitInstructionServiceClient_Kotlin_release(TravelMode travelMode) {
            this.internaltravelMode = travelMode;
        }

        public final Builder travelMode(TravelMode travelMode) {
            this.internaltravelMode = travelMode;
            return this;
        }
    }

    /* JADX INFO: compiled from: CheckInArrivalEventContent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CheckInArrivalEventContent$TravelMode;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "WALK", "BICYCLE", "MOTORCYCLE", "CAR", RabbitIncidentContextProvider.NOT_SET, "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum TravelMode {
        WALK("WALK"),
        BICYCLE("BICYCLE"),
        MOTORCYCLE("MOTORCYCLE"),
        CAR("CAR"),
        NOT_SET(RabbitIncidentContextProvider.NOT_SET);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final Object value;

        TravelMode(Object obj) {
            this.value = obj;
        }

        public static EnumEntries<TravelMode> getEntries() {
            return $ENTRIES;
        }

        public final Object getValue() {
            return this.value;
        }
    }

    private CheckInArrivalEventContent(Builder builder) {
        this.reservationId = builder.getInternalreservationId();
        this.travelMode = builder.getInternaltravelMode();
    }

    public /* synthetic */ CheckInArrivalEventContent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, CheckInArrivalEventContent.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.CheckInArrivalEventContent");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((CheckInArrivalEventContent) other).hashCode()));
    }

    public final String getReservationId() {
        return this.reservationId;
    }

    public final TravelMode getTravelMode() {
        return this.travelMode;
    }

    public int hashCode() {
        String str = this.reservationId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        TravelMode travelMode = this.travelMode;
        return iHashCode + (travelMode != null ? travelMode.hashCode() : 0);
    }
}
