package com.amazon.meridian.alert;

import android.view.View;
import com.amazon.rabbit.android.communication.brics.chat.ChatView;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.takephoto.TakePhotoView;
import com.amazon.rabbit.android.presentation.alert.dialog.CallSupportAgentDialog;
import com.amazon.rabbit.avd.presentation.DatePickerDialog;
import com.amazon.rabbit.returns.business.multiturn.MultiTurnConfirmationView;
import com.scandit.datacapture.barcode.internal.module.ui.popover.C3070g;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class MeridianAlert$$ExternalSyntheticLambda24 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MeridianAlert$$ExternalSyntheticLambda24(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                MeridianAlert.updateClose$lambda$1((MeridianAlert) obj, view);
                break;
            case 1:
                ChatView.getActionItems$lambda$0((ChatView) obj, view);
                break;
            case 2:
                TakePhotoView._init_$lambda$1((TakePhotoView) obj, view);
                break;
            case 3:
                ((CallSupportAgentDialog) obj).lambda$initView$1(view);
                break;
            case 4:
                DatePickerDialog.init$lambda$2$0((DatePickerDialog) obj, view);
                break;
            case 5:
                MultiTurnConfirmationView.render$lambda$0((MultiTurnConfirmationView) obj, view);
                break;
            default:
                C3070g.a((C3070g) obj, view);
                break;
        }
    }
}
