package com.amazon.rabbitkirchhoff.inputs;

import com.amazon.rabbitkirchhoff.consumers.rapidclassification.RAPIDClassification;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: InputDataType.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbitkirchhoff/inputs/InputDataType;", "", "<init>", "(Ljava/lang/String;I)V", RAPIDClassification.BAROMETER_FLOW_NAME, "Gyroscope", RAPIDClassification.LINEAR_ACCEL_FLOW_NAME, RAPIDClassification.MAGNETOMETER_FLOW_NAME, "Location", "SensorLocation", "GNSSMeasurement", "GNSSStatus", "InferredLocation", RAPIDClassification.LIGHT_FLOW_NAME, "MapTrackingNavigation", RAPIDClassification.IN_APP_ACTION_FLOW_NAME, "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum InputDataType {
    Barometer,
    Gyroscope,
    LinearAcceleration,
    Magnetometer,
    Location,
    SensorLocation,
    GNSSMeasurement,
    GNSSStatus,
    InferredLocation,
    Light,
    MapTrackingNavigation,
    InAppAction;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<InputDataType> getEntries() {
        return $ENTRIES;
    }
}
