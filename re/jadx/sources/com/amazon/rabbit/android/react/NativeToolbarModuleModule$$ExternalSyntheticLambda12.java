package com.amazon.rabbit.android.react;

import android.view.View;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.amazon.flex.scheduling.instantoffers.ui.InstantOfferMapActivity;
import com.amazon.rabbit.android.dvic.presentation.dvicscanvin.entervinstatemachine.EnterVINStateMachineView;
import com.amazon.rabbit.android.guidance.itineraryoverview.bric.ShowItineraryOverviewView;
import com.amazon.rabbit.android.onroad.presentation.itemselectionlist.ItemSelectionListView;
import com.amazon.rabbit.android.presentation.account.DspAccountHomeFragment;
import com.amazon.rabbit.android.presentation.presentgenericcontent.PresentGenericContentView;
import com.amazon.rabbit.android.webview.bric.RabbitWebViewInteractor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class NativeToolbarModuleModule$$ExternalSyntheticLambda12 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ NativeToolbarModuleModule$$ExternalSyntheticLambda12(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((DrawerLayout) obj).openDrawer(GravityCompat.START);
                break;
            case 1:
                ((InstantOfferMapActivity) obj).finish();
                break;
            case 2:
                EnterVINStateMachineView._init_$lambda$0((EnterVINStateMachineView) obj, view);
                break;
            case 3:
                ShowItineraryOverviewView._init_$lambda$0((ShowItineraryOverviewView) obj, view);
                break;
            case 4:
                ItemSelectionListView._init_$lambda$2((ItemSelectionListView) obj, view);
                break;
            case 5:
                DspAccountHomeFragment.setPhoneNumberClickListeners$lambda$0((DspAccountHomeFragment) obj, view);
                break;
            case 6:
                PresentGenericContentView._init_$lambda$3((PresentGenericContentView) obj, view);
                break;
            default:
                RabbitWebViewInteractor.onPostErrorNotification$lambda$1((RabbitWebViewInteractor) obj, view);
                break;
        }
    }
}
