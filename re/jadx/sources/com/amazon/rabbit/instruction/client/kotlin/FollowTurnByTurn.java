package com.amazon.rabbit.instruction.client.kotlin;

import a.J$$ExternalSyntheticOutline0;
import com.amazon.rabbit.geostudio.gateway.RabbitIncidentContextProvider;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FollowTurnByTurn.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003$%&B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010 \u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\"\u001a\u00020#H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001e¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$Builder;)V", "destinationLocation", "Lcom/amazon/rabbit/instruction/client/kotlin/Location;", "getDestinationLocation", "()Lcom/amazon/rabbit/instruction/client/kotlin/Location;", "isTurnByTurnEnabled", "", "()Z", "travelMode", "Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$TravelMode;", "getTravelMode", "()Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$TravelMode;", "destinationType", "Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$DestinationType;", "getDestinationType", "()Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$DestinationType;", "stopGeoCoordinates", "Lcom/amazon/rabbit/instruction/client/kotlin/GeoCoordinates;", "getStopGeoCoordinates", "()Lcom/amazon/rabbit/instruction/client/kotlin/GeoCoordinates;", "roadSideGeoCoordinates", "getRoadSideGeoCoordinates", "arrivalGeofenceRadius", "", "getArrivalGeofenceRadius", "()Ljava/lang/Double;", "Ljava/lang/Double;", "equals", "other", "hashCode", "", "TravelMode", "DestinationType", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FollowTurnByTurn {
    private final Double arrivalGeofenceRadius;
    private final Location destinationLocation;
    private final DestinationType destinationType;
    private final boolean isTurnByTurnEnabled;
    private final GeoCoordinates roadSideGeoCoordinates;
    private final GeoCoordinates stopGeoCoordinates;
    private final TravelMode travelMode;

    /* JADX INFO: compiled from: FollowTurnByTurn.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010-\u001a\u00020\u00002\b\u0010-\u001a\u0004\u0018\u00010\u0005J\u0010\u0010.\u001a\u00020\u00002\b\u0010.\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010/\u001a\u00020\u00002\b\u0010/\u001a\u0004\u0018\u00010\u0005J\u0015\u00100\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u00101J\u0010\u00102\u001a\u00020\u00002\b\u00102\u001a\u0004\u0018\u00010\u001bJ\u0015\u00103\u001a\u00020\u00002\b\u00103\u001a\u0004\u0018\u00010!¢\u0006\u0002\u00104J\u0010\u00105\u001a\u00020\u00002\b\u00105\u001a\u0004\u0018\u00010(J\u0006\u00106\u001a\u000207R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010 \u001a\u0004\u0018\u00010!X\u0080\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u00068"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$Builder;", "", "<init>", "()V", "internalstopGeoCoordinates", "Lcom/amazon/rabbit/instruction/client/kotlin/GeoCoordinates;", "getInternalstopGeoCoordinates$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/GeoCoordinates;", "setInternalstopGeoCoordinates$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/GeoCoordinates;)V", "internaldestinationLocation", "Lcom/amazon/rabbit/instruction/client/kotlin/Location;", "getInternaldestinationLocation$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/Location;", "setInternaldestinationLocation$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/Location;)V", "internalroadSideGeoCoordinates", "getInternalroadSideGeoCoordinates$RabbitInstructionServiceClient_Kotlin_release", "setInternalroadSideGeoCoordinates$RabbitInstructionServiceClient_Kotlin_release", "internalisTurnByTurnEnabled", "", "getInternalisTurnByTurnEnabled$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Boolean;", "setInternalisTurnByTurnEnabled$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "internaltravelMode", "Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$TravelMode;", "getInternaltravelMode$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$TravelMode;", "setInternaltravelMode$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$TravelMode;)V", "internalarrivalGeofenceRadius", "", "getInternalarrivalGeofenceRadius$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Double;", "setInternalarrivalGeofenceRadius$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "internaldestinationType", "Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$DestinationType;", "getInternaldestinationType$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$DestinationType;", "setInternaldestinationType$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$DestinationType;)V", "stopGeoCoordinates", "destinationLocation", "roadSideGeoCoordinates", "isTurnByTurnEnabled", "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$Builder;", "travelMode", "arrivalGeofenceRadius", "(Ljava/lang/Double;)Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$Builder;", "destinationType", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Double internalarrivalGeofenceRadius;
        private Location internaldestinationLocation;
        private DestinationType internaldestinationType;
        private Boolean internalisTurnByTurnEnabled;
        private GeoCoordinates internalroadSideGeoCoordinates;
        private GeoCoordinates internalstopGeoCoordinates;
        private TravelMode internaltravelMode;

        public final Builder arrivalGeofenceRadius(Double arrivalGeofenceRadius) {
            this.internalarrivalGeofenceRadius = arrivalGeofenceRadius;
            return this;
        }

        public final FollowTurnByTurn build() {
            return new FollowTurnByTurn(this, null);
        }

        public final Builder destinationLocation(Location destinationLocation) {
            this.internaldestinationLocation = destinationLocation;
            return this;
        }

        public final Builder destinationType(DestinationType destinationType) {
            this.internaldestinationType = destinationType;
            return this;
        }

        /* JADX INFO: renamed from: getInternalarrivalGeofenceRadius$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Double getInternalarrivalGeofenceRadius() {
            return this.internalarrivalGeofenceRadius;
        }

        /* JADX INFO: renamed from: getInternaldestinationLocation$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Location getInternaldestinationLocation() {
            return this.internaldestinationLocation;
        }

        /* JADX INFO: renamed from: getInternaldestinationType$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final DestinationType getInternaldestinationType() {
            return this.internaldestinationType;
        }

        /* JADX INFO: renamed from: getInternalisTurnByTurnEnabled$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalisTurnByTurnEnabled() {
            return this.internalisTurnByTurnEnabled;
        }

        /* JADX INFO: renamed from: getInternalroadSideGeoCoordinates$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final GeoCoordinates getInternalroadSideGeoCoordinates() {
            return this.internalroadSideGeoCoordinates;
        }

        /* JADX INFO: renamed from: getInternalstopGeoCoordinates$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final GeoCoordinates getInternalstopGeoCoordinates() {
            return this.internalstopGeoCoordinates;
        }

        /* JADX INFO: renamed from: getInternaltravelMode$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final TravelMode getInternaltravelMode() {
            return this.internaltravelMode;
        }

        public final Builder isTurnByTurnEnabled(Boolean isTurnByTurnEnabled) {
            this.internalisTurnByTurnEnabled = isTurnByTurnEnabled;
            return this;
        }

        public final Builder roadSideGeoCoordinates(GeoCoordinates roadSideGeoCoordinates) {
            this.internalroadSideGeoCoordinates = roadSideGeoCoordinates;
            return this;
        }

        public final void setInternalarrivalGeofenceRadius$RabbitInstructionServiceClient_Kotlin_release(Double d2) {
            this.internalarrivalGeofenceRadius = d2;
        }

        public final void setInternaldestinationLocation$RabbitInstructionServiceClient_Kotlin_release(Location location) {
            this.internaldestinationLocation = location;
        }

        public final void setInternaldestinationType$RabbitInstructionServiceClient_Kotlin_release(DestinationType destinationType) {
            this.internaldestinationType = destinationType;
        }

        public final void setInternalisTurnByTurnEnabled$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalisTurnByTurnEnabled = bool;
        }

        public final void setInternalroadSideGeoCoordinates$RabbitInstructionServiceClient_Kotlin_release(GeoCoordinates geoCoordinates) {
            this.internalroadSideGeoCoordinates = geoCoordinates;
        }

        public final void setInternalstopGeoCoordinates$RabbitInstructionServiceClient_Kotlin_release(GeoCoordinates geoCoordinates) {
            this.internalstopGeoCoordinates = geoCoordinates;
        }

        public final void setInternaltravelMode$RabbitInstructionServiceClient_Kotlin_release(TravelMode travelMode) {
            this.internaltravelMode = travelMode;
        }

        public final Builder stopGeoCoordinates(GeoCoordinates stopGeoCoordinates) {
            this.internalstopGeoCoordinates = stopGeoCoordinates;
            return this;
        }

        public final Builder travelMode(TravelMode travelMode) {
            this.internaltravelMode = travelMode;
            return this;
        }
    }

    /* JADX INFO: compiled from: FollowTurnByTurn.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$DestinationType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "DELIVERY", "PICKUP", "EXCHANGE", "WAITING_AREA", "STATION", "COMMINGLED", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum DestinationType {
        DELIVERY("DELIVERY"),
        PICKUP("PICKUP"),
        EXCHANGE("EXCHANGE"),
        WAITING_AREA("WAITING_AREA"),
        STATION("STATION"),
        COMMINGLED("COMMINGLED");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final Object value;

        DestinationType(Object obj) {
            this.value = obj;
        }

        public static EnumEntries<DestinationType> getEntries() {
            return $ENTRIES;
        }

        public final Object getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: FollowTurnByTurn.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/FollowTurnByTurn$TravelMode;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "WALK", "BICYCLE", "MOTORCYCLE", "CAR", RabbitIncidentContextProvider.NOT_SET, "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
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

    private FollowTurnByTurn(Builder builder) {
        Location internaldestinationLocation = builder.getInternaldestinationLocation();
        Intrinsics.checkNotNull(internaldestinationLocation);
        this.destinationLocation = internaldestinationLocation;
        Boolean internalisTurnByTurnEnabled = builder.getInternalisTurnByTurnEnabled();
        Intrinsics.checkNotNull(internalisTurnByTurnEnabled);
        this.isTurnByTurnEnabled = internalisTurnByTurnEnabled.booleanValue();
        TravelMode internaltravelMode = builder.getInternaltravelMode();
        Intrinsics.checkNotNull(internaltravelMode);
        this.travelMode = internaltravelMode;
        DestinationType internaldestinationType = builder.getInternaldestinationType();
        Intrinsics.checkNotNull(internaldestinationType);
        this.destinationType = internaldestinationType;
        this.stopGeoCoordinates = builder.getInternalstopGeoCoordinates();
        this.roadSideGeoCoordinates = builder.getInternalroadSideGeoCoordinates();
        this.arrivalGeofenceRadius = builder.getInternalarrivalGeofenceRadius();
    }

    public /* synthetic */ FollowTurnByTurn(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, FollowTurnByTurn.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.FollowTurnByTurn");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((FollowTurnByTurn) other).hashCode()));
    }

    public final Double getArrivalGeofenceRadius() {
        return this.arrivalGeofenceRadius;
    }

    public final Location getDestinationLocation() {
        return this.destinationLocation;
    }

    public final DestinationType getDestinationType() {
        return this.destinationType;
    }

    public final GeoCoordinates getRoadSideGeoCoordinates() {
        return this.roadSideGeoCoordinates;
    }

    public final GeoCoordinates getStopGeoCoordinates() {
        return this.stopGeoCoordinates;
    }

    public final TravelMode getTravelMode() {
        return this.travelMode;
    }

    public int hashCode() {
        GeoCoordinates geoCoordinates = this.stopGeoCoordinates;
        String string = geoCoordinates != null ? geoCoordinates.toString() : null;
        int iHashCode = (this.destinationLocation.toString().hashCode() + ((string != null ? string.hashCode() : 0) * 31)) * 31;
        GeoCoordinates geoCoordinates2 = this.roadSideGeoCoordinates;
        String string2 = geoCoordinates2 != null ? geoCoordinates2.toString() : null;
        int iHashCode2 = (this.travelMode.hashCode() + J$$ExternalSyntheticOutline0.m((iHashCode + (string2 != null ? string2.hashCode() : 0)) * 31, 31, this.isTurnByTurnEnabled)) * 31;
        Double d2 = this.arrivalGeofenceRadius;
        return this.destinationType.hashCode() + ((iHashCode2 + (d2 != null ? Double.hashCode(d2.doubleValue()) : 0)) * 31);
    }

    /* JADX INFO: renamed from: isTurnByTurnEnabled, reason: from getter */
    public final boolean getIsTurnByTurnEnabled() {
        return this.isTurnByTurnEnabled;
    }
}
