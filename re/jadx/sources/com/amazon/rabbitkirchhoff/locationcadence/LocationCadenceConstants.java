package com.amazon.rabbitkirchhoff.locationcadence;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationCadenceConstants.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbitkirchhoff/locationcadence/LocationCadenceConstants;", "", "<init>", "()V", "topicName", "", "environment", "region", "TOPIC_PREFIX", "TEST_SUFFIX", "GAMMA_ENVIRONMENT", "VERSION", "", "COMMAND_BOOST_LOCATION", "STREAM_LOCATION", "DEFAULT_BOOSTED_INTERVAL_SECONDS", "DEFAULT_MIN_INTERVAL_SECONDS", "DEFAULT_MAX_INTERVAL_SECONDS", "DEFAULT_MAX_BOOST_DURATION_SECONDS", "DEFAULT_MIN_BATTERY_PERCENT_TO_BOOST", "DEFAULT_BOOST_WHILE_CHARGING_IGNORES_BATTERY", "", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocationCadenceConstants {
    public static final String COMMAND_BOOST_LOCATION = "BOOST_LOCATION";
    public static final int DEFAULT_BOOSTED_INTERVAL_SECONDS = 5;
    public static final boolean DEFAULT_BOOST_WHILE_CHARGING_IGNORES_BATTERY = true;
    public static final int DEFAULT_MAX_BOOST_DURATION_SECONDS = 7200;
    public static final int DEFAULT_MAX_INTERVAL_SECONDS = 30;
    public static final int DEFAULT_MIN_BATTERY_PERCENT_TO_BOOST = 10;
    public static final int DEFAULT_MIN_INTERVAL_SECONDS = 3;
    private static final String GAMMA_ENVIRONMENT = "GAMMA";
    public static final LocationCadenceConstants INSTANCE = new LocationCadenceConstants();
    public static final String STREAM_LOCATION = "LOCATION";
    private static final String TEST_SUFFIX = "Test";
    private static final String TOPIC_PREFIX = "SensorHub-LocationCadence";
    public static final int VERSION = 1;

    private LocationCadenceConstants() {
    }

    public final String topicName(String environment, String region) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(region, "region");
        return Intrinsics.areEqual(environment, "GAMMA") ? "SensorHub-LocationCadence-Test" : TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("SensorHub-LocationCadence-", region);
    }
}
