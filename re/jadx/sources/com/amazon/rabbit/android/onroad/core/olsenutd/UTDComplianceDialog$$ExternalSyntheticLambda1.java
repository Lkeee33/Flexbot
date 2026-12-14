package com.amazon.rabbit.android.onroad.core.olsenutd;

import android.view.View;
import com.amazon.rabbit.android.presentation.dialog.CallEmergencySupportActivity;
import com.amazon.rabbit.doorstepservices.presentation.verifyquestions.VerifyItemQuestionsView;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class UTDComplianceDialog$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ UTDComplianceDialog$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                UTDComplianceDialog.bindButtons$lambda$0$1$0((UTDComplianceDialog) this.f$0, (UTDComplianceDialogType.CtaAction) this.f$1, view);
                break;
            case 1:
                CallEmergencySupportActivity.onCreate$lambda$1((CallEmergencySupportActivity) this.f$0, (String) this.f$1, view);
                break;
            default:
                VerifyItemQuestionsView.showReadyToSubmitModal$lambda$0$1$0((VerifyItemQuestionsView) this.f$0, (RDSModal) this.f$1, view);
                break;
        }
    }
}
