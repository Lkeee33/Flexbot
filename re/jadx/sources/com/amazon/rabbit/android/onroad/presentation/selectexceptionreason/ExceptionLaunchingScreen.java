package com.amazon.rabbit.android.onroad.presentation.selectexceptionreason;

import com.amazon.rabbit.android.geofence.statemachineutil.GeofenceMetricsUtility;
import com.amazon.rabbit.android.presentation.delivery.pod.LaunchPhotoOnDeliveryActivity;
import com.amazon.visualnav.internal.ui.tripsafety.TripSafetyMetricConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ExceptionLaunchingScreen.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectexceptionreason/ExceptionLaunchingScreen;", "", "<init>", "(Ljava/lang/String;I)V", TripSafetyMetricConstants.ACTIVITY_NAVIGATION, "OVERVIEW", "SCAN", "STAGING", LaunchPhotoOnDeliveryActivity.REASON_SELECTION, GeofenceMetricsUtility.WORKFLOW_NAME, "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ExceptionLaunchingScreen {
    NAVIGATION,
    OVERVIEW,
    SCAN,
    STAGING,
    REASON_SELECTION,
    GEOFENCE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ExceptionLaunchingScreen> getEntries() {
        return $ENTRIES;
    }
}
