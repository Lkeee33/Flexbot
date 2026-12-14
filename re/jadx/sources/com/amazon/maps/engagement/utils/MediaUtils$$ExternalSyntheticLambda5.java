package com.amazon.maps.engagement.utils;

import com.amazon.lastmile.itinerary.models.ExtraHaulPickupValidationDocumentWorkflowConstruct;
import com.amazon.lastmile.itinerary.models.NodeMetaData;
import com.amazon.rabbit.android.app.platform.InjectRabbitAppComponent;
import com.amazon.rabbit.android.mapsinterface.RabbitStateMachineFeatureAdapter;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import com.amazon.visualnav.internal.ui.NavigationViewV2;
import com.amazon.visualnav.internal.ui.views.NavigationViewPagerHolodeck;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MediaUtils$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MediaUtils$$ExternalSyntheticLambda5(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return MediaUtils.decodeBitmap$lambda$1();
            case 1:
                return ExtraHaulPickupValidationDocumentWorkflowConstruct._childSerializers$_anonymous_();
            case 2:
                return NodeMetaData._childSerializers$_anonymous_$2();
            case 3:
                return InjectRabbitAppComponent._get_jJDsnTracker_$lambda$0();
            case 4:
                return RabbitStateMachineFeatureAdapter.onLogout$lambda$0();
            case 5:
                return Drawable0_commonMainKt.ic_dvcr_passenger_side_default_delegate$lambda$0();
            case 6:
                return String1_commonMainKt.sorry_something_went_wrong_delegate$lambda$0();
            case 7:
                return NavigationViewV2.setupNavigation$lambda$4();
            default:
                return NavigationViewPagerHolodeck.RecyclerViewAdapter.InstructionViewHolder.showLaneGuidance$lambda$0();
        }
    }
}
