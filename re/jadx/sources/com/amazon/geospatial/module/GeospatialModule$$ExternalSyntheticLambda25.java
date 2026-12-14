package com.amazon.geospatial.module;

import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import com.amazon.rabbit.instruction.client.kotlin.infrastructure.ApiClient;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class GeospatialModule$$ExternalSyntheticLambda25 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ GeospatialModule$$ExternalSyntheticLambda25(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return GeospatialModule.ecHttp_delegate$lambda$0();
            case 1:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isMethodGetSplitRatioValid$lambda$4());
            case 2:
                return String1_commonMainKt.vehicle_inspection_overview_disclaimer_title_delegate$lambda$0();
            default:
                return ApiClient.currentLocale_delegate$lambda$0();
        }
    }
}
