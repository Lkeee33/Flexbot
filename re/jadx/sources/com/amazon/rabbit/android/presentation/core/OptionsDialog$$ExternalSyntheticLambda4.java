package com.amazon.rabbit.android.presentation.core;

import android.view.View;
import androidx.compose.foundation.MagnifierNode$$ExternalSyntheticLambda1;
import com.amazon.rabbit.android.onroad.core.selectexceptionreason.SelectExceptionReasonView;
import com.amazon.rabbit.android.presentation.stopdetail.StopDetailDrawerActivity;
import com.amazon.rabbit.incidentreport.presentation.ContactInfoInputView;
import com.amazon.rabbit.routeassignment.presentation.routereadywithoutcart.AutoAssignRouteReadyWithoutCartView;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class OptionsDialog$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ OptionsDialog$$ExternalSyntheticLambda4(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((OptionsDialog) obj).lambda$onCreateView$1(view);
                break;
            case 1:
                ((RDSModal) obj).dismiss();
                break;
            case 2:
                SelectExceptionReasonView._init_$lambda$2((SelectExceptionReasonView) obj, view);
                break;
            case 3:
                ((StopDetailDrawerActivity) obj).lambda$onCreate$1(view);
                break;
            case 4:
                ContactInfoInputView.setCallbackFunctions$lambda$4$0((ContactInfoInputView) obj, view);
                break;
            case 5:
                AutoAssignRouteReadyWithoutCartView.proceedToScanPackagesClickListener$lambda$0((AutoAssignRouteReadyWithoutCartView) obj, view);
                break;
            default:
                ((MagnifierNode$$ExternalSyntheticLambda1) obj).invoke();
                break;
        }
    }
}
