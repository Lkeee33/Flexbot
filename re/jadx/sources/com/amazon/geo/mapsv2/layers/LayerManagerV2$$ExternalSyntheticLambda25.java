package com.amazon.geo.mapsv2.layers;

import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import com.amazon.geospatial.module.GeospatialModule;
import com.amazon.rabbit.android.onroad.presentation.gotolocation.GoToLocationRouter;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.compose.resources.ResourceEnvironmentKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class LayerManagerV2$$ExternalSyntheticLambda25 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ LayerManagerV2$$ExternalSyntheticLambda25(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return LayerManagerV2.onDidFinishLoadingStyle$lambda$0();
            case 1:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isClassSplitAttributesCalculatorParamsValid$lambda$22());
            case 2:
                return Unit.INSTANCE;
            case 3:
                return GeospatialModule.context_delegate$lambda$0();
            case 4:
                return GoToLocationRouter.attachDetailDrawer$lambda$2();
            case 5:
                return String1_commonMainKt.rescan_vehicle_not_found_message_delegate$lambda$0();
            case 6:
                return Unit.INSTANCE;
            default:
                return ResourceEnvironmentKt.DefaultComposeEnvironment;
        }
    }
}
