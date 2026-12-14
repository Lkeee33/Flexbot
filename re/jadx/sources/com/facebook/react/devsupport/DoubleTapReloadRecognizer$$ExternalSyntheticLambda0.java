package com.facebook.react.devsupport;

import com.amazon.rabbit.android.presentation.itinerary.ItineraryActivity;
import com.amazon.rabbit.android.presentation.navigation.NavigationActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class DoubleTapReloadRecognizer$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DoubleTapReloadRecognizer$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((DoubleTapReloadRecognizer) obj).doRefresh = false;
                break;
            case 1:
                ((ItineraryActivity) obj).lambda$setupRouteInjectionCard$3();
                break;
            default:
                ((NavigationActivity) obj).lambda$setupPhotoAttributeImageView$22();
                break;
        }
    }
}
