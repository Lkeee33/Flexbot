package com.amazon.rabbit.android.presentation.itinerary;

import com.amazon.rabbit.android.presentation.avd.AgeVerifiedDeliveryBaseFragment;
import io.reactivex.rxjava3.functions.Consumer;
import java.util.List;
import java.util.Optional;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class ItineraryActivity$$ExternalSyntheticLambda25 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ItineraryActivity$$ExternalSyntheticLambda25(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // io.reactivex.rxjava3.functions.Consumer
    public final void accept(Object obj) throws Throwable {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                ((ItineraryActivity) obj2).handleRouteInjectionResult((Optional) obj);
                break;
            default:
                ((AgeVerifiedDeliveryBaseFragment) obj2).lambda$loadStopsAndTrs$2((List) obj);
                break;
        }
    }
}
