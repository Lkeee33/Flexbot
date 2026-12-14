package com.amazon.geospatial.offline.visualtile.download;

import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VisualTileDownloaderImpl.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B·\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\u0015\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nHÆ\u0003J\u0015\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nHÆ\u0003J\t\u0010F\u001a\u00020\u000fHÆ\u0003J\t\u0010G\u001a\u00020\u000fHÆ\u0003J\t\u0010H\u001a\u00020\u0012HÆ\u0003J\t\u0010I\u001a\u00020\u0012HÆ\u0003J\u000f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015HÆ\u0003J\u000f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00170\u0015HÆ\u0003J¹\u0001\u0010L\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00152\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0015HÆ\u0001J\u0014\u0010M\u001a\u00020N2\b\u0010O\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010P\u001a\u00020\fHÖ\u0081\u0004J\n\u0010Q\u001a\u00020\u000bHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001dR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001b\"\u0004\b'\u0010\u001dR&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R&\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010)\"\u0004\b-\u0010+R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u0010\u0010\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010/\"\u0004\b3\u00101R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u00104\"\u0004\b5\u00106R\u001a\u0010\u0013\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u00104\"\u0004\b7\u00106R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u00109\"\u0004\b=\u0010;¨\u0006R"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/download/VisualTileRegionMetadata;", "", "totalDownloadCalls", "Ljava/util/concurrent/atomic/AtomicInteger;", "totalDownloadFailedCount", "totalDownloadFailedRetryCount", "totalDownloadCompleteRetryCount", "totalDownloadProgressCount", "totalDownloadSuccessCount", "errorCountMap", "", "", "", "errorTypeRetriesCountMap", "startDownloadTimer", "Ljava/util/concurrent/atomic/AtomicLong;", "endDownloadTimer", "isCancellationInProgress", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isPauseInProgress", "requestedUrls", "", "pausedRequestData", "Lcom/amazon/geospatial/offline/visualtile/download/DownloadRequestData;", "<init>", "(Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/Map;Ljava/util/Map;Ljava/util/concurrent/atomic/AtomicLong;Ljava/util/concurrent/atomic/AtomicLong;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/Set;Ljava/util/Set;)V", "getTotalDownloadCalls", "()Ljava/util/concurrent/atomic/AtomicInteger;", "setTotalDownloadCalls", "(Ljava/util/concurrent/atomic/AtomicInteger;)V", "getTotalDownloadFailedCount", "setTotalDownloadFailedCount", "getTotalDownloadFailedRetryCount", "setTotalDownloadFailedRetryCount", "getTotalDownloadCompleteRetryCount", "setTotalDownloadCompleteRetryCount", "getTotalDownloadProgressCount", "setTotalDownloadProgressCount", "getTotalDownloadSuccessCount", "setTotalDownloadSuccessCount", "getErrorCountMap", "()Ljava/util/Map;", "setErrorCountMap", "(Ljava/util/Map;)V", "getErrorTypeRetriesCountMap", "setErrorTypeRetriesCountMap", "getStartDownloadTimer", "()Ljava/util/concurrent/atomic/AtomicLong;", "setStartDownloadTimer", "(Ljava/util/concurrent/atomic/AtomicLong;)V", "getEndDownloadTimer", "setEndDownloadTimer", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setCancellationInProgress", "(Ljava/util/concurrent/atomic/AtomicBoolean;)V", "setPauseInProgress", "getRequestedUrls", "()Ljava/util/Set;", "setRequestedUrls", "(Ljava/util/Set;)V", "getPausedRequestData", "setPausedRequestData", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VisualTileRegionMetadata {
    private AtomicLong endDownloadTimer;
    private Map<String, Integer> errorCountMap;
    private Map<String, Integer> errorTypeRetriesCountMap;
    private AtomicBoolean isCancellationInProgress;
    private AtomicBoolean isPauseInProgress;
    private Set<DownloadRequestData> pausedRequestData;
    private Set<String> requestedUrls;
    private AtomicLong startDownloadTimer;
    private AtomicInteger totalDownloadCalls;
    private AtomicInteger totalDownloadCompleteRetryCount;
    private AtomicInteger totalDownloadFailedCount;
    private AtomicInteger totalDownloadFailedRetryCount;
    private AtomicInteger totalDownloadProgressCount;
    private AtomicInteger totalDownloadSuccessCount;

    public VisualTileRegionMetadata() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    public VisualTileRegionMetadata(AtomicInteger totalDownloadCalls, AtomicInteger totalDownloadFailedCount, AtomicInteger totalDownloadFailedRetryCount, AtomicInteger totalDownloadCompleteRetryCount, AtomicInteger totalDownloadProgressCount, AtomicInteger totalDownloadSuccessCount, Map<String, Integer> errorCountMap, Map<String, Integer> errorTypeRetriesCountMap, AtomicLong startDownloadTimer, AtomicLong endDownloadTimer, AtomicBoolean isCancellationInProgress, AtomicBoolean isPauseInProgress, Set<String> requestedUrls, Set<DownloadRequestData> pausedRequestData) {
        Intrinsics.checkNotNullParameter(totalDownloadCalls, "totalDownloadCalls");
        Intrinsics.checkNotNullParameter(totalDownloadFailedCount, "totalDownloadFailedCount");
        Intrinsics.checkNotNullParameter(totalDownloadFailedRetryCount, "totalDownloadFailedRetryCount");
        Intrinsics.checkNotNullParameter(totalDownloadCompleteRetryCount, "totalDownloadCompleteRetryCount");
        Intrinsics.checkNotNullParameter(totalDownloadProgressCount, "totalDownloadProgressCount");
        Intrinsics.checkNotNullParameter(totalDownloadSuccessCount, "totalDownloadSuccessCount");
        Intrinsics.checkNotNullParameter(errorCountMap, "errorCountMap");
        Intrinsics.checkNotNullParameter(errorTypeRetriesCountMap, "errorTypeRetriesCountMap");
        Intrinsics.checkNotNullParameter(startDownloadTimer, "startDownloadTimer");
        Intrinsics.checkNotNullParameter(endDownloadTimer, "endDownloadTimer");
        Intrinsics.checkNotNullParameter(isCancellationInProgress, "isCancellationInProgress");
        Intrinsics.checkNotNullParameter(isPauseInProgress, "isPauseInProgress");
        Intrinsics.checkNotNullParameter(requestedUrls, "requestedUrls");
        Intrinsics.checkNotNullParameter(pausedRequestData, "pausedRequestData");
        this.totalDownloadCalls = totalDownloadCalls;
        this.totalDownloadFailedCount = totalDownloadFailedCount;
        this.totalDownloadFailedRetryCount = totalDownloadFailedRetryCount;
        this.totalDownloadCompleteRetryCount = totalDownloadCompleteRetryCount;
        this.totalDownloadProgressCount = totalDownloadProgressCount;
        this.totalDownloadSuccessCount = totalDownloadSuccessCount;
        this.errorCountMap = errorCountMap;
        this.errorTypeRetriesCountMap = errorTypeRetriesCountMap;
        this.startDownloadTimer = startDownloadTimer;
        this.endDownloadTimer = endDownloadTimer;
        this.isCancellationInProgress = isCancellationInProgress;
        this.isPauseInProgress = isPauseInProgress;
        this.requestedUrls = requestedUrls;
        this.pausedRequestData = pausedRequestData;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ VisualTileRegionMetadata(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3, AtomicInteger atomicInteger4, AtomicInteger atomicInteger5, AtomicInteger atomicInteger6, Map map, Map map2, AtomicLong atomicLong, AtomicLong atomicLong2, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, Set set, Set set2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        Set setNewSetFromMap;
        Set set3;
        AtomicInteger atomicInteger7 = (i2 & 1) != 0 ? new AtomicInteger(0) : atomicInteger;
        AtomicInteger atomicInteger8 = (i2 & 2) != 0 ? new AtomicInteger(0) : atomicInteger2;
        AtomicInteger atomicInteger9 = (i2 & 4) != 0 ? new AtomicInteger(0) : atomicInteger3;
        AtomicInteger atomicInteger10 = (i2 & 8) != 0 ? new AtomicInteger(0) : atomicInteger4;
        AtomicInteger atomicInteger11 = (i2 & 16) != 0 ? new AtomicInteger(0) : atomicInteger5;
        AtomicInteger atomicInteger12 = (i2 & 32) != 0 ? new AtomicInteger(0) : atomicInteger6;
        Map linkedHashMap = (i2 & 64) != 0 ? new LinkedHashMap() : map;
        Map linkedHashMap2 = (i2 & 128) != 0 ? new LinkedHashMap() : map2;
        AtomicLong atomicLong3 = (i2 & 256) != 0 ? new AtomicLong(0L) : atomicLong;
        AtomicLong atomicLong4 = (i2 & 512) != 0 ? new AtomicLong(0L) : atomicLong2;
        AtomicBoolean atomicBoolean3 = (i2 & 1024) != 0 ? new AtomicBoolean(false) : atomicBoolean;
        AtomicBoolean atomicBoolean4 = (i2 & 2048) != 0 ? new AtomicBoolean(false) : atomicBoolean2;
        if ((i2 & 4096) != 0) {
            setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
            Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(...)");
        } else {
            setNewSetFromMap = set;
        }
        if ((i2 & 8192) != 0) {
            ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
            Intrinsics.checkNotNullExpressionValue(keySetViewNewKeySet, "newKeySet(...)");
            set3 = keySetViewNewKeySet;
        } else {
            set3 = set2;
        }
        this(atomicInteger7, atomicInteger8, atomicInteger9, atomicInteger10, atomicInteger11, atomicInteger12, linkedHashMap, linkedHashMap2, atomicLong3, atomicLong4, atomicBoolean3, atomicBoolean4, setNewSetFromMap, set3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AtomicInteger getTotalDownloadCalls() {
        return this.totalDownloadCalls;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final AtomicLong getEndDownloadTimer() {
        return this.endDownloadTimer;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final AtomicBoolean getIsCancellationInProgress() {
        return this.isCancellationInProgress;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final AtomicBoolean getIsPauseInProgress() {
        return this.isPauseInProgress;
    }

    public final Set<String> component13() {
        return this.requestedUrls;
    }

    public final Set<DownloadRequestData> component14() {
        return this.pausedRequestData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AtomicInteger getTotalDownloadFailedCount() {
        return this.totalDownloadFailedCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AtomicInteger getTotalDownloadFailedRetryCount() {
        return this.totalDownloadFailedRetryCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AtomicInteger getTotalDownloadCompleteRetryCount() {
        return this.totalDownloadCompleteRetryCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AtomicInteger getTotalDownloadProgressCount() {
        return this.totalDownloadProgressCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AtomicInteger getTotalDownloadSuccessCount() {
        return this.totalDownloadSuccessCount;
    }

    public final Map<String, Integer> component7() {
        return this.errorCountMap;
    }

    public final Map<String, Integer> component8() {
        return this.errorTypeRetriesCountMap;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final AtomicLong getStartDownloadTimer() {
        return this.startDownloadTimer;
    }

    public final VisualTileRegionMetadata copy(AtomicInteger totalDownloadCalls, AtomicInteger totalDownloadFailedCount, AtomicInteger totalDownloadFailedRetryCount, AtomicInteger totalDownloadCompleteRetryCount, AtomicInteger totalDownloadProgressCount, AtomicInteger totalDownloadSuccessCount, Map<String, Integer> errorCountMap, Map<String, Integer> errorTypeRetriesCountMap, AtomicLong startDownloadTimer, AtomicLong endDownloadTimer, AtomicBoolean isCancellationInProgress, AtomicBoolean isPauseInProgress, Set<String> requestedUrls, Set<DownloadRequestData> pausedRequestData) {
        Intrinsics.checkNotNullParameter(totalDownloadCalls, "totalDownloadCalls");
        Intrinsics.checkNotNullParameter(totalDownloadFailedCount, "totalDownloadFailedCount");
        Intrinsics.checkNotNullParameter(totalDownloadFailedRetryCount, "totalDownloadFailedRetryCount");
        Intrinsics.checkNotNullParameter(totalDownloadCompleteRetryCount, "totalDownloadCompleteRetryCount");
        Intrinsics.checkNotNullParameter(totalDownloadProgressCount, "totalDownloadProgressCount");
        Intrinsics.checkNotNullParameter(totalDownloadSuccessCount, "totalDownloadSuccessCount");
        Intrinsics.checkNotNullParameter(errorCountMap, "errorCountMap");
        Intrinsics.checkNotNullParameter(errorTypeRetriesCountMap, "errorTypeRetriesCountMap");
        Intrinsics.checkNotNullParameter(startDownloadTimer, "startDownloadTimer");
        Intrinsics.checkNotNullParameter(endDownloadTimer, "endDownloadTimer");
        Intrinsics.checkNotNullParameter(isCancellationInProgress, "isCancellationInProgress");
        Intrinsics.checkNotNullParameter(isPauseInProgress, "isPauseInProgress");
        Intrinsics.checkNotNullParameter(requestedUrls, "requestedUrls");
        Intrinsics.checkNotNullParameter(pausedRequestData, "pausedRequestData");
        return new VisualTileRegionMetadata(totalDownloadCalls, totalDownloadFailedCount, totalDownloadFailedRetryCount, totalDownloadCompleteRetryCount, totalDownloadProgressCount, totalDownloadSuccessCount, errorCountMap, errorTypeRetriesCountMap, startDownloadTimer, endDownloadTimer, isCancellationInProgress, isPauseInProgress, requestedUrls, pausedRequestData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VisualTileRegionMetadata)) {
            return false;
        }
        VisualTileRegionMetadata visualTileRegionMetadata = (VisualTileRegionMetadata) other;
        return Intrinsics.areEqual(this.totalDownloadCalls, visualTileRegionMetadata.totalDownloadCalls) && Intrinsics.areEqual(this.totalDownloadFailedCount, visualTileRegionMetadata.totalDownloadFailedCount) && Intrinsics.areEqual(this.totalDownloadFailedRetryCount, visualTileRegionMetadata.totalDownloadFailedRetryCount) && Intrinsics.areEqual(this.totalDownloadCompleteRetryCount, visualTileRegionMetadata.totalDownloadCompleteRetryCount) && Intrinsics.areEqual(this.totalDownloadProgressCount, visualTileRegionMetadata.totalDownloadProgressCount) && Intrinsics.areEqual(this.totalDownloadSuccessCount, visualTileRegionMetadata.totalDownloadSuccessCount) && Intrinsics.areEqual(this.errorCountMap, visualTileRegionMetadata.errorCountMap) && Intrinsics.areEqual(this.errorTypeRetriesCountMap, visualTileRegionMetadata.errorTypeRetriesCountMap) && Intrinsics.areEqual(this.startDownloadTimer, visualTileRegionMetadata.startDownloadTimer) && Intrinsics.areEqual(this.endDownloadTimer, visualTileRegionMetadata.endDownloadTimer) && Intrinsics.areEqual(this.isCancellationInProgress, visualTileRegionMetadata.isCancellationInProgress) && Intrinsics.areEqual(this.isPauseInProgress, visualTileRegionMetadata.isPauseInProgress) && Intrinsics.areEqual(this.requestedUrls, visualTileRegionMetadata.requestedUrls) && Intrinsics.areEqual(this.pausedRequestData, visualTileRegionMetadata.pausedRequestData);
    }

    public final AtomicLong getEndDownloadTimer() {
        return this.endDownloadTimer;
    }

    public final Map<String, Integer> getErrorCountMap() {
        return this.errorCountMap;
    }

    public final Map<String, Integer> getErrorTypeRetriesCountMap() {
        return this.errorTypeRetriesCountMap;
    }

    public final Set<DownloadRequestData> getPausedRequestData() {
        return this.pausedRequestData;
    }

    public final Set<String> getRequestedUrls() {
        return this.requestedUrls;
    }

    public final AtomicLong getStartDownloadTimer() {
        return this.startDownloadTimer;
    }

    public final AtomicInteger getTotalDownloadCalls() {
        return this.totalDownloadCalls;
    }

    public final AtomicInteger getTotalDownloadCompleteRetryCount() {
        return this.totalDownloadCompleteRetryCount;
    }

    public final AtomicInteger getTotalDownloadFailedCount() {
        return this.totalDownloadFailedCount;
    }

    public final AtomicInteger getTotalDownloadFailedRetryCount() {
        return this.totalDownloadFailedRetryCount;
    }

    public final AtomicInteger getTotalDownloadProgressCount() {
        return this.totalDownloadProgressCount;
    }

    public final AtomicInteger getTotalDownloadSuccessCount() {
        return this.totalDownloadSuccessCount;
    }

    public int hashCode() {
        return this.pausedRequestData.hashCode() + FtsTableInfo$$ExternalSyntheticOutline0.m(this.requestedUrls, (this.isPauseInProgress.hashCode() + ((this.isCancellationInProgress.hashCode() + ((this.endDownloadTimer.hashCode() + ((this.startDownloadTimer.hashCode() + DoubleList$$ExternalSyntheticOutline0.m(this.errorTypeRetriesCountMap, DoubleList$$ExternalSyntheticOutline0.m(this.errorCountMap, (this.totalDownloadSuccessCount.hashCode() + ((this.totalDownloadProgressCount.hashCode() + ((this.totalDownloadCompleteRetryCount.hashCode() + ((this.totalDownloadFailedRetryCount.hashCode() + ((this.totalDownloadFailedCount.hashCode() + (this.totalDownloadCalls.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31), 31)) * 31)) * 31)) * 31)) * 31, 31);
    }

    public final AtomicBoolean isCancellationInProgress() {
        return this.isCancellationInProgress;
    }

    public final AtomicBoolean isPauseInProgress() {
        return this.isPauseInProgress;
    }

    public final void setCancellationInProgress(AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
        this.isCancellationInProgress = atomicBoolean;
    }

    public final void setEndDownloadTimer(AtomicLong atomicLong) {
        Intrinsics.checkNotNullParameter(atomicLong, "<set-?>");
        this.endDownloadTimer = atomicLong;
    }

    public final void setErrorCountMap(Map<String, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.errorCountMap = map;
    }

    public final void setErrorTypeRetriesCountMap(Map<String, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.errorTypeRetriesCountMap = map;
    }

    public final void setPauseInProgress(AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
        this.isPauseInProgress = atomicBoolean;
    }

    public final void setPausedRequestData(Set<DownloadRequestData> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.pausedRequestData = set;
    }

    public final void setRequestedUrls(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.requestedUrls = set;
    }

    public final void setStartDownloadTimer(AtomicLong atomicLong) {
        Intrinsics.checkNotNullParameter(atomicLong, "<set-?>");
        this.startDownloadTimer = atomicLong;
    }

    public final void setTotalDownloadCalls(AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        this.totalDownloadCalls = atomicInteger;
    }

    public final void setTotalDownloadCompleteRetryCount(AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        this.totalDownloadCompleteRetryCount = atomicInteger;
    }

    public final void setTotalDownloadFailedCount(AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        this.totalDownloadFailedCount = atomicInteger;
    }

    public final void setTotalDownloadFailedRetryCount(AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        this.totalDownloadFailedRetryCount = atomicInteger;
    }

    public final void setTotalDownloadProgressCount(AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        this.totalDownloadProgressCount = atomicInteger;
    }

    public final void setTotalDownloadSuccessCount(AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        this.totalDownloadSuccessCount = atomicInteger;
    }

    public String toString() {
        return "VisualTileRegionMetadata(totalDownloadCalls=" + this.totalDownloadCalls + ", totalDownloadFailedCount=" + this.totalDownloadFailedCount + ", totalDownloadFailedRetryCount=" + this.totalDownloadFailedRetryCount + ", totalDownloadCompleteRetryCount=" + this.totalDownloadCompleteRetryCount + ", totalDownloadProgressCount=" + this.totalDownloadProgressCount + ", totalDownloadSuccessCount=" + this.totalDownloadSuccessCount + ", errorCountMap=" + this.errorCountMap + ", errorTypeRetriesCountMap=" + this.errorTypeRetriesCountMap + ", startDownloadTimer=" + this.startDownloadTimer + ", endDownloadTimer=" + this.endDownloadTimer + ", isCancellationInProgress=" + this.isCancellationInProgress + ", isPauseInProgress=" + this.isPauseInProgress + ", requestedUrls=" + this.requestedUrls + ", pausedRequestData=" + this.pausedRequestData + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
