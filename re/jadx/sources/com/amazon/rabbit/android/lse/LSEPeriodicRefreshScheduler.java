package com.amazon.rabbit.android.lse;

import kotlin.Metadata;

/* JADX INFO: compiled from: LSEPeriodicRefreshScheduler.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/lse/LSEPeriodicRefreshScheduler;", "", "setRefreshContext", "", "context", "Lcom/amazon/rabbit/android/lse/LSERefreshContext;", "startAndScheduleNextRefresh", "stopPeriodicRefresh", "reason", "Lcom/amazon/rabbit/android/lse/LSEPeriodicTimerCancelReason;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LSEPeriodicRefreshScheduler {

    /* JADX INFO: compiled from: LSEPeriodicRefreshScheduler.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void stopPeriodicRefresh$default(LSEPeriodicRefreshScheduler lSEPeriodicRefreshScheduler, LSEPeriodicTimerCancelReason lSEPeriodicTimerCancelReason, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopPeriodicRefresh");
        }
        if ((i2 & 1) != 0) {
            lSEPeriodicTimerCancelReason = LSEPeriodicTimerCancelReason.UNKNOWN;
        }
        lSEPeriodicRefreshScheduler.stopPeriodicRefresh(lSEPeriodicTimerCancelReason);
    }

    void setRefreshContext(LSERefreshContext context);

    void startAndScheduleNextRefresh();

    void stopPeriodicRefresh(LSEPeriodicTimerCancelReason reason);
}
