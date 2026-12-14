package com.amazon.weblab.mobile.service.ratelimiter;

import android.os.SystemClock;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.weblab.mobile.model.CustomerInfo;
import com.amazon.weblab.mobile.model.SessionInfo;
import com.amazon.weblab.mobile.service.ServiceCallStatus;
import java.util.Collection;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes18.dex */
class ThrottledRequestRatePolicy implements RequestRatePolicy {
    private static final int COOLDOWN_JITTER_TIME_IN_MINUTES = 60;
    private static final int MIMIMUM_COOLDOWN_TIME_IN_MINUTES = 60;
    private final int mCoolDownPeriodInMinutes;

    public ThrottledRequestRatePolicy() {
        this(getCoolDownPeriodInMinutes());
    }

    public ThrottledRequestRatePolicy(int i2) {
        this.mCoolDownPeriodInMinutes = i2;
    }

    private static int getCoolDownPeriodInMinutes() {
        return new Random().nextInt(60) + 60;
    }

    @Override // com.amazon.weblab.mobile.service.ratelimiter.RequestRatePolicy
    public boolean allowRequest(SessionInfo sessionInfo, CustomerInfo customerInfo, Collection<String> collection, RequestHistory requestHistory) {
        RequestEntry requestEntry = (RequestEntry) CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, requestHistory.getHistoryEntries());
        if (requestEntry.getServiceCallStatus() != ServiceCallStatus.THROTTLED) {
            return true;
        }
        return TimeUnit.MINUTES.toMillis((long) this.mCoolDownPeriodInMinutes) + requestEntry.getElapsedRealtime() < SystemClock.elapsedRealtime();
    }

    @Override // com.amazon.weblab.mobile.service.ratelimiter.RequestRatePolicy
    public int historySizeRequired() {
        return 1;
    }

    @Override // com.amazon.weblab.mobile.service.ratelimiter.RequestRatePolicy
    public boolean isPolicyApplicable(RequestHistory requestHistory) {
        List<RequestEntry> historyEntries = requestHistory.getHistoryEntries();
        return historyEntries.size() >= 1 && ((RequestEntry) CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, historyEntries)).getServiceCallStatus() == ServiceCallStatus.THROTTLED;
    }
}
