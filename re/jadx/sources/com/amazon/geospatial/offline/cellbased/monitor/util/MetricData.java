package com.amazon.geospatial.offline.cellbased.monitor.util;

import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.mobile.attestation.AttestationMetricValue;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MetricData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\bF\u0018\u0000 s2\u00020\u0001:\u0001sB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010!\u001a\u00020\"J\u0010\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010\u0005J\b\u0010%\u001a\u0004\u0018\u00010\u0005J\u0010\u0010&\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010\u0005J\b\u0010'\u001a\u0004\u0018\u00010\u0005J\u0006\u0010l\u001a\u00020(J\u0006\u0010m\u001a\u00020(J\u0006\u0010n\u001a\u00020(J\u0006\u0010o\u001a\u00020(J\u0006\u0010p\u001a\u00020(J\u000e\u0010q\u001a\u00020.2\u0006\u0010r\u001a\u00020.R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00160\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00140\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001a\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00140\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u001c0\u001c0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001e\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00140\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00170\u00170\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010)\u001a\u00020(2\u0006\u0010$\u001a\u00020(8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010/\u001a\u00020.2\u0006\u0010$\u001a\u00020.8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u00104\u001a\u00020.2\u0006\u0010$\u001a\u00020.8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b5\u00101\"\u0004\b6\u00103R$\u00107\u001a\u00020(2\u0006\u0010$\u001a\u00020(8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b8\u0010+\"\u0004\b9\u0010-R$\u0010:\u001a\u00020(2\u0006\u0010$\u001a\u00020(8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b;\u0010+\"\u0004\b<\u0010-R$\u0010=\u001a\u00020(2\u0006\u0010$\u001a\u00020(8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b>\u0010+\"\u0004\b?\u0010-R$\u0010@\u001a\u00020(2\u0006\u0010$\u001a\u00020(8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bA\u0010+\"\u0004\bB\u0010-R$\u0010C\u001a\u00020(2\u0006\u0010$\u001a\u00020(8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bD\u0010+\"\u0004\bE\u0010-R$\u0010F\u001a\u00020(2\u0006\u0010$\u001a\u00020(8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bG\u0010+\"\u0004\bH\u0010-R(\u0010I\u001a\u0004\u0018\u00010\u00142\b\u0010$\u001a\u0004\u0018\u00010\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010N\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bO\u0010K\"\u0004\bP\u0010MR$\u0010Q\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bR\u0010K\"\u0004\bS\u0010MR4\u0010T\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR$\u0010Y\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u001c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R(\u0010^\u001a\u0004\u0018\u00010\u00142\b\u0010$\u001a\u0004\u0018\u00010\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b_\u0010K\"\u0004\b`\u0010MR$\u0010a\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bb\u0010K\"\u0004\bc\u0010MR$\u0010d\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00178F@FX\u0086\u000e¢\u0006\f\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR$\u0010i\u001a\u00020(2\u0006\u0010$\u001a\u00020(8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bj\u0010+\"\u0004\bk\u0010-¨\u0006t"}, d2 = {"Lcom/amazon/geospatial/offline/cellbased/monitor/util/MetricData;", "", "<init>", "()V", "_maxCellAge", "Ljava/util/Calendar;", "_minCellAge", "_numOfCellsRequested", "Ljava/util/concurrent/atomic/AtomicInteger;", "_totalCellSizeOnDisk", "Ljava/util/concurrent/atomic/AtomicLong;", "_totalCellSizeDownloaded", "_numOfCellsOnDisk", "_downloadSuccessCount", "_cacheHitCount", "_cacheMissNotFoundCount", "_failureCount", "_routeUpdatedCount", "_buildVersion", "Ljava/util/concurrent/atomic/AtomicReference;", "", "_boundingBox", "", "", "_regionId", "kotlin.jvm.PlatformType", "_regionName", "_mapPackBuildSuccess", "", "_errorMessage", "_downloadEnvironment", "_mapPackBuildDuration", "_numberOfCellsIncludedInMapPack", AttestationMetricValue.FLOW_RESET, "", "setMaxCellAge", "value", "getMaxCellAge", "setMinCellAge", "getMinCellAge", "", "numOfCellsRequested", "getNumOfCellsRequested", "()I", "setNumOfCellsRequested", "(I)V", "", "totalCellSizeOnDisk", "getTotalCellSizeOnDisk", "()J", "setTotalCellSizeOnDisk", "(J)V", "totalCellSizeDownloaded", "getTotalCellSizeDownloaded", "setTotalCellSizeDownloaded", "numOfCellsOnDisk", "getNumOfCellsOnDisk", "setNumOfCellsOnDisk", "downloadSuccessCount", "getDownloadSuccessCount", "setDownloadSuccessCount", "cacheHitCount", "getCacheHitCount", "setCacheHitCount", "cacheMissNotFoundCount", "getCacheMissNotFoundCount", "setCacheMissNotFoundCount", "failureCount", "getFailureCount", "setFailureCount", "routeUpdatedCount", "getRouteUpdatedCount", "setRouteUpdatedCount", "buildVersion", "getBuildVersion", "()Ljava/lang/String;", "setBuildVersion", "(Ljava/lang/String;)V", "regionId", "getRegionId", "setRegionId", "regionName", "getRegionName", "setRegionName", "boundingBox", "getBoundingBox", "()Ljava/util/List;", "setBoundingBox", "(Ljava/util/List;)V", "mapPackBuildSuccess", "getMapPackBuildSuccess", "()Z", "setMapPackBuildSuccess", "(Z)V", "errorMessage", "getErrorMessage", "setErrorMessage", "downloadEnvironment", "getDownloadEnvironment", "setDownloadEnvironment", "mapPackBuildDuration", "getMapPackBuildDuration", "()D", "setMapPackBuildDuration", "(D)V", "numberOfCellsIncludedInMapPack", "getNumberOfCellsIncludedInMapPack", "setNumberOfCellsIncludedInMapPack", "incrementDownloadSuccessCount", "incrementCacheHitCount", "incrementFailureCount", "incrementRouteUpdatedCount", "incrementCacheMissNotFoundCount", "addTotalCellSizeDownloaded", MetricsConfigurationConstants.SIZE_KEY, "Companion", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MetricData {
    public static final String UNKNOWN = "UNKNOWN";
    private volatile Calendar _maxCellAge;
    private volatile Calendar _minCellAge;
    private final AtomicInteger _numOfCellsRequested = new AtomicInteger(0);
    private final AtomicLong _totalCellSizeOnDisk = new AtomicLong(0);
    private final AtomicLong _totalCellSizeDownloaded = new AtomicLong(0);
    private final AtomicInteger _numOfCellsOnDisk = new AtomicInteger(0);
    private final AtomicInteger _downloadSuccessCount = new AtomicInteger(0);
    private final AtomicInteger _cacheHitCount = new AtomicInteger(0);
    private final AtomicInteger _cacheMissNotFoundCount = new AtomicInteger(0);
    private final AtomicInteger _failureCount = new AtomicInteger(0);
    private final AtomicInteger _routeUpdatedCount = new AtomicInteger(0);
    private final AtomicReference<String> _buildVersion = new AtomicReference<>(null);
    private final AtomicReference<List<Double>> _boundingBox = new AtomicReference<>(null);
    private final AtomicReference<String> _regionId = new AtomicReference<>("UNKNOWN");
    private final AtomicReference<String> _regionName = new AtomicReference<>("UNKNOWN");
    private final AtomicReference<Boolean> _mapPackBuildSuccess = new AtomicReference<>(Boolean.FALSE);
    private final AtomicReference<String> _errorMessage = new AtomicReference<>(null);
    private final AtomicReference<String> _downloadEnvironment = new AtomicReference<>("UNKNOWN");
    private final AtomicReference<Double> _mapPackBuildDuration = new AtomicReference<>(Double.valueOf(0.0d));
    private final AtomicInteger _numberOfCellsIncludedInMapPack = new AtomicInteger(0);

    public final long addTotalCellSizeDownloaded(long size) {
        return this._totalCellSizeDownloaded.addAndGet(size);
    }

    public final List<Double> getBoundingBox() {
        return this._boundingBox.get();
    }

    public final String getBuildVersion() {
        return this._buildVersion.get();
    }

    public final int getCacheHitCount() {
        return this._cacheHitCount.get();
    }

    public final int getCacheMissNotFoundCount() {
        return this._cacheMissNotFoundCount.get();
    }

    public final String getDownloadEnvironment() {
        String str = this._downloadEnvironment.get();
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        return str;
    }

    public final int getDownloadSuccessCount() {
        return this._downloadSuccessCount.get();
    }

    public final String getErrorMessage() {
        return this._errorMessage.get();
    }

    public final int getFailureCount() {
        return this._failureCount.get();
    }

    public final double getMapPackBuildDuration() {
        Double d2 = this._mapPackBuildDuration.get();
        Intrinsics.checkNotNullExpressionValue(d2, "get(...)");
        return d2.doubleValue();
    }

    public final boolean getMapPackBuildSuccess() {
        Boolean bool = this._mapPackBuildSuccess.get();
        Intrinsics.checkNotNullExpressionValue(bool, "get(...)");
        return bool.booleanValue();
    }

    public final Calendar getMaxCellAge() {
        Calendar calendar = this._maxCellAge;
        Object objClone = calendar != null ? calendar.clone() : null;
        if (objClone instanceof Calendar) {
            return (Calendar) objClone;
        }
        return null;
    }

    public final Calendar getMinCellAge() {
        Calendar calendar = this._minCellAge;
        Object objClone = calendar != null ? calendar.clone() : null;
        if (objClone instanceof Calendar) {
            return (Calendar) objClone;
        }
        return null;
    }

    public final int getNumOfCellsOnDisk() {
        return this._numOfCellsOnDisk.get();
    }

    public final int getNumOfCellsRequested() {
        return this._numOfCellsRequested.get();
    }

    public final int getNumberOfCellsIncludedInMapPack() {
        return this._numberOfCellsIncludedInMapPack.get();
    }

    public final String getRegionId() {
        String str = this._regionId.get();
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        return str;
    }

    public final String getRegionName() {
        String str = this._regionName.get();
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        return str;
    }

    public final int getRouteUpdatedCount() {
        return this._routeUpdatedCount.get();
    }

    public final long getTotalCellSizeDownloaded() {
        return this._totalCellSizeDownloaded.get();
    }

    public final long getTotalCellSizeOnDisk() {
        return this._totalCellSizeOnDisk.get();
    }

    public final int incrementCacheHitCount() {
        return this._cacheHitCount.incrementAndGet();
    }

    public final int incrementCacheMissNotFoundCount() {
        return this._cacheMissNotFoundCount.incrementAndGet();
    }

    public final int incrementDownloadSuccessCount() {
        return this._downloadSuccessCount.incrementAndGet();
    }

    public final int incrementFailureCount() {
        return this._failureCount.incrementAndGet();
    }

    public final int incrementRouteUpdatedCount() {
        return this._routeUpdatedCount.incrementAndGet();
    }

    public final void reset() {
        this._numOfCellsRequested.set(0);
        this._totalCellSizeOnDisk.set(0L);
        this._totalCellSizeDownloaded.set(0L);
        this._numOfCellsOnDisk.set(0);
        this._downloadSuccessCount.set(0);
        this._cacheHitCount.set(0);
        this._cacheMissNotFoundCount.set(0);
        this._failureCount.set(0);
        this._routeUpdatedCount.set(0);
        this._buildVersion.set(null);
        this._boundingBox.set(null);
        this._maxCellAge = null;
        this._minCellAge = null;
        this._regionId.set("UNKNOWN");
        this._regionName.set("UNKNOWN");
        this._mapPackBuildSuccess.set(Boolean.FALSE);
        this._errorMessage.set(null);
        this._downloadEnvironment.set("UNKNOWN");
        this._mapPackBuildDuration.set(Double.valueOf(0.0d));
        this._numberOfCellsIncludedInMapPack.set(0);
    }

    public final void setBoundingBox(List<Double> list) {
        this._boundingBox.set(list);
    }

    public final void setBuildVersion(String str) {
        this._buildVersion.set(str);
    }

    public final void setCacheHitCount(int i2) {
        this._cacheHitCount.set(i2);
    }

    public final void setCacheMissNotFoundCount(int i2) {
        this._cacheMissNotFoundCount.set(i2);
    }

    public final void setDownloadEnvironment(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._downloadEnvironment.set(value);
    }

    public final void setDownloadSuccessCount(int i2) {
        this._downloadSuccessCount.set(i2);
    }

    public final void setErrorMessage(String str) {
        this._errorMessage.set(str);
    }

    public final void setFailureCount(int i2) {
        this._failureCount.set(i2);
    }

    public final void setMapPackBuildDuration(double d2) {
        this._mapPackBuildDuration.set(Double.valueOf(d2));
    }

    public final void setMapPackBuildSuccess(boolean z2) {
        this._mapPackBuildSuccess.set(Boolean.valueOf(z2));
    }

    public final synchronized void setMaxCellAge(Calendar value) {
        Object objClone;
        if (value != null) {
            try {
                objClone = value.clone();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            objClone = null;
        }
        this._maxCellAge = objClone instanceof Calendar ? (Calendar) objClone : null;
    }

    public final synchronized void setMinCellAge(Calendar value) {
        Object objClone;
        if (value != null) {
            try {
                objClone = value.clone();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            objClone = null;
        }
        this._minCellAge = objClone instanceof Calendar ? (Calendar) objClone : null;
    }

    public final void setNumOfCellsOnDisk(int i2) {
        this._numOfCellsOnDisk.set(i2);
    }

    public final void setNumOfCellsRequested(int i2) {
        this._numOfCellsRequested.set(i2);
    }

    public final void setNumberOfCellsIncludedInMapPack(int i2) {
        this._numberOfCellsIncludedInMapPack.set(i2);
    }

    public final void setRegionId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._regionId.set(value);
    }

    public final void setRegionName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._regionName.set(value);
    }

    public final void setRouteUpdatedCount(int i2) {
        this._routeUpdatedCount.set(i2);
    }

    public final void setTotalCellSizeDownloaded(long j2) {
        this._totalCellSizeDownloaded.set(j2);
    }

    public final void setTotalCellSizeOnDisk(long j2) {
        this._totalCellSizeOnDisk.set(j2);
    }
}
