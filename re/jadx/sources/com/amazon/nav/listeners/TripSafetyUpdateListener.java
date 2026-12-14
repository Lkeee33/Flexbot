package com.amazon.nav.listeners;

import com.amazon.nav.tripsafety.SafetyCuesData;
import com.amazon.nav.tripsafety.TripSummaryData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TripSafetyUpdateListener.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nav/listeners/TripSafetyUpdateListener;", "", "onTripSummaryUpdated", "", "data", "Lcom/amazon/nav/tripsafety/TripSummaryData;", "onSafetyCuesUpdated", "Lcom/amazon/nav/tripsafety/SafetyCuesData;", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TripSafetyUpdateListener {

    /* JADX INFO: compiled from: TripSafetyUpdateListener.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onSafetyCuesUpdated(TripSafetyUpdateListener tripSafetyUpdateListener, SafetyCuesData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            TripSafetyUpdateListener.super.onSafetyCuesUpdated(data);
        }

        @Deprecated
        public static void onTripSummaryUpdated(TripSafetyUpdateListener tripSafetyUpdateListener, TripSummaryData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            TripSafetyUpdateListener.super.onTripSummaryUpdated(data);
        }
    }

    default void onSafetyCuesUpdated(SafetyCuesData data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    default void onTripSummaryUpdated(TripSummaryData data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
