package com.amazon.maps.visualnav.ui;

import com.amazon.geospatial.poi.PoiTravelData;
import com.facebook.imagepipeline.core.ImagePipelineExperiments;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class PoiDetailView$$ExternalSyntheticLambda27 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ boolean f$1;

    public /* synthetic */ PoiDetailView$$ExternalSyntheticLambda27(int i2, boolean z2, Object obj) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return PoiDetailView.setPoiTravelData$lambda$0((PoiTravelData) this.f$0, this.f$1);
            default:
                return ImagePipelineExperiments.Builder.setCancelDecodeOnCacheMiss$lambda$33((ImagePipelineExperiments.Builder) this.f$0, this.f$1);
        }
    }
}
