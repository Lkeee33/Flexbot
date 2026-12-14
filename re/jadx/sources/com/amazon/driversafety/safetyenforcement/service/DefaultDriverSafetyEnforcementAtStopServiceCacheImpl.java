package com.amazon.driversafety.safetyenforcement.service;

import com.amazon.driversafety.safetyenforcement.enforcement.DriverSafetyEnforcement;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: DefaultDriverSafetyEnforcementAtStopServiceCacheImpl.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\u0010\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016J\u0016\u0010\u0015\u001a\u00020\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0016J\n\u0010\u0018\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000bH\u0016J\b\u0010\u001b\u001a\u00020\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/service/DefaultDriverSafetyEnforcementAtStopServiceCacheImpl;", "Lcom/amazon/driversafety/safetyenforcement/service/DriverSafetyEnforcementAtStopServiceCache;", "<init>", "()V", "lastRequestTimestamp", "", "cacheRequestTimestamp", "cacheEnforcements", "", "Lcom/amazon/driversafety/safetyenforcement/enforcement/DriverSafetyEnforcement;", "cacheRequestJob", "Lkotlinx/coroutines/Job;", "getLastRequestMadeTimestamp", "setLastRequestMadeTimestamp", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "removeLastRequestMadeTimestamp", "getCacheRequestTimestamp", "setCacheRequestTimestamp", "removeCacheRequestTimestamp", "getCacheEnforcements", "setCacheEnforcements", "enforcements", "removeCacheEnforcements", "getCacheRequestJob", "setCacheRequestJob", "job", "removeCacheRequestJob", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DefaultDriverSafetyEnforcementAtStopServiceCacheImpl implements DriverSafetyEnforcementAtStopServiceCache {
    private List<DriverSafetyEnforcement> cacheEnforcements;
    private Job cacheRequestJob;
    private long cacheRequestTimestamp;
    private long lastRequestTimestamp;

    @Override // com.amazon.driversafety.safetyenforcement.service.DriverSafetyEnforcementAtStopServiceCache
    public List<DriverSafetyEnforcement> getCacheEnforcements() {
        return this.cacheEnforcements;
    }

    @Override // com.amazon.driversafety.safetyenforcement.service.DriverSafetyEnforcementAtStopServiceCache
    public Job getCacheRequestJob() {
        return this.cacheRequestJob;
    }

    @Override // com.amazon.driversafety.safetyenforcement.service.DriverSafetyEnforcementAtStopServiceCache
    public long getCacheRequestTimestamp() {
        return this.cacheRequestTimestamp;
    }

    @Override // com.amazon.driversafety.safetyenforcement.service.DriverSafetyEnforcementAtStopServiceCache
    /* JADX INFO: renamed from: getLastRequestMadeTimestamp, reason: from getter */
    public long getLastRequestTimestamp() {
        return this.lastRequestTimestamp;
    }

    @Override // com.amazon.driversafety.safetyenforcement.service.DriverSafetyEnforcementAtStopServiceCache
    public void removeCacheEnforcements() {
        this.cacheEnforcements = null;
    }

    @Override // com.amazon.driversafety.safetyenforcement.service.DriverSafetyEnforcementAtStopServiceCache
    public void removeCacheRequestJob() {
        this.cacheRequestJob = null;
    }

    @Override // com.amazon.driversafety.safetyenforcement.service.DriverSafetyEnforcementAtStopServiceCache
    public void removeCacheRequestTimestamp() {
        this.cacheRequestTimestamp = 0L;
    }

    @Override // com.amazon.driversafety.safetyenforcement.service.DriverSafetyEnforcementAtStopServiceCache
    public void removeLastRequestMadeTimestamp() {
        this.lastRequestTimestamp = 0L;
    }

    @Override // com.amazon.driversafety.safetyenforcement.service.DriverSafetyEnforcementAtStopServiceCache
    public void setCacheEnforcements(List<DriverSafetyEnforcement> enforcements) {
        Intrinsics.checkNotNullParameter(enforcements, "enforcements");
        this.cacheEnforcements = enforcements;
    }

    @Override // com.amazon.driversafety.safetyenforcement.service.DriverSafetyEnforcementAtStopServiceCache
    public void setCacheRequestJob(Job job) {
        Intrinsics.checkNotNullParameter(job, "job");
        this.cacheRequestJob = job;
    }

    @Override // com.amazon.driversafety.safetyenforcement.service.DriverSafetyEnforcementAtStopServiceCache
    public void setCacheRequestTimestamp(long timestamp) {
        this.cacheRequestTimestamp = timestamp;
    }

    @Override // com.amazon.driversafety.safetyenforcement.service.DriverSafetyEnforcementAtStopServiceCache
    public void setLastRequestMadeTimestamp(long timestamp) {
        this.lastRequestTimestamp = timestamp;
    }
}
