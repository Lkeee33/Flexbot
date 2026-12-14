package com.amazon.maps.engagement.utils;

import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import com.amazon.geo.mapsv2.metrics.MapLibreMapViewEventListener;
import com.amazon.geospatial.offline.RegionManagerImpl;
import com.amazon.lastmile.itinerary.models.DeliveryPreferenceNote;
import com.amazon.lastmile.itinerary.models.LabelWorkflowConstruct;
import com.amazon.rabbit.android.data.deviceeligibility.DeviceEligibilityRulesConfigModel;
import com.amazon.rabbit.android.mapsinterface.RabbitStateMachineFeatureAdapter;
import com.amazon.rabbit.android.presentation.debug.DebugOptionsActivity;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import com.amazon.rabbit.issuecenter.model.Strings;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MediaUtils$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MediaUtils$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return MediaUtils.processImageForUpload$lambda$1();
            case 1:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isClassSplitPairRuleValid$lambda$9());
            case 2:
                return Unit.INSTANCE;
            case 3:
                return MapLibreMapViewEventListener.loadHandler_delegate$lambda$0();
            case 4:
                return RegionManagerImpl.getStorageRegions$lambda$2();
            case 5:
                return DeliveryPreferenceNote._init_$_anonymous_();
            case 6:
                return LabelWorkflowConstruct._childSerializers$_anonymous_();
            case 7:
                return DeviceEligibilityRulesConfigModel._childSerializers$_anonymous_();
            case 8:
                return RabbitStateMachineFeatureAdapter.stopTransporterAttributesChecks$lambda$1();
            case 9:
                return DebugOptionsActivity.onCrashApp$lambda$0();
            case 10:
                return Drawable0_commonMainKt.ic_dvcr_front_stepvan_delegate$lambda$0();
            case 11:
                return String1_commonMainKt.rescan_vehicle_button_delegate$lambda$0();
            case 12:
                return Strings._childSerializers$_anonymous_$0();
            default:
                return Unit.INSTANCE;
        }
    }
}
