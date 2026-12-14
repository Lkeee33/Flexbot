package com.amazon.geospatial.offline;

import android.os.SystemClock;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.media3.common.util.CodecSpecificDataUtil$$ExternalSyntheticOutline1;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.geo.mapsv2.internal.mapbox.IMetricRecorder;
import com.amazon.geospatial.module.GeospatialModule;
import com.amazon.geospatial.offline.visualtile.IMaplibreCacheUpdater;
import com.amazon.geospatial.offline.visualtile.IVisualTilesRegionStorageManager;
import com.amazon.geospatial.offline.visualtile.Source;
import com.amazon.majixplatform.log.MLog;
import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import com.amazon.rabbit.android.react.NativeModuleInitializer$$ExternalSyntheticLambda54;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import defpackage.GalleryPresenter$Model$Show$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.maplibre.android.geometry.LatLngBounds;
import org.maplibre.android.offline.OfflineManager;
import org.maplibre.android.offline.OfflineRegionDefinition;
import org.maplibre.android.offline.OfflineRegionError;
import org.maplibre.android.offline.OfflineRegionStatus;

/* JADX INFO: compiled from: MaplibreCacheUpdater.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 #2\u00020\u0001:\u0001#B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ<\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0015J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u000bH\u0096@¢\u0006\u0002\u0010\u001aJ4\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001c0!2\b\b\u0002\u0010\"\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/amazon/geospatial/offline/MaplibreCacheUpdater;", "Lcom/amazon/geospatial/offline/visualtile/IMaplibreCacheUpdater;", "metricsRecorder", "Lcom/amazon/geo/mapsv2/internal/mapbox/IMetricRecorder;", "offlineManager", "Lorg/maplibre/android/offline/OfflineManager;", "visualTilesRegionStorageManager", "Lcom/amazon/geospatial/offline/visualtile/IVisualTilesRegionStorageManager;", "<init>", "(Lcom/amazon/geo/mapsv2/internal/mapbox/IMetricRecorder;Lorg/maplibre/android/offline/OfflineManager;Lcom/amazon/geospatial/offline/visualtile/IVisualTilesRegionStorageManager;)V", "update", "Lcom/amazon/geospatial/offline/visualtile/IMaplibreCacheUpdater$Result;", "Lcom/amazon/geospatial/offline/visualtile/IMaplibreCacheUpdater$MergeResult;", "regionId", "", "source", "Lcom/amazon/geospatial/offline/visualtile/Source;", "dbPath", "rowCount", "", MetricsConfigurationConstants.SIZE_KEY, "(Ljava/lang/String;Lcom/amazon/geospatial/offline/visualtile/Source;Ljava/lang/String;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", CorrelationIdMetricsHelper.ATTRIBUTE_DELETE, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanupOrphanedRegions", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteRegions", "", "regions", "", "Lorg/maplibre/android/offline/OfflineRegion;", "onComplete", "Lkotlin/Function1;", "logPrefix", "Companion", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MaplibreCacheUpdater implements IMaplibreCacheUpdater {
    private static final String TAG = "MapLibreCacheUpdater";
    private final IMetricRecorder metricsRecorder;
    private final OfflineManager offlineManager;
    private final IVisualTilesRegionStorageManager visualTilesRegionStorageManager;

    public MaplibreCacheUpdater(IMetricRecorder metricsRecorder, OfflineManager offlineManager, IVisualTilesRegionStorageManager visualTilesRegionStorageManager) {
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        Intrinsics.checkNotNullParameter(offlineManager, "offlineManager");
        Intrinsics.checkNotNullParameter(visualTilesRegionStorageManager, "visualTilesRegionStorageManager");
        this.metricsRecorder = metricsRecorder;
        this.offlineManager = offlineManager;
        this.visualTilesRegionStorageManager = visualTilesRegionStorageManager;
    }

    public /* synthetic */ MaplibreCacheUpdater(IMetricRecorder iMetricRecorder, OfflineManager offlineManager, IVisualTilesRegionStorageManager iVisualTilesRegionStorageManager, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(iMetricRecorder, offlineManager, (i2 & 4) != 0 ? GeospatialModule.INSTANCE.getVisualTilesRegionStorageManager() : iVisualTilesRegionStorageManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deleteRegions(List<org.maplibre.android.offline.OfflineRegion> regions, final Function1<? super Boolean, Unit> onComplete, final String logPrefix) {
        if (regions.isEmpty()) {
            onComplete.invoke(Boolean.TRUE);
            return;
        }
        final AtomicInteger atomicInteger = new AtomicInteger(regions.size());
        final AtomicInteger atomicInteger2 = new AtomicInteger(0);
        org.maplibre.android.offline.OfflineRegion.OfflineRegionDeleteCallback offlineRegionDeleteCallback = new org.maplibre.android.offline.OfflineRegion.OfflineRegionDeleteCallback() { // from class: com.amazon.geospatial.offline.MaplibreCacheUpdater$deleteRegions$deleteCallback$1
            @Override // org.maplibre.android.offline.OfflineRegion.OfflineRegionDeleteCallback
            public void onDelete() {
                int iDecrementAndGet = atomicInteger.decrementAndGet();
                String str = logPrefix;
                AtomicInteger atomicInteger3 = atomicInteger2;
                Function1<Boolean, Unit> function1 = onComplete;
                MLog mLog = MLog.INSTANCE;
                MLog.i$default(mLog, "MapLibreCacheUpdater", CodecSpecificDataUtil$$ExternalSyntheticOutline1.m(iDecrementAndGet, str, "Region deleted successfully. Remaining: "), null, null, 12, null);
                if (iDecrementAndGet == 0) {
                    boolean z2 = atomicInteger3.get() > 0;
                    if (z2) {
                        MLog.w$default(mLog, "MapLibreCacheUpdater", NativeModuleInitializer$$ExternalSyntheticLambda54.m(atomicInteger3.get(), str, "Batch deletion completed with ", " errors"), null, null, 12, null);
                    } else {
                        MLog.i$default(mLog, "MapLibreCacheUpdater", JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "All regions deleted successfully"), null, null, 12, null);
                    }
                    function1.invoke(Boolean.valueOf(!z2));
                }
            }

            @Override // org.maplibre.android.offline.OfflineRegion.OfflineRegionDeleteCallback
            public void onError(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                atomicInteger2.getAndIncrement();
                int iDecrementAndGet = atomicInteger.decrementAndGet();
                String str = logPrefix;
                AtomicInteger atomicInteger3 = atomicInteger2;
                Function1<Boolean, Unit> function1 = onComplete;
                MLog mLog = MLog.INSTANCE;
                MLog.e$default(mLog, "MapLibreCacheUpdater", str + "Failed to delete region: " + error + ". Remaining: " + iDecrementAndGet, null, null, 12, null);
                if (iDecrementAndGet == 0) {
                    MLog.e$default(mLog, "MapLibreCacheUpdater", NativeModuleInitializer$$ExternalSyntheticLambda54.m(atomicInteger3.get(), str, "Batch deletion completed with ", " errors"), null, null, 12, null);
                    function1.invoke(Boolean.FALSE);
                }
            }
        };
        Iterator<T> it = regions.iterator();
        while (it.hasNext()) {
            ((org.maplibre.android.offline.OfflineRegion) it.next()).delete(offlineRegionDeleteCallback);
        }
    }

    public static /* synthetic */ void deleteRegions$default(MaplibreCacheUpdater maplibreCacheUpdater, List list, Function1 function1, String str, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str = "";
        }
        maplibreCacheUpdater.deleteRegions(list, function1, str);
    }

    @Override // com.amazon.geospatial.offline.visualtile.IMaplibreCacheUpdater
    public Object cleanupOrphanedRegions(Continuation<? super IMaplibreCacheUpdater.Result<Boolean>> continuation) throws Throwable {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        this.offlineManager.listOfflineRegions(new OfflineManager.ListOfflineRegionsCallback() { // from class: com.amazon.geospatial.offline.MaplibreCacheUpdater$cleanupOrphanedRegions$2$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // org.maplibre.android.offline.OfflineManager.ListOfflineRegionsCallback
            public void onError(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                MLog.e$default(MLog.INSTANCE, "MapLibreCacheUpdater", TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Failed to list regions for cleanup: ", error), null, null, 12, null);
                Continuation<IMaplibreCacheUpdater.Result<Boolean>> continuation2 = safeContinuation;
                Result.Companion companion = Result.Companion;
                continuation2.resumeWith(Result.m21538constructorimpl(new IMaplibreCacheUpdater.Result.Error(error, null, 2, 0 == true ? 1 : 0)));
            }

            @Override // org.maplibre.android.offline.OfflineManager.ListOfflineRegionsCallback
            public void onList(org.maplibre.android.offline.OfflineRegion[] offlineRegions) {
                Collection collectionEmptyList;
                List listEmptyList;
                if (offlineRegions != null) {
                    collectionEmptyList = new ArrayList(offlineRegions.length);
                    for (org.maplibre.android.offline.OfflineRegion offlineRegion : offlineRegions) {
                        collectionEmptyList.add(Long.valueOf(offlineRegion.id));
                    }
                } else {
                    collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                List<Long> allMapLibreIds = this.this$0.visualTilesRegionStorageManager.getAllMapLibreIds();
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionEmptyList) {
                    if (!allMapLibreIds.contains(Long.valueOf(((Number) obj).longValue()))) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    MLog mLog = MLog.INSTANCE;
                    Continuation<IMaplibreCacheUpdater.Result<Boolean>> continuation2 = safeContinuation;
                    Result.Companion companion = Result.Companion;
                    continuation2.resumeWith(Result.m21538constructorimpl(new IMaplibreCacheUpdater.Result.Success(Boolean.TRUE)));
                    return;
                }
                MLog.i$default(MLog.INSTANCE, "MapLibreCacheUpdater", "Found " + arrayList.size() + " orphaned regions: " + arrayList, null, null, 12, null);
                if (offlineRegions != null) {
                    listEmptyList = new ArrayList();
                    for (org.maplibre.android.offline.OfflineRegion offlineRegion2 : offlineRegions) {
                        if (arrayList.contains(Long.valueOf(offlineRegion2.id))) {
                            listEmptyList.add(offlineRegion2);
                        }
                    }
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                MaplibreCacheUpdater maplibreCacheUpdater = this.this$0;
                final Continuation<IMaplibreCacheUpdater.Result<Boolean>> continuation3 = safeContinuation;
                maplibreCacheUpdater.deleteRegions(listEmptyList, new Function1<Boolean, Unit>() { // from class: com.amazon.geospatial.offline.MaplibreCacheUpdater$cleanupOrphanedRegions$2$1$onList$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean z2) {
                        Continuation<IMaplibreCacheUpdater.Result<Boolean>> continuation4 = continuation3;
                        Result.Companion companion2 = Result.Companion;
                        continuation4.resumeWith(Result.m21538constructorimpl(new IMaplibreCacheUpdater.Result.Success(Boolean.valueOf(z2))));
                    }
                }, "Orphaned cleanup: ");
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.amazon.geospatial.offline.visualtile.IMaplibreCacheUpdater
    public Object delete(final String str, Continuation<? super IMaplibreCacheUpdater.Result<Boolean>> continuation) throws Throwable {
        final ArrayList arrayList;
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        MLog.i$default(MLog.INSTANCE, TAG, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Deleting MapboxOfflineRegion for regionId: ", str), null, null, 12, null);
        List<Long> mapLibreRegionData = this.visualTilesRegionStorageManager.getMapLibreRegionData(str);
        if (mapLibreRegionData != null) {
            arrayList = new ArrayList();
            Iterator<T> it = mapLibreRegionData.iterator();
            while (it.hasNext()) {
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(String.valueOf(((Number) it.next()).longValue()));
                if (longOrNull != null) {
                    arrayList.add(longOrNull);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            MLog.i$default(MLog.INSTANCE, TAG, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("No MapLibre IDs found in StorageManager for regionId = ", str), null, null, 12, null);
            Result.Companion companion = Result.Companion;
            safeContinuation.resumeWith(Result.m21538constructorimpl(new IMaplibreCacheUpdater.Result.Success(Boxing.boxBoolean(true))));
        } else {
            this.offlineManager.listOfflineRegions(new OfflineManager.ListOfflineRegionsCallback() { // from class: com.amazon.geospatial.offline.MaplibreCacheUpdater$delete$2$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // org.maplibre.android.offline.OfflineManager.ListOfflineRegionsCallback
                public void onError(String error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    MLog.e$default(MLog.INSTANCE, "MapLibreCacheUpdater", TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("DeleteRegion onError (listing). ", error), null, null, 12, null);
                    Continuation<IMaplibreCacheUpdater.Result<Boolean>> continuation2 = safeContinuation;
                    Result.Companion companion2 = Result.Companion;
                    continuation2.resumeWith(Result.m21538constructorimpl(new IMaplibreCacheUpdater.Result.Error(error, null, 2, 0 == true ? 1 : 0)));
                }

                @Override // org.maplibre.android.offline.OfflineManager.ListOfflineRegionsCallback
                public void onList(org.maplibre.android.offline.OfflineRegion[] offlineRegions) {
                    List listEmptyList;
                    if (offlineRegions != null) {
                        List<Long> list = arrayList;
                        listEmptyList = new ArrayList();
                        for (org.maplibre.android.offline.OfflineRegion offlineRegion : offlineRegions) {
                            if (list.contains(Long.valueOf(offlineRegion.id))) {
                                listEmptyList.add(offlineRegion);
                            }
                        }
                    } else {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    MLog mLog = MLog.INSTANCE;
                    MLog.i$default(mLog, "MapLibreCacheUpdater", GalleryPresenter$Model$Show$$ExternalSyntheticOutline0.m(listEmptyList.size(), "Deleting ", " OfflineRegion(s) for regionId = ", str), null, null, 12, null);
                    if (listEmptyList.isEmpty()) {
                        MLog.i$default(mLog, "MapLibreCacheUpdater", TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("No matching OfflineRegions found for regionId = ", str), null, null, 12, null);
                        Continuation<IMaplibreCacheUpdater.Result<Boolean>> continuation2 = safeContinuation;
                        Result.Companion companion2 = Result.Companion;
                        continuation2.resumeWith(Result.m21538constructorimpl(new IMaplibreCacheUpdater.Result.Success(Boolean.TRUE)));
                        return;
                    }
                    final MaplibreCacheUpdater maplibreCacheUpdater = this;
                    final String str2 = str;
                    final Continuation<IMaplibreCacheUpdater.Result<Boolean>> continuation3 = safeContinuation;
                    maplibreCacheUpdater.deleteRegions(listEmptyList, new Function1<Boolean, Unit>() { // from class: com.amazon.geospatial.offline.MaplibreCacheUpdater$delete$2$1$onList$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                            invoke(bool.booleanValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(boolean z2) {
                            maplibreCacheUpdater.visualTilesRegionStorageManager.deleteMapLibreRegionData(str2);
                            Continuation<IMaplibreCacheUpdater.Result<Boolean>> continuation4 = continuation3;
                            Result.Companion companion3 = Result.Companion;
                            continuation4.resumeWith(Result.m21538constructorimpl(new IMaplibreCacheUpdater.Result.Success(Boolean.valueOf(z2))));
                        }
                    }, GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Delete regionId=", str, ": "));
                }
            });
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.amazon.geospatial.offline.visualtile.IMaplibreCacheUpdater
    public Object update(final String str, final Source source, final String str2, final long j2, final long j3, Continuation<? super IMaplibreCacheUpdater.Result<IMaplibreCacheUpdater.MergeResult>> continuation) throws Throwable {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        MLog mLog = MLog.INSTANCE;
        final Ref$LongRef ref$LongRef = new Ref$LongRef();
        ref$LongRef.element = SystemClock.elapsedRealtime();
        this.offlineManager.mergeOfflineRegions(new OfflineManager.MergeOfflineRegionsCallback() { // from class: com.amazon.geospatial.offline.MaplibreCacheUpdater$update$2$1
            @Override // org.maplibre.android.offline.OfflineManager.MergeOfflineRegionsCallback
            public void onError(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                MLog.e$default(MLog.INSTANCE, "MapLibreCacheUpdater", TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Merge offline region error ", error), null, null, 12, null);
                this.metricsRecorder.recordOfflineVisualTilesDatabaseMerged(source.toString(), null, error, false, j3, j2, SystemClock.elapsedRealtime() - ref$LongRef.element);
                Continuation<IMaplibreCacheUpdater.Result<IMaplibreCacheUpdater.MergeResult>> continuation2 = safeContinuation;
                Result.Companion companion = Result.Companion;
                continuation2.resumeWith(Result.m21538constructorimpl(new IMaplibreCacheUpdater.Result.Error(error, str2)));
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r3v7, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r5v3, types: [org.maplibre.android.offline.OfflineRegion] */
            /* JADX WARN: Type inference failed for: r6v5, types: [com.amazon.geospatial.offline.MaplibreCacheUpdater$update$2$1$onMerge$1$1] */
            /* JADX WARN: Type inference failed for: r6v6, types: [com.amazon.geospatial.offline.MaplibreCacheUpdater$update$2$1$onMerge$1$2] */
            @Override // org.maplibre.android.offline.OfflineManager.MergeOfflineRegionsCallback
            public void onMerge(org.maplibre.android.offline.OfflineRegion[] offlineRegions) {
                ?? EmptyList;
                this.metricsRecorder.recordOfflineVisualTilesDatabaseMerged(source.toString(), null, null, true, j3, j2, SystemClock.elapsedRealtime() - ref$LongRef.element);
                if (offlineRegions != 0) {
                    EmptyList = new ArrayList(offlineRegions.length);
                    for (org.maplibre.android.offline.OfflineRegion offlineRegion : offlineRegions) {
                        MLog mLog2 = MLog.INSTANCE;
                        long j4 = offlineRegion.id;
                        OfflineRegionDefinition offlineRegionDefinition = offlineRegion.definition;
                        LatLngBounds bounds = offlineRegionDefinition.getBounds();
                        offlineRegionDefinition.getStyleURL();
                        Objects.toString(bounds);
                        EmptyList.add(Long.valueOf(offlineRegion.id));
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                MLog mLog3 = MLog.INSTANCE;
                Objects.toString(EmptyList);
                List<Long> allMapLibreIds = this.visualTilesRegionStorageManager.getAllMapLibreIds();
                Iterable iterable = (Iterable) EmptyList;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((Number) it.next()).longValue()));
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!allMapLibreIds.contains(Long.valueOf(((Number) obj).longValue()))) {
                        arrayList2.add(obj);
                    }
                }
                if (arrayList2.isEmpty()) {
                    MLog.i$default(MLog.INSTANCE, "MapLibreCacheUpdater", "No new MapLibre region IDs to add", null, null, 12, null);
                } else {
                    this.visualTilesRegionStorageManager.setMapLibreRegionData(str, arrayList2);
                    MLog.i$default(MLog.INSTANCE, "MapLibreCacheUpdater", "Added " + arrayList2.size() + " new MapLibre region IDs: " + arrayList2, null, null, 12, null);
                }
                if (offlineRegions != 0) {
                    ArrayList arrayList3 = new ArrayList(offlineRegions.length);
                    for (final ?? r5 : offlineRegions) {
                        r5.getStatus(new org.maplibre.android.offline.OfflineRegion.OfflineRegionStatusCallback() { // from class: com.amazon.geospatial.offline.MaplibreCacheUpdater$update$2$1$onMerge$1$1
                            @Override // org.maplibre.android.offline.OfflineRegion.OfflineRegionStatusCallback
                            public void onError(String error) {
                                MLog.e$default(MLog.INSTANCE, "MapLibreCacheUpdater", "Merged offline region id: " + r5.id + " status error : " + error, null, null, 12, null);
                            }

                            @Override // org.maplibre.android.offline.OfflineRegion.OfflineRegionStatusCallback
                            public void onStatus(OfflineRegionStatus status) {
                                if (status != null) {
                                    org.maplibre.android.offline.OfflineRegion offlineRegion2 = r5;
                                    MLog mLog4 = MLog.INSTANCE;
                                    long j5 = offlineRegion2.id;
                                }
                            }
                        });
                        r5.setObserver(new org.maplibre.android.offline.OfflineRegion.OfflineRegionObserver() { // from class: com.amazon.geospatial.offline.MaplibreCacheUpdater$update$2$1$onMerge$1$2
                            @Override // org.maplibre.android.offline.OfflineRegion.OfflineRegionObserver
                            public void mapboxTileCountLimitExceeded(long limit) {
                                MLog mLog4 = MLog.INSTANCE;
                                long j5 = r5.id;
                            }

                            @Override // org.maplibre.android.offline.OfflineRegion.OfflineRegionObserver
                            public void onError(OfflineRegionError error) {
                                Intrinsics.checkNotNullParameter(error, "error");
                                MLog mLog4 = MLog.INSTANCE;
                                long j5 = r5.id;
                                Objects.toString(error);
                            }

                            @Override // org.maplibre.android.offline.OfflineRegion.OfflineRegionObserver
                            public void onStatusChanged(OfflineRegionStatus status) {
                                Intrinsics.checkNotNullParameter(status, "status");
                                MLog mLog4 = MLog.INSTANCE;
                                long j5 = r5.id;
                                Objects.toString(status);
                            }
                        });
                        arrayList3.add(Unit.INSTANCE);
                    }
                }
                Continuation<IMaplibreCacheUpdater.Result<IMaplibreCacheUpdater.MergeResult>> continuation2 = safeContinuation;
                Result.Companion companion = Result.Companion;
                continuation2.resumeWith(Result.m21538constructorimpl(new IMaplibreCacheUpdater.Result.Success(new IMaplibreCacheUpdater.MergeResult(str2))));
            }
        }, str2);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
