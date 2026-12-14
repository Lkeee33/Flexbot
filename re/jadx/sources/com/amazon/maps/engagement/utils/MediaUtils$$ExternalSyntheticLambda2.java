package com.amazon.maps.engagement.utils;

import com.amazon.lastmile.itinerary.models.DogHazardRefreshWorkflowConstruct;
import com.amazon.lastmile.itinerary.models.NodeMetaData;
import com.amazon.rabbit.android.data.deviceeligibility.DeviceEligibilityRulesConfigModel;
import com.amazon.rabbit.android.mapsinterface.RabbitStateMachineFeatureAdapter;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import com.amazon.visualnav.internal.ui.NavigationViewV2;
import com.swmansion.rnscreens.utils.ScreenDummyLayoutHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MediaUtils$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MediaUtils$$ExternalSyntheticLambda2(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return MediaUtils.encodeBitmapWithSizeLimit$lambda$1();
            case 1:
                return DogHazardRefreshWorkflowConstruct._childSerializers$_anonymous_();
            case 2:
                return NodeMetaData._childSerializers$_anonymous_();
            case 3:
                return DeviceEligibilityRulesConfigModel.Rule._init_$_anonymous_();
            case 4:
                return RabbitStateMachineFeatureAdapter.startTransporterAttributesChecks$lambda$0$0();
            case 5:
                return Drawable0_commonMainKt.ic_dvcr_front_two_wheeler_delegate$lambda$0();
            case 6:
                return String1_commonMainKt.rescan_vehicle_grounded_message_delegate$lambda$0();
            case 7:
                return Unit.INSTANCE;
            case 8:
                return NavigationViewV2.initCamera$lambda$1$0();
            default:
                return ScreenDummyLayoutHelper.computeDummyLayout$lambda$0();
        }
    }
}
