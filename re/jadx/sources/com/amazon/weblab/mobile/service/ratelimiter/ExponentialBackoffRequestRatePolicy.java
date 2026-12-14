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
class ExponentialBackoffRequestRatePolicy implements RequestRatePolicy {
    private static final int MAX_JITTER_TIME_IN_SECONDS = 60;
    private static final int MAX_WAIT_TIME_IN_SECONDS = 3600;
    private static final int MIN_WAIT_TIME_IN_SECONDS = 2;
    private int mJitterTimeSeconds;
    private int mWaitPeriodSeconds;

    public ExponentialBackoffRequestRatePolicy() {
        this(getJitterTimeInSeconds());
    }

    public ExponentialBackoffRequestRatePolicy(int i2) {
        this.mJitterTimeSeconds = i2;
        this.mWaitPeriodSeconds = 2;
    }

    private static int getJitterTimeInSeconds() {
        return new Random().nextInt(60);
    }

    @Override // com.amazon.weblab.mobile.service.ratelimiter.RequestRatePolicy
    public boolean allowRequest(SessionInfo sessionInfo, CustomerInfo customerInfo, Collection<String> collection, RequestHistory requestHistory) {
        RequestEntry requestEntry = (RequestEntry) CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, requestHistory.getHistoryEntries());
        long jElapsedRealtime = SystemClock.elapsedRealtime() - requestEntry.getElapsedRealtime();
        if (requestEntry.getServiceCallStatus() == ServiceCallStatus.INTERNAL_SERVER_ERROR && jElapsedRealtime <= TimeUnit.SECONDS.toMillis(this.mWaitPeriodSeconds + this.mJitterTimeSeconds)) {
            return false;
        }
        this.mWaitPeriodSeconds = Math.min(this.mWaitPeriodSeconds * 2, 3600);
        return true;
    }

    @Override // com.amazon.weblab.mobile.service.ratelimiter.RequestRatePolicy
    public int historySizeRequired() {
        return 1;
    }

    @Override // com.amazon.weblab.mobile.service.ratelimiter.RequestRatePolicy
    public boolean isPolicyApplicable(RequestHistory requestHistory) {
        List<RequestEntry> historyEntries = requestHistory.getHistoryEntries();
        boolean z2 = false;
        if (historyEntries != null && historyEntries.size() >= 1) {
            z2 = ((RequestEntry) CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, historyEntries)).getServiceCallStatus() == ServiceCallStatus.INTERNAL_SERVER_ERROR;
            if (!z2) {
                this.mWaitPeriodSeconds = 2;
            }
        }
        return z2;
    }
}
