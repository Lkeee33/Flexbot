package com.withpersona.sdk2.inquiry.selfie.view;

import com.amazon.rabbit.android.presentation.alert.dialog.StopChangedDialog;
import com.withpersona.sdk2.inquiry.selfie.databinding.Pi2OldSelfieOverlayBinding;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class OldSelfieOverlayView$$ExternalSyntheticLambda12 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ OldSelfieOverlayView$$ExternalSyntheticLambda12(Object obj, Object obj2, int i2, Object obj3) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OldSelfieOverlayView.playBlinkAnimation$lambda$19((OldSelfieOverlayView) this.f$0, (Pi2OldSelfieOverlayBinding) this.f$1, (Function0) this.f$2);
                break;
            default:
                StopChangedDialog.setupView$lambda$2((StopChangedDialog) this.f$0, (List) this.f$1, (List) this.f$2);
                break;
        }
    }
}
