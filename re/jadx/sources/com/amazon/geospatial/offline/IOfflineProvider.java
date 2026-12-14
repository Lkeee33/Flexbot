package com.amazon.geospatial.offline;

import com.amazon.geo.client.navigation.Coordinate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IOfflineProvider.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J \u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0010J \u0010\u0011\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0012\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0005H&J\b\u0010\u0015\u001a\u00020\u0003H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H&¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/IOfflineProvider;", "", "initialize", "", "isInitialized", "", "addListener", "listener", "Lcom/amazon/geospatial/offline/OfflineProviderListener;", "removeListener", "requestRegionsList", "requestRegionGuidance", "downloadRegion", "offlineRegion", "Lcom/amazon/geospatial/offline/OfflineRegion;", "isAutomatic", "(Lcom/amazon/geospatial/offline/OfflineRegion;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRegion", "cancelRegionDownload", "(Lcom/amazon/geospatial/offline/OfflineRegion;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteRegion", "onDestroy", "fetchRegionForLocation", "location", "Lcom/amazon/geo/client/navigation/Coordinate;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IOfflineProvider {

    /* JADX INFO: compiled from: IOfflineProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void deleteRegion$default(IOfflineProvider iOfflineProvider, OfflineRegion offlineRegion, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteRegion");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        iOfflineProvider.deleteRegion(offlineRegion, z2);
    }

    static /* synthetic */ Object downloadRegion$default(IOfflineProvider iOfflineProvider, OfflineRegion offlineRegion, boolean z2, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: downloadRegion");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        return iOfflineProvider.downloadRegion(offlineRegion, z2, continuation);
    }

    static /* synthetic */ Object updateRegion$default(IOfflineProvider iOfflineProvider, OfflineRegion offlineRegion, boolean z2, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateRegion");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        return iOfflineProvider.updateRegion(offlineRegion, z2, continuation);
    }

    void addListener(OfflineProviderListener listener);

    Object cancelRegionDownload(OfflineRegion offlineRegion, Continuation<? super Unit> continuation);

    void deleteRegion(OfflineRegion offlineRegion, boolean isAutomatic);

    Object downloadRegion(OfflineRegion offlineRegion, boolean z2, Continuation<? super Unit> continuation);

    void fetchRegionForLocation(Coordinate location);

    void initialize();

    /* JADX INFO: renamed from: isInitialized */
    boolean getInitialized();

    void onDestroy();

    void removeListener(OfflineProviderListener listener);

    void requestRegionGuidance();

    void requestRegionsList();

    Object updateRegion(OfflineRegion offlineRegion, boolean z2, Continuation<? super Unit> continuation);
}
