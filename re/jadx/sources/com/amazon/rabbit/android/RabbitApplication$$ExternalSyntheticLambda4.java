package com.amazon.rabbit.android;

import com.amazon.rabbit.android.presentation.itinerary.ItinerarySummaryFragment;
import com.amazon.rabbit.android.presentation.navigation.NavigationActivity;
import com.google.android.material.textfield.ClearTextEndIconDelegate;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class RabbitApplication$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RabbitApplication$$ExternalSyntheticLambda4(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((RabbitApplication) obj).lambda$initializeResilientMode$4();
                break;
            case 1:
                ((ItinerarySummaryFragment) obj).lambda$setHeaderViewProvider$0();
                break;
            case 2:
                ((NavigationActivity) obj).onManualArriveOption();
                break;
            default:
                ((ClearTextEndIconDelegate) obj).animateIcon(true);
                break;
        }
    }
}
