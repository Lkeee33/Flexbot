package androidx.camera.core.impl;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.widget.NestedScrollView;
import com.amazon.rabbit.android.presentation.stopdetail.LegacyStopDetailFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DeferrableSurface$$ExternalSyntheticLambda1 implements CallbackToFutureAdapter.Resolver, NestedScrollView.OnScrollChangeListener {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DeferrableSurface$$ExternalSyntheticLambda1(Object obj) {
        this.f$0 = obj;
    }

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return ((DeferrableSurface) this.f$0).lambda$new$1(completer);
    }

    @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
    public void onScrollChange(NestedScrollView nestedScrollView, int i2, int i3, int i4, int i5) {
        ((LegacyStopDetailFragment) this.f$0).lambda$onCreateView$0(nestedScrollView, i2, i3, i4, i5);
    }
}
