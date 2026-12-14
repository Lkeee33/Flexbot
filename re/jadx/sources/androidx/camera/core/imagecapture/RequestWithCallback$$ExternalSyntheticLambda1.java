package androidx.camera.core.imagecapture;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.amazon.rabbit.android.presentation.pickup.PickupConfirmationFragment;
import com.amazon.rds.swipebutton.RDSSwipeButton;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RequestWithCallback$$ExternalSyntheticLambda1 implements CallbackToFutureAdapter.Resolver, RDSSwipeButton.OnSwipeListener {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RequestWithCallback$$ExternalSyntheticLambda1(Object obj) {
        this.f$0 = obj;
    }

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return ((RequestWithCallback) this.f$0).lambda$new$1(completer);
    }

    @Override // com.amazon.rds.swipebutton.RDSSwipeButton.OnSwipeListener
    public void onSwipe(boolean z2) {
        ((PickupConfirmationFragment) this.f$0).lambda$initializeMainView$0(z2);
    }
}
