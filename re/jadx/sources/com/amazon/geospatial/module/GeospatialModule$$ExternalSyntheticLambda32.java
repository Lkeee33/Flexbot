package com.amazon.geospatial.module;

import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import com.amazon.lastmile.itinerary.models.AddressHintWorkflowConstruct;
import com.amazon.lastmile.vehicletelemetryservice.models.KeyfobProximityState;
import com.amazon.maps.engagement.security.AndroidKeyStoreKeyProvider;
import com.amazon.rabbit.android.presentation.wayfinding.scan.WayfindingScanRouter;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import com.amazon.rabbit.issuecenter.model.ExemptionRequest;
import com.amazon.visualnav.internal.ui.NavigationViewV2;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class GeospatialModule$$ExternalSyntheticLambda32 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ GeospatialModule$$ExternalSyntheticLambda32(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return GeospatialModule.offlineRegionStorageManager_delegate$lambda$0();
            case 1:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isClassEmbeddedActivityWindowInfoValid$lambda$44());
            case 2:
                return AddressHintWorkflowConstruct._childSerializers$_anonymous_();
            case 3:
                return KeyfobProximityState.Near._init_$_anonymous_();
            case 4:
                return AndroidKeyStoreKeyProvider.refreshKey$lambda$0();
            case 5:
                return WayfindingScanRouter.onAttach$lambda$2();
            case 6:
                return String1_commonMainKt.vehicle_inspection_summary_confirm_delegate$lambda$0();
            case 7:
                return ExemptionRequest._childSerializers$_anonymous_();
            default:
                return NavigationViewV2.clearMapConsumer$lambda$0();
        }
    }
}
