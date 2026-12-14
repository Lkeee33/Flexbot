package com.amazon.rabbit.android.onroad.core.olsenutd;

import android.view.View;
import com.amazon.rabbit.android.presentation.dialog.CallEmergencySupportActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class UTDComplianceDialog$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ UTDComplianceDialog$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                UTDComplianceDialog.bindButtons$lambda$0$0((UTDComplianceDialog) this.f$0, (UTDComplianceDialogType.Content) this.f$1, view);
                break;
            default:
                CallEmergencySupportActivity.onCreate$lambda$0((CallEmergencySupportActivity) this.f$0, (String) this.f$1, view);
                break;
        }
    }
}
