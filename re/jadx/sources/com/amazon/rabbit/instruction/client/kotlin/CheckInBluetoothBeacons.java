package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckInBluetoothBeacons.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0082\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u0096\u0080\u0004R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CheckInBluetoothBeacons;", "Lcom/amazon/rabbit/instruction/client/kotlin/Content;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInBluetoothBeacons$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/CheckInBluetoothBeacons$Builder;)V", "siteBeaconConfigMap", "", "", "getSiteBeaconConfigMap", "()Ljava/util/Map;", "beaconsAvailable", "", "getBeaconsAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "equals", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CheckInBluetoothBeacons extends Content {
    private final Boolean beaconsAvailable;
    private final Map<String, String> siteBeaconConfigMap;

    /* JADX INFO: compiled from: CheckInBluetoothBeacons.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0012\u001a\u00020\u00002\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0015\u0010\u0013\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u0014J\u0006\u0010\u0015\u001a\u00020\u0016R(\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CheckInBluetoothBeacons$Builder;", "", "<init>", "()V", "internalsiteBeaconConfigMap", "", "", "getInternalsiteBeaconConfigMap$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/Map;", "setInternalsiteBeaconConfigMap$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/Map;)V", "internalbeaconsAvailable", "", "getInternalbeaconsAvailable$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Boolean;", "setInternalbeaconsAvailable$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "siteBeaconConfigMap", "beaconsAvailable", "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/instruction/client/kotlin/CheckInBluetoothBeacons$Builder;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInBluetoothBeacons;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Boolean internalbeaconsAvailable;
        private Map<String, String> internalsiteBeaconConfigMap;

        public final Builder beaconsAvailable(Boolean beaconsAvailable) {
            this.internalbeaconsAvailable = beaconsAvailable;
            return this;
        }

        public final CheckInBluetoothBeacons build() {
            return new CheckInBluetoothBeacons(this, null);
        }

        /* JADX INFO: renamed from: getInternalbeaconsAvailable$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalbeaconsAvailable() {
            return this.internalbeaconsAvailable;
        }

        public final Map<String, String> getInternalsiteBeaconConfigMap$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalsiteBeaconConfigMap;
        }

        public final void setInternalbeaconsAvailable$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalbeaconsAvailable = bool;
        }

        public final void setInternalsiteBeaconConfigMap$RabbitInstructionServiceClient_Kotlin_release(Map<String, String> map) {
            this.internalsiteBeaconConfigMap = map;
        }

        public final Builder siteBeaconConfigMap(Map<String, String> siteBeaconConfigMap) {
            this.internalsiteBeaconConfigMap = siteBeaconConfigMap;
            return this;
        }
    }

    private CheckInBluetoothBeacons(Builder builder) {
        Map<String, String> internalsiteBeaconConfigMap$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalsiteBeaconConfigMap$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalsiteBeaconConfigMap$RabbitInstructionServiceClient_Kotlin_release);
        this.siteBeaconConfigMap = internalsiteBeaconConfigMap$RabbitInstructionServiceClient_Kotlin_release;
        this.beaconsAvailable = builder.getInternalbeaconsAvailable();
    }

    public /* synthetic */ CheckInBluetoothBeacons(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, CheckInBluetoothBeacons.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.CheckInBluetoothBeacons");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((CheckInBluetoothBeacons) other).hashCode()));
    }

    public final Boolean getBeaconsAvailable() {
        return this.beaconsAvailable;
    }

    public final Map<String, String> getSiteBeaconConfigMap() {
        return this.siteBeaconConfigMap;
    }

    public int hashCode() {
        int iHashCode = this.siteBeaconConfigMap.hashCode() * 31;
        Boolean bool = this.beaconsAvailable;
        return iHashCode + (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0);
    }
}
