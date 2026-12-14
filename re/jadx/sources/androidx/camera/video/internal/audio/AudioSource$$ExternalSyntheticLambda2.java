package androidx.camera.video.internal.audio;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.amazon.rabbit.android.presentation.scan.ScanFragmentWithRecyclerView;
import com.amazon.rds.swipebutton.RDSSwipeButton;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AudioSource$$ExternalSyntheticLambda2 implements CallbackToFutureAdapter.Resolver, RDSSwipeButton.OnSwipeListener {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ AudioSource$$ExternalSyntheticLambda2(Object obj) {
        this.f$0 = obj;
    }

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return ((AudioSource) this.f$0).lambda$release$5(completer);
    }

    @Override // com.amazon.rds.swipebutton.RDSSwipeButton.OnSwipeListener
    public void onSwipe(boolean z2) {
        ((ScanFragmentWithRecyclerView) this.f$0).lambda$onCreateView$1(z2);
    }
}
