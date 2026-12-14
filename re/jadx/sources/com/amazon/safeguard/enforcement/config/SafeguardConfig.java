package com.amazon.safeguard.enforcement.config;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: SafeguardConfigModels.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002+,B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J1\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006-"}, d2 = {"Lcom/amazon/safeguard/enforcement/config/SafeguardConfig;", "", "version", "", "stationConfig", "Lcom/amazon/safeguard/enforcement/config/StationConfig;", "driverSafetyTelemetry", "Lcom/amazon/safeguard/enforcement/config/DriverSafetyTelemetry;", "driverSafetyEnforcement", "Lcom/amazon/safeguard/enforcement/config/DriverSafetyEnforcement;", "<init>", "(Ljava/lang/String;Lcom/amazon/safeguard/enforcement/config/StationConfig;Lcom/amazon/safeguard/enforcement/config/DriverSafetyTelemetry;Lcom/amazon/safeguard/enforcement/config/DriverSafetyEnforcement;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/amazon/safeguard/enforcement/config/StationConfig;Lcom/amazon/safeguard/enforcement/config/DriverSafetyTelemetry;Lcom/amazon/safeguard/enforcement/config/DriverSafetyEnforcement;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVersion", "()Ljava/lang/String;", "getStationConfig", "()Lcom/amazon/safeguard/enforcement/config/StationConfig;", "getDriverSafetyTelemetry", "()Lcom/amazon/safeguard/enforcement/config/DriverSafetyTelemetry;", "getDriverSafetyEnforcement", "()Lcom/amazon/safeguard/enforcement/config/DriverSafetyEnforcement;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$safeguard_config_public_release", "$serializer", "Companion", "safeguard-config-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class SafeguardConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final DriverSafetyEnforcement driverSafetyEnforcement;
    private final DriverSafetyTelemetry driverSafetyTelemetry;
    private final StationConfig stationConfig;
    private final String version;

    /* JADX INFO: compiled from: SafeguardConfigModels.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/safeguard/enforcement/config/SafeguardConfig$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/safeguard/enforcement/config/SafeguardConfig;", "safeguard-config-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<SafeguardConfig> serializer() {
            return SafeguardConfig$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SafeguardConfig(int i2, String str, StationConfig stationConfig, DriverSafetyTelemetry driverSafetyTelemetry, DriverSafetyEnforcement driverSafetyEnforcement, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i2 & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 15, SafeguardConfig$$serializer.INSTANCE.getDescriptor());
        }
        this.version = str;
        this.stationConfig = stationConfig;
        this.driverSafetyTelemetry = driverSafetyTelemetry;
        this.driverSafetyEnforcement = driverSafetyEnforcement;
    }

    public SafeguardConfig(String version, StationConfig stationConfig, DriverSafetyTelemetry driverSafetyTelemetry, DriverSafetyEnforcement driverSafetyEnforcement) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(stationConfig, "stationConfig");
        Intrinsics.checkNotNullParameter(driverSafetyTelemetry, "driverSafetyTelemetry");
        Intrinsics.checkNotNullParameter(driverSafetyEnforcement, "driverSafetyEnforcement");
        this.version = version;
        this.stationConfig = stationConfig;
        this.driverSafetyTelemetry = driverSafetyTelemetry;
        this.driverSafetyEnforcement = driverSafetyEnforcement;
    }

    public static /* synthetic */ SafeguardConfig copy$default(SafeguardConfig safeguardConfig, String str, StationConfig stationConfig, DriverSafetyTelemetry driverSafetyTelemetry, DriverSafetyEnforcement driverSafetyEnforcement, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = safeguardConfig.version;
        }
        if ((i2 & 2) != 0) {
            stationConfig = safeguardConfig.stationConfig;
        }
        if ((i2 & 4) != 0) {
            driverSafetyTelemetry = safeguardConfig.driverSafetyTelemetry;
        }
        if ((i2 & 8) != 0) {
            driverSafetyEnforcement = safeguardConfig.driverSafetyEnforcement;
        }
        return safeguardConfig.copy(str, stationConfig, driverSafetyTelemetry, driverSafetyEnforcement);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$safeguard_config_public_release(SafeguardConfig self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.version);
        output.encodeSerializableElement(serialDesc, 1, StationConfig$$serializer.INSTANCE, self.stationConfig);
        output.encodeSerializableElement(serialDesc, 2, DriverSafetyTelemetry$$serializer.INSTANCE, self.driverSafetyTelemetry);
        output.encodeSerializableElement(serialDesc, 3, DriverSafetyEnforcement$$serializer.INSTANCE, self.driverSafetyEnforcement);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StationConfig getStationConfig() {
        return this.stationConfig;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DriverSafetyTelemetry getDriverSafetyTelemetry() {
        return this.driverSafetyTelemetry;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DriverSafetyEnforcement getDriverSafetyEnforcement() {
        return this.driverSafetyEnforcement;
    }

    public final SafeguardConfig copy(String version, StationConfig stationConfig, DriverSafetyTelemetry driverSafetyTelemetry, DriverSafetyEnforcement driverSafetyEnforcement) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(stationConfig, "stationConfig");
        Intrinsics.checkNotNullParameter(driverSafetyTelemetry, "driverSafetyTelemetry");
        Intrinsics.checkNotNullParameter(driverSafetyEnforcement, "driverSafetyEnforcement");
        return new SafeguardConfig(version, stationConfig, driverSafetyTelemetry, driverSafetyEnforcement);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SafeguardConfig)) {
            return false;
        }
        SafeguardConfig safeguardConfig = (SafeguardConfig) other;
        return Intrinsics.areEqual(this.version, safeguardConfig.version) && Intrinsics.areEqual(this.stationConfig, safeguardConfig.stationConfig) && Intrinsics.areEqual(this.driverSafetyTelemetry, safeguardConfig.driverSafetyTelemetry) && Intrinsics.areEqual(this.driverSafetyEnforcement, safeguardConfig.driverSafetyEnforcement);
    }

    public final DriverSafetyEnforcement getDriverSafetyEnforcement() {
        return this.driverSafetyEnforcement;
    }

    public final DriverSafetyTelemetry getDriverSafetyTelemetry() {
        return this.driverSafetyTelemetry;
    }

    public final StationConfig getStationConfig() {
        return this.stationConfig;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.driverSafetyEnforcement.hashCode() + ((this.driverSafetyTelemetry.hashCode() + ((this.stationConfig.hashCode() + (this.version.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "SafeguardConfig(version=" + this.version + ", stationConfig=" + this.stationConfig + ", driverSafetyTelemetry=" + this.driverSafetyTelemetry + ", driverSafetyEnforcement=" + this.driverSafetyEnforcement + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
