package androidx.camera.core.impl;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.amazon.rabbit.android.presentation.stops.BulkDeliveryStopArrivalFragment;
import com.amazon.rds.swipebutton.RDSSwipeButton;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LiveDataObservable$$ExternalSyntheticLambda3 implements CallbackToFutureAdapter.Resolver, RDSSwipeButton.OnSwipeListener {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ LiveDataObservable$$ExternalSyntheticLambda3(Object obj) {
        this.f$0 = obj;
    }

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return ((LiveDataObservable) this.f$0).lambda$fetchData$1(completer);
    }

    @Override // com.amazon.rds.swipebutton.RDSSwipeButton.OnSwipeListener
    public void onSwipe(boolean z2) {
        ((BulkDeliveryStopArrivalFragment) this.f$0).lambda$onCreateView$0(z2);
    }
}
