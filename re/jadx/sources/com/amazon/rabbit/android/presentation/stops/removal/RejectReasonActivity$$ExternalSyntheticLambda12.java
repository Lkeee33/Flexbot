package com.amazon.rabbit.android.presentation.stops.removal;

import android.app.AlertDialog;
import android.view.View;
import com.withpersona.sdk2.inquiry.steps.ui.components.helpbottomsheet.HelpBottomSheetController;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class RejectReasonActivity$$ExternalSyntheticLambda12 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ RejectReasonActivity$$ExternalSyntheticLambda12(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ((RejectReasonActivity) this.f$0).lambda$showCallPopup$7((AlertDialog) this.f$1, view);
                break;
            default:
                HelpBottomSheetController.show$lambda$5((HelpBottomSheetController) this.f$0, (Function0) this.f$1, view);
                break;
        }
    }
}
