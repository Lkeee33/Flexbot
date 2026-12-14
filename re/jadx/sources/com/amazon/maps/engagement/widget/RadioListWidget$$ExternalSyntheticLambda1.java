package com.amazon.maps.engagement.widget;

import android.view.View;
import com.amazon.flex.rabbit.sentinel.takeSelfie.TakeSelfieView;
import com.amazon.rabbit.android.keyforbusiness.lockbox.packageplacement.LockboxPackagePlacementView;
import com.amazon.rabbit.android.payments.sdk.presentation.LegacyCashCollectionFragment;
import com.withpersona.sdk2.inquiry.permissions.OldBottomSheetDialogView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class RadioListWidget$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RadioListWidget$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((RadioListWidget$$ExternalSyntheticLambda0) obj).invoke(view);
                break;
            case 1:
                TakeSelfieView._init_$lambda$2((TakeSelfieView) obj, view);
                break;
            case 2:
                LockboxPackagePlacementView.lambda$0$0((LockboxPackagePlacementView) obj, view);
                break;
            case 3:
                LegacyCashCollectionFragment.onCreateView$lambda$3$0((LegacyCashCollectionFragment) obj, view);
                break;
            default:
                OldBottomSheetDialogView.showRendering$lambda$12$lambda$6((OldBottomSheetDialogView) obj, view);
                break;
        }
    }
}
