package com.amazon.geo.mapsv2.layers;

import com.amazon.maps.visualnav.poi.PoiMapRenderer;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class LayerManagerV2$$ExternalSyntheticLambda13 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ String f$0;

    public /* synthetic */ LayerManagerV2$$ExternalSyntheticLambda13(String str, int i2) {
        this.$r8$classId = i2;
        this.f$0 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.$r8$classId;
        String str = this.f$0;
        switch (i2) {
            case 0:
                return LayerManagerV2.setLayerVisible$lambda$1(str);
            default:
                return PoiMapRenderer.renderPoiMarker$lambda$1$0(str);
        }
    }
}
