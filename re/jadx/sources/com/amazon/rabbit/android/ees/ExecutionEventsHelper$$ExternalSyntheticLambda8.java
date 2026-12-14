package com.amazon.rabbit.android.ees;

import com.amazon.rabbit.android.ees.model.TransportRequestEventName;
import com.withpersona.sdk2.inquiry.selfie.databinding.Pi2OldSelfieOverlayBinding;
import com.withpersona.sdk2.inquiry.selfie.view.OldSelfieOverlayView;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ExecutionEventsHelper$$ExternalSyntheticLambda8 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ ExecutionEventsHelper$$ExternalSyntheticLambda8(Object obj, Object obj2, int i2, Object obj3) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((ExecutionEventsHelper) this.f$0).lambda$storeTransportRequestsAsync$14((List) this.f$1, (TransportRequestEventName) this.f$2);
                break;
            default:
                OldSelfieOverlayView.switchAnimation$lambda$17$lambda$16((OldSelfieOverlayView) this.f$0, (Pi2OldSelfieOverlayBinding) this.f$1, (Function0) this.f$2);
                break;
        }
    }
}
