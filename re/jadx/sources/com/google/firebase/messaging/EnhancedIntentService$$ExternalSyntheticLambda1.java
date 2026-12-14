package com.google.firebase.messaging;

import android.content.Intent;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.aviavailable.AviAvailableView;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.aviavailable.AviAvailableViewResources;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes14.dex */
public final /* synthetic */ class EnhancedIntentService$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ EnhancedIntentService$$ExternalSyntheticLambda1(Object obj, Object obj2, int i2, Object obj3) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((EnhancedIntentService) this.f$0).lambda$processIntent$0((Intent) this.f$1, (TaskCompletionSource) this.f$2);
                break;
            default:
                AviAvailableView.updateTextViews$lambda$0$0((AviAvailableViewResources) this.f$0, (MeridianText) this.f$1, (AviAvailableView) this.f$2);
                break;
        }
    }
}
