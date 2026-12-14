package com.amazon.geospatial.offline.visualtile;

import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VisualTilesMetadata.kt */
/* JADX INFO: loaded from: classes24.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"key", "", "Lcom/amazon/geospatial/offline/visualtile/TilesMetadata;", "GeospatialAndroidSDK_ProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class VisualTilesMetadataKt {
    public static final String key(TilesMetadata tilesMetadata) {
        Intrinsics.checkNotNullParameter(tilesMetadata, "<this>");
        String templateURL = tilesMetadata.getTemplateURL();
        int x2 = tilesMetadata.getX();
        int y2 = tilesMetadata.getY();
        int z2 = tilesMetadata.getZ();
        StringBuilder sb = new StringBuilder();
        sb.append(templateURL);
        sb.append("#");
        sb.append(x2);
        sb.append("#");
        sb.append(y2);
        return Util$$ExternalSyntheticOutline0.m("#", z2, sb);
    }
}
