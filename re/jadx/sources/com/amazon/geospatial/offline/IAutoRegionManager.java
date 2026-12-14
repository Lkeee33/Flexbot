package com.amazon.geospatial.offline;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IAutoRegionManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/IAutoRegionManager;", "", "checkForAutoUpdates", "", "forceUpdate", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "forceCheckForAutoUpdates", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInfo", "", "onDestroy", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IAutoRegionManager {

    /* JADX INFO: compiled from: IAutoRegionManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object checkForAutoUpdates$default(IAutoRegionManager iAutoRegionManager, boolean z2, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkForAutoUpdates");
        }
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        return iAutoRegionManager.checkForAutoUpdates(z2, continuation);
    }

    Object checkForAutoUpdates(boolean z2, Continuation<? super Unit> continuation);

    Object forceCheckForAutoUpdates(Continuation<? super Unit> continuation);

    String getInfo();

    void onDestroy();
}
