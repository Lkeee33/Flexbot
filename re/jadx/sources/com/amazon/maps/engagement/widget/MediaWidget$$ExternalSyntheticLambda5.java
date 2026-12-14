package com.amazon.maps.engagement.widget;

import android.view.View;
import com.amazon.flex.rabbit.sentinel.statemachine.states.introInstructions.bric.IntroInstructionsView;
import com.amazon.geo.offline.ui.OfflineRegionFragment;
import com.amazon.rabbit.android.presentation.delivery.deliverybox.EnterDeliveryBoxInfoView;
import com.amazon.rabbit.android.presentation.permissions.PermissionsDeniedFragment;
import com.amazon.rabbit.android.presentation.scan.PackageScanFragment;
import com.amazon.rabbit.doorstepservices.presentation.exchangeoverview.ExchangeOverviewView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MediaWidget$$ExternalSyntheticLambda5 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MediaWidget$$ExternalSyntheticLambda5(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                MediaWidget.setupButtons$lambda$3((MediaWidget) obj, view);
                break;
            case 1:
                IntroInstructionsView._init_$lambda$0((IntroInstructionsView) obj, view);
                break;
            case 2:
                OfflineRegionFragment.onCreateView$lambda$1((OfflineRegionFragment) obj, view);
                break;
            case 3:
                ((EnterDeliveryBoxInfoView) obj).showSkipStepModal();
                break;
            case 4:
                PermissionsDeniedFragment.setupButton$lambda$0((PermissionsDeniedFragment) obj, view);
                break;
            case 5:
                PackageScanFragment.onCreateView$lambda$0((PackageScanFragment) obj, view);
                break;
            default:
                ExchangeOverviewView._init_$lambda$0((ExchangeOverviewView) obj, view);
                break;
        }
    }
}
