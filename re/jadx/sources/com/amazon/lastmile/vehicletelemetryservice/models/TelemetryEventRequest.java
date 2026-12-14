package com.amazon.lastmile.vehicletelemetryservice.models;

import com.amazon.geospatial.module.GeospatialModule$$ExternalSyntheticLambda5;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX INFO: compiled from: TelemetryEventRequest.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/amazon/lastmile/vehicletelemetryservice/models/TelemetryEventRequest;", "", "<init>", "(Ljava/lang/String;I)V", "VIN", "VEHICLE_SPEED", "GEAR_POSITION", "IGNITION_STATE", "PARKING_BRAKE_ENGAGED", "SEAT_BELT_ENGAGED", "KEYFOB_PROXIMITY", "VEHICLE_LOCATION", "Companion", "vehicle-telemetry-service-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public enum TelemetryEventRequest {
    VIN,
    VEHICLE_SPEED,
    GEAR_POSITION,
    IGNITION_STATE,
    PARKING_BRAKE_ENGAGED,
    SEAT_BELT_ENGAGED,
    KEYFOB_PROXIMITY,
    VEHICLE_LOCATION;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new GeospatialModule$$ExternalSyntheticLambda5(2));

    /* JADX INFO: compiled from: TelemetryEventRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/vehicletelemetryservice/models/TelemetryEventRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/lastmile/vehicletelemetryservice/models/TelemetryEventRequest;", "vehicle-telemetry-service-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) TelemetryEventRequest.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<TelemetryEventRequest> serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createSimpleEnumSerializer("com.amazon.lastmile.vehicletelemetryservice.models.TelemetryEventRequest", values());
    }

    public static EnumEntries<TelemetryEventRequest> getEntries() {
        return $ENTRIES;
    }
}
