package androidx.compose.foundation.layout;

import androidx.camera.video.internal.encoder.BufferCopiedEncodedData;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Arrangement$$ExternalSyntheticLambda0 implements CallbackToFutureAdapter.Resolver, Arrangement.SpacingAlignmentCalculator {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ Arrangement$$ExternalSyntheticLambda0(Object obj) {
        this.f$0 = obj;
    }

    @Override // androidx.compose.foundation.layout.Arrangement.SpacingAlignmentCalculator
    public int align(int i2, LayoutDirection layoutDirection) {
        return Arrangement.spacedBy_D5KLDUw$lambda$0((Alignment.Horizontal) this.f$0, i2, layoutDirection);
    }

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return BufferCopiedEncodedData.lambda$new$0((AtomicReference) this.f$0, completer);
    }
}
