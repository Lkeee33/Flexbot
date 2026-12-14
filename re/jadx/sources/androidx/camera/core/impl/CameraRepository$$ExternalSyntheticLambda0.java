package androidx.camera.core.impl;

import android.view.View;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.google.android.material.bottomsheet.BottomSheetDragHandleView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CameraRepository$$ExternalSyntheticLambda0 implements CallbackToFutureAdapter.Resolver, AccessibilityViewCommand {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ CameraRepository$$ExternalSyntheticLambda0(Object obj) {
        this.f$0 = obj;
    }

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return ((CameraRepository) this.f$0).lambda$deinit$0(completer);
    }

    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
    public boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
        BottomSheetDragHandleView bottomSheetDragHandleView = (BottomSheetDragHandleView) this.f$0;
        int i2 = BottomSheetDragHandleView.$r8$clinit;
        return bottomSheetDragHandleView.expandOrCollapseBottomSheetIfPossible();
    }
}
