package com.amazon.meridian.input;

import android.view.View;
import com.amazon.maps.engagement.widget.PreviewMediaDialog;
import com.amazon.rabbit.android.presentation.delivery.group.GroupDeliverySelectionFragment;
import com.amazon.rabbit.android.robot.pairwithrobot.PairWithRobotView;
import com.amazon.rabbit.pickup.pickupsummaryextension.PickupSummaryRefactorView;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class MeridianInput$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MeridianInput$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                super/*android.view.View*/.performClick();
                break;
            case 1:
                PreviewMediaDialog.createAnnotationEnabledViewStructure$lambda$0$0$0((PreviewMediaDialog) obj, view);
                break;
            case 2:
                ((RDSModal) obj).dismiss();
                break;
            case 3:
                ((GroupDeliverySelectionFragment) obj).onBatchScanButton();
                break;
            case 4:
                PairWithRobotView._init_$lambda$0((PairWithRobotView) obj, view);
                break;
            default:
                PickupSummaryRefactorView.render$lambda$2((PickupSummaryRefactorView) obj, view);
                break;
        }
    }
}
