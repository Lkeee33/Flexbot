package com.amazon.geospatial.module;

import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import com.amazon.lastmile.itinerary.models.AmazonBusinessServiceAuditWorkflowConstructData;
import com.amazon.lastmile.vehicletelemetryservice.models.KeyfobProximityState;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import com.amazon.rabbit.issuecenter.model.ExemptionRequestsData;
import com.amazon.rabbit.remoteconfig.model.ConfigFragment;
import com.amazon.visualnav.internal.ui.NavigationViewV2;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class GeospatialModule$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ GeospatialModule$$ExternalSyntheticLambda4(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return GeospatialModule.visualTilesRegionStorageManager_delegate$lambda$0();
            case 1:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isMethodGetDividerAttributesValid$lambda$42());
            case 2:
                return AmazonBusinessServiceAuditWorkflowConstructData._childSerializers$_anonymous_();
            case 3:
                return KeyfobProximityState.Unknown._init_$_anonymous_();
            case 4:
                return String1_commonMainKt.vehicle_inspection_summary_no_issue_delegate$lambda$0();
            case 5:
                return ExemptionRequestsData._childSerializers$_anonymous_();
            case 6:
                return ConfigFragment._childSerializers$_anonymous_();
            default:
                return NavigationViewV2.onStart$lambda$0();
        }
    }
}
