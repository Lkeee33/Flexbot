package com.amazon.rabbitkirchhoff.consumers.rapidclassification;

import com.amazon.rabbit.android.presentation.pickup.loadingguidance.LoadingGuidanceMetricsHelper;
import com.amazon.rabbit.android.presentation.scan.ScanMetricAttributes;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RAPIDPrediction.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/EventFeature;", "", "<init>", "(Ljava/lang/String;I)V", ScanMetricAttributes.FEATURE_TYPE_PICKUP_SCAN, "DELIVERY_SCAN", "NAV_START", "USER_ENDED_NAV", "SDK_ENDED_NAV", LoadingGuidanceMetricsHelper.SWIPE_TO_FINISH, "PHOTO_ON_DELIVERY", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum EventFeature {
    PICKUP_SCAN,
    DELIVERY_SCAN,
    NAV_START,
    USER_ENDED_NAV,
    SDK_ENDED_NAV,
    SWIPE_TO_FINISH,
    PHOTO_ON_DELIVERY;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<EventFeature> getEntries() {
        return $ENTRIES;
    }
}
