package com.amazon.rabbit.android.updater;

import android.view.View;
import com.amazon.maps.engagement.fragment.AccessCodeSelectionSheetFragment;
import com.amazon.rabbit.android.lasthundredyards.substopselection.SubstopSelectionView;
import com.amazon.rabbit.android.presentation.core.RabbitDrawerManager;
import com.amazon.rabbit.android.shared.callsupport.CallSupportDialog;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class DeviceNotCompatibleFragment$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DeviceNotCompatibleFragment$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((DeviceNotCompatibleFragment) obj).lambda$onCreateView$0(view);
                break;
            case 1:
                ((AccessCodeSelectionSheetFragment) obj).submitFeedback();
                break;
            case 2:
                SubstopSelectionView.handleButtonState$lambda$0((SubstopSelectionView) obj, view);
                break;
            case 3:
                RabbitDrawerManager.setupMposMenu$lambda$0$0((RabbitDrawerManager) obj, view);
                break;
            default:
                CallSupportDialog._init_$lambda$1((CallSupportDialog) obj, view);
                break;
        }
    }
}
