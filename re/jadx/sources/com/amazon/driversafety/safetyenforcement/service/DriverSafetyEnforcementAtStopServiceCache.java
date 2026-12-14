package com.amazon.driversafety.safetyenforcement.service;

import com.amazon.driversafety.safetyenforcement.enforcement.DriverSafetyEnforcement;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: DriverSafetyEnforcementAtStopServiceCache.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0005H&J\b\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH&J\u0016\u0010\u000e\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\fH&J\b\u0010\u0010\u001a\u00020\u0005H&J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0012H&J\b\u0010\u0015\u001a\u00020\u0005H&¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/service/DriverSafetyEnforcementAtStopServiceCache;", "", "getLastRequestMadeTimestamp", "", "setLastRequestMadeTimestamp", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "removeLastRequestMadeTimestamp", "getCacheRequestTimestamp", "setCacheRequestTimestamp", "removeCacheRequestTimestamp", "getCacheEnforcements", "", "Lcom/amazon/driversafety/safetyenforcement/enforcement/DriverSafetyEnforcement;", "setCacheEnforcements", "enforcements", "removeCacheEnforcements", "getCacheRequestJob", "Lkotlinx/coroutines/Job;", "setCacheRequestJob", "job", "removeCacheRequestJob", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DriverSafetyEnforcementAtStopServiceCache {
    List<DriverSafetyEnforcement> getCacheEnforcements();

    Job getCacheRequestJob();

    long getCacheRequestTimestamp();

    long getLastRequestMadeTimestamp();

    void removeCacheEnforcements();

    void removeCacheRequestJob();

    void removeCacheRequestTimestamp();

    void removeLastRequestMadeTimestamp();

    void setCacheEnforcements(List<DriverSafetyEnforcement> enforcements);

    void setCacheRequestJob(Job job);

    void setCacheRequestTimestamp(long timestamp);

    void setLastRequestMadeTimestamp(long timestamp);
}
