package com.amazon.rabbit.android.presentation.stops;

import com.amazon.rds.swipebutton.RDSSwipeButton;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class BulkPickupStopArrivalFragment$$ExternalSyntheticLambda3 implements RDSSwipeButton.OnSwipeListener {
    public final /* synthetic */ BulkPickupStopArrivalFragment f$0;

    public /* synthetic */ BulkPickupStopArrivalFragment$$ExternalSyntheticLambda3(BulkPickupStopArrivalFragment bulkPickupStopArrivalFragment) {
        this.f$0 = bulkPickupStopArrivalFragment;
    }

    @Override // com.amazon.rds.swipebutton.RDSSwipeButton.OnSwipeListener
    public final void onSwipe(boolean z2) {
        this.f$0.onSwipedChangeListener(z2);
    }
}
