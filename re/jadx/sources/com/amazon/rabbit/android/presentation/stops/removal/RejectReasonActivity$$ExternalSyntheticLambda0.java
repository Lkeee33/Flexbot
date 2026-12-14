package com.amazon.rabbit.android.presentation.stops.removal;

import com.scandit.datacapture.id.internal.module.isomdl.IsoMdlBleBackend$listener$1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class RejectReasonActivity$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ boolean f$1;

    public /* synthetic */ RejectReasonActivity$$ExternalSyntheticLambda0(int i2, boolean z2, Object obj) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((RejectReasonActivity) this.f$0).lambda$onRejectionCompleted$1(this.f$1);
                break;
            default:
                IsoMdlBleBackend$listener$1.onRequirementsChecked$lambda$5((IsoMdlBleBackend$listener$1) this.f$0, this.f$1);
                break;
        }
    }
}
