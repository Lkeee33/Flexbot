package com.amazon.rabbit.android.updater;

import android.view.View;
import com.amazon.rabbit.android.presentation.pickup.swa.containerinformation.ContainerInformationView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class UpdateDownloadFragment$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ UpdateDownloadFragment$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((UpdateDownloadFragment) obj).acceptUpdate();
                break;
            default:
                ContainerInformationView.setUpPrimaryButtonListener$lambda$0((ContainerInformationView) obj, view);
                break;
        }
    }
}
