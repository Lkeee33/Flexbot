package com.withpersona.sdk2.inquiry.selfie.view;

import android.content.Context;
import com.amazon.rabbit.android.itinerary.routesequencedialog.RouteSequenceDialogHelper;
import com.amazon.rds.modal.RDSModal;
import com.withpersona.sdk2.inquiry.selfie.databinding.Pi2OldSelfieOverlayBinding;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class OldSelfieOverlayView$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ OldSelfieOverlayView$$ExternalSyntheticLambda5(Object obj, Object obj2, int i2, Object obj3) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return OldSelfieOverlayView.switchAnimation$lambda$17$lambda$16$lambda$15((OldSelfieOverlayView) this.f$0, (Pi2OldSelfieOverlayBinding) this.f$1, (Function0) this.f$2);
            default:
                return RouteSequenceDialogHelper.showRouteSequenceInfoDialog$lambda$0$1$0((RouteSequenceDialogHelper) this.f$0, (Context) this.f$1, (RDSModal) this.f$2);
        }
    }
}
