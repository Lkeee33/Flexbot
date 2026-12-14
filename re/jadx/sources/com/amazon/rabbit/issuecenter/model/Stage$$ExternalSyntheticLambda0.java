package com.amazon.rabbit.issuecenter.model;

import androidx.compose.material3.TopAppBarDefaults;
import com.amazon.lastmile.itinerary.models.DelegatedFulfillmentIdsWorkflowConstruct;
import com.amazon.maps.engagement.security.ImageEncryptionManager;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import com.amazon.rabbit.remoteconfig.model.StorageType;
import com.amazon.visualnav.internal.ui.views.NavigationViewPagerHolodeck;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class Stage$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Stage$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Stage._childSerializers$_anonymous_();
            case 1:
                return Boolean.valueOf(TopAppBarDefaults.enterAlwaysScrollBehavior$lambda$5$lambda$4());
            case 2:
                return Unit.INSTANCE;
            case 3:
                return DelegatedFulfillmentIdsWorkflowConstruct._childSerializers$_anonymous_();
            case 4:
                return ImageEncryptionManager._init_$lambda$4();
            case 5:
                return Drawable0_commonMainKt.ic_dvcr_back_boxtruck_delegate$lambda$0();
            case 6:
                return String1_commonMainKt.vsa_grounding_switch_vehicle_button_delegate$lambda$0();
            case 7:
                return StorageType._init_$_anonymous_();
            case 8:
                return Unit.INSTANCE;
            default:
                return NavigationViewPagerHolodeck.resubscribe$lambda$0$1();
        }
    }
}
