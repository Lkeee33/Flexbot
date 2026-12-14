package com.amazon.rabbit.android.business.gating;

import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: PSSDGate.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\n\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0004R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0012\u0010\u0007\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0004R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0004R\u0012\u0010\f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0004¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/PSSDGate;", "", "isPSSDEnabled", "", "()Z", "isPSSDGateEnabled", "isPSSDWithOverdueEnabled", EnrichmentsDaoConstants.COL_PREMIUM_DELIVERY_IS_RUSH_ITINERARY, "shouldSuppressStartTime", "getShouldSuppressStartTime", "getGetQcElevatedVisibilityTreatment", "", "shouldDisable24HourBusinessHoursCheck", "getShouldDisable24HourBusinessHoursCheck", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PSSDGate {
    String getGetQcElevatedVisibilityTreatment();

    boolean getShouldDisable24HourBusinessHoursCheck();

    boolean getShouldSuppressStartTime();

    boolean isPSSDEnabled();

    boolean isPSSDGateEnabled();

    boolean isPSSDWithOverdueEnabled();

    boolean isRushItinerary();
}
