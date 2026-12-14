package com.amazon.geospatial.offline.visualtile;

import com.amazon.geospatial.offline.cellbased.cellmodels.Cell;
import com.amazon.location.model.geofence.LatLngBounds;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IVisualTileManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH&J\u001e\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000bH&J\u001c\u0010\u0012\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H¦@¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000bH&J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0005H&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0005H&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0005H&¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/IVisualTileManager;", "", "fetchTilesFromCells", "", "cellBasedRegionId", "", "source", "Lcom/amazon/geospatial/offline/visualtile/Source;", "latLngBounds", "Lcom/amazon/location/model/geofence/LatLngBounds;", "cells", "", "Lcom/amazon/geospatial/offline/cellbased/cellmodels/Cell;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/geospatial/offline/visualtile/IVisualTileManagerCallback;", "fetchResources", "urls", "Lcom/amazon/geospatial/offline/visualtile/StylesheetVariantMetadata;", "deleteRegions", "regionIds", "", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanupAmbientCacheAndUpdateDate", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchStyleSheets", "regionStagingDirectorySize", "cancelOngoingDownloads", "regionId", "pauseOngoingDownloads", "resumeOngoingDownloads", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IVisualTileManager {
    void cancelOngoingDownloads(String regionId);

    Object cleanupAmbientCacheAndUpdateDate(Continuation<? super Unit> continuation);

    Object deleteRegions(List<Long> list, Continuation<? super Unit> continuation);

    void fetchResources(Source source, Set<StylesheetVariantMetadata> urls);

    void fetchStyleSheets(Set<StylesheetVariantMetadata> urls);

    void fetchTilesFromCells(String cellBasedRegionId, Source source, LatLngBounds latLngBounds, Set<Cell> cells, IVisualTileManagerCallback callback);

    void pauseOngoingDownloads(String regionId);

    long regionStagingDirectorySize(String cellBasedRegionId);

    void resumeOngoingDownloads(String regionId);
}
