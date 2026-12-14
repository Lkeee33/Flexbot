package com.amazon.geo.offline.ui;

import android.content.DialogInterface;
import com.amazon.geospatial.offline.visualtile.TileSelectionManager;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class OfflineRegionFragment$$ExternalSyntheticLambda17 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OfflineRegionFragment$$ExternalSyntheticLambda17(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return OfflineRegionFragment.displayRegionsListRetryPrompt$lambda$1((DialogInterface) obj, ((Integer) obj2).intValue());
            default:
                return TileSelectionManager.childTileMetadata$lambda$0(((Integer) obj).intValue(), ((Integer) obj2).intValue());
        }
    }
}
