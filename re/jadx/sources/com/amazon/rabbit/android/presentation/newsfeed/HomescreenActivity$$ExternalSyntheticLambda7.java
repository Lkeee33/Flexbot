package com.amazon.rabbit.android.presentation.newsfeed;

import com.scandit.datacapture.id.internal.module.isomdl.IsoMdlBleBackend$listener$1;
import com.withpersona.sdk2.inquiry.internal.workflow.WorkflowStepFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class HomescreenActivity$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ HomescreenActivity$$ExternalSyntheticLambda7(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                HomescreenActivity.emitBlockPlusDeepLinkEvent$lambda$0((HomescreenActivity) obj);
                break;
            case 1:
                IsoMdlBleBackend$listener$1.onDisconnected$lambda$3((IsoMdlBleBackend$listener$1) obj);
                break;
            default:
                ((WorkflowStepFragment) obj).startPostponedEnterTransition();
                break;
        }
    }
}
