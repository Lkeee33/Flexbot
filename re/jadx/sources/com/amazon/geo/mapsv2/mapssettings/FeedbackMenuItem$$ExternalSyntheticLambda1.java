package com.amazon.geo.mapsv2.mapssettings;

import android.view.View;
import com.amazon.rabbit.unifiedautoassign.displayuserprogress.DisplayProgressView;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class FeedbackMenuItem$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ FeedbackMenuItem$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                FeedbackMenuItem.showFeedbackDisclaimerText$lambda$0$0((RDSModal) this.f$0, (FeedbackMenuItem) this.f$1, view);
                break;
            default:
                ((DisplayProgressView) this.f$0).copyAddressToClipboard((String) this.f$1);
                break;
        }
    }
}
