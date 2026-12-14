package com.amazon.rabbit.android.presentation.itinerary;

import com.amazon.rabbit.android.presentation.stops.PickupStopArrivalFragment;
import io.reactivex.rxjava3.functions.Consumer;
import kotlin.Pair;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class ItineraryActivity$$ExternalSyntheticLambda4 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ItineraryActivity$$ExternalSyntheticLambda4(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // io.reactivex.rxjava3.functions.Consumer
    public final void accept(Object obj) throws Throwable {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                ((ItineraryActivity) obj2).lambda$showAcknowledgmentDialogIfEligible$28((Throwable) obj);
                break;
            default:
                ((PickupStopArrivalFragment) obj2).lambda$takeSelfieCheck$10((Pair) obj);
                break;
        }
    }
}
