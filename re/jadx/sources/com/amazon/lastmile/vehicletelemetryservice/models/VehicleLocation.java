package com.amazon.lastmile.vehicletelemetryservice.models;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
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

/* JADX INFO: compiled from: TelemetryEvent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002#$B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0002HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006%"}, d2 = {"Lcom/amazon/lastmile/vehicletelemetryservice/models/VehicleLocation;", "Lcom/amazon/lastmile/vehicletelemetryservice/models/TelemetryEvent;", "Lcom/amazon/lastmile/vehicletelemetryservice/models/GNSSLocation;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "value", "<init>", "(JLcom/amazon/lastmile/vehicletelemetryservice/models/GNSSLocation;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLcom/amazon/lastmile/vehicletelemetryservice/models/GNSSLocation;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTimestamp", "()J", "getValue", "()Lcom/amazon/lastmile/vehicletelemetryservice/models/GNSSLocation;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$vehicle_telemetry_service_public_release", "$serializer", "Companion", "vehicle-telemetry-service-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class VehicleLocation implements TelemetryEvent<GNSSLocation> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long timestamp;
    private final GNSSLocation value;

    /* JADX INFO: compiled from: TelemetryEvent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/vehicletelemetryservice/models/VehicleLocation$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/vehicletelemetryservice/models/VehicleLocation;", "vehicle-telemetry-service-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<VehicleLocation> serializer() {
            return VehicleLocation$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ VehicleLocation(int i2, long j2, GNSSLocation gNSSLocation, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, VehicleLocation$$serializer.INSTANCE.getDescriptor());
        }
        this.timestamp = j2;
        this.value = gNSSLocation;
    }

    public VehicleLocation(long j2, GNSSLocation value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.timestamp = j2;
        this.value = value;
    }

    public static /* synthetic */ VehicleLocation copy$default(VehicleLocation vehicleLocation, long j2, GNSSLocation gNSSLocation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = vehicleLocation.timestamp;
        }
        if ((i2 & 2) != 0) {
            gNSSLocation = vehicleLocation.value;
        }
        return vehicleLocation.copy(j2, gNSSLocation);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$vehicle_telemetry_service_public_release(VehicleLocation self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeLongElement(serialDesc, 0, self.getTimestamp());
        output.encodeSerializableElement(serialDesc, 1, GNSSLocation$$serializer.INSTANCE, self.getValue());
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GNSSLocation getValue() {
        return this.value;
    }

    public final VehicleLocation copy(long timestamp, GNSSLocation value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new VehicleLocation(timestamp, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleLocation)) {
            return false;
        }
        VehicleLocation vehicleLocation = (VehicleLocation) other;
        return this.timestamp == vehicleLocation.timestamp && Intrinsics.areEqual(this.value, vehicleLocation.value);
    }

    @Override // com.amazon.lastmile.vehicletelemetryservice.models.TelemetryEvent
    public long getTimestamp() {
        return this.timestamp;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.lastmile.vehicletelemetryservice.models.TelemetryEvent
    public GNSSLocation getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode() + (Long.hashCode(this.timestamp) * 31);
    }

    public String toString() {
        return "VehicleLocation(timestamp=" + this.timestamp + ", value=" + this.value + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
