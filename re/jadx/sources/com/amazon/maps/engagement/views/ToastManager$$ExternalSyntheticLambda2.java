package com.amazon.maps.engagement.views;

import com.amazon.geospatial.offline.MaplibreCacheUpdater$update$2$1$onMerge$1$2;
import org.maplibre.android.offline.OfflineRegion;
import org.maplibre.android.offline.OfflineRegionError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class ToastManager$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ToastManager$$ExternalSyntheticLambda2(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((ToastManager) this.f$0).removeToast((String) this.f$1);
                break;
            default:
                OfflineRegion.C36831.onError$lambda$1((MaplibreCacheUpdater$update$2$1$onMerge$1$2) this.f$0, (OfflineRegionError) this.f$1);
                break;
        }
    }
}
