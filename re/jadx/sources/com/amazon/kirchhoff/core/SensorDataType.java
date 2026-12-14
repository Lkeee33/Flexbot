package com.amazon.kirchhoff.core;

import com.amazon.rabbitkirchhoff.consumers.rapidclassification.RAPIDClassification;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: SensorDataTypes.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/kirchhoff/core/SensorDataType;", "", "<init>", "(Ljava/lang/String;I)V", "Acceleration", "Gyro", "Attitude", RAPIDClassification.MAGNETOMETER_FLOW_NAME, "Gravity", RAPIDClassification.ACCELEROMETER_FLOW_NAME, "Position", "Direction", "Heading", RAPIDClassification.BAROMETER_FLOW_NAME, RAPIDClassification.GNSS_STATUS_FLOW_NAME, RAPIDClassification.GNSS_MEASUREMENT_FLOW_NAME, RAPIDClassification.LIGHT_FLOW_NAME, "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SensorDataType {
    Acceleration,
    Gyro,
    Attitude,
    Magnetometer,
    Gravity,
    Accelerometer,
    Position,
    Direction,
    Heading,
    Barometer,
    GnssStatus,
    GnssMeasurement,
    Light;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<SensorDataType> getEntries() {
        return $ENTRIES;
    }
}
