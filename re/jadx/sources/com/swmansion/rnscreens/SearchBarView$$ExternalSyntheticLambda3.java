package com.swmansion.rnscreens;

import android.view.View;
import com.amazon.rabbit.android.presentation.core.RabbitDrawerManager;
import com.amazon.rabbit.android.presentation.pickup.swa.containermanualinput.ContainerManualInputView;
import com.amazon.rabbit.android.updater.UpdateDownloadFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class SearchBarView$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SearchBarView$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                SearchBarView.setSearchViewListeners$lambda$2((SearchBarView) obj, view);
                break;
            case 1:
                RabbitDrawerManager.setKYCVisibilityAndMenuAction$lambda$0((RabbitDrawerManager) obj, view);
                break;
            case 2:
                ContainerManualInputView.setUpPrimaryButtonListener$lambda$0((ContainerManualInputView) obj, view);
                break;
            default:
                ((UpdateDownloadFragment) obj).declineUpdate();
                break;
        }
    }
}
