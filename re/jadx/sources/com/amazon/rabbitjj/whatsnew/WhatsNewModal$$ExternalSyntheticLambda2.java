package com.amazon.rabbitjj.whatsnew;

import android.view.View;
import com.amazon.rabbit.android.onroad.presentation.gotolocation.GoToLocationView;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes17.dex */
public final /* synthetic */ class WhatsNewModal$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ RDSModal f$1;

    public /* synthetic */ WhatsNewModal$$ExternalSyntheticLambda2(Object obj, RDSModal rDSModal, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = rDSModal;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                WhatsNewModal.buildAndShow$lambda$1((WhatsNewModal) this.f$0, this.f$1, view);
                break;
            default:
                GoToLocationView.showSkipStopsDialog$lambda$0((GoToLocationView) this.f$0, this.f$1, view);
                break;
        }
    }
}
