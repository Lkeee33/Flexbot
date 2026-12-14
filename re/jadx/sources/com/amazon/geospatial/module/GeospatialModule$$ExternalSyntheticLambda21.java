package com.amazon.geospatial.module;

import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class GeospatialModule$$ExternalSyntheticLambda21 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ GeospatialModule$$ExternalSyntheticLambda21(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return GeospatialModule.httpFactory_delegate$lambda$0();
            case 1:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isClassActivityRuleBuilderLevel2Valid$lambda$19());
            default:
                return String1_commonMainKt.vehicle_inspection_overview_desc3_delegate$lambda$0();
        }
    }
}
