package com.amazon.geospatial.offline.elcamino;

import com.amazon.geo.client.navigation.OnceTask;
import com.amazon.geo.client.navigation.TaskQueueIdentifier;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.presentation.stops.removal.RejectReasonActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class ECTaskScheduler$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ ECTaskScheduler$$ExternalSyntheticLambda1(Object obj, Object obj2, int i2, Object obj3) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((ECTaskScheduler) this.f$0).executeOnce((OnceTask) this.f$1, (TaskQueueIdentifier) this.f$2);
                break;
            default:
                ((RejectReasonActivity) this.f$0).lambda$setCallPopupProperties$11((MeridianButton) this.f$1, (MeridianText) this.f$2);
                break;
        }
    }
}
