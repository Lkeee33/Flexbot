package com.mrousavy.camera.core.extensions;

import android.util.Size;
import androidx.camera.core.resolutionselector.ResolutionFilter;
import com.amazon.rabbit.android.presentation.account.CspAccountActivity;
import com.amazon.rabbit.android.presentation.alert.notification.BlockingNotificationFragment;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes17.dex */
public final /* synthetic */ class ResolutionSelector_forSizeKt$$ExternalSyntheticLambda2 implements BlockingNotificationFragment.Callbacks, ResolutionFilter {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ResolutionSelector_forSizeKt$$ExternalSyntheticLambda2(Object obj) {
        this.f$0 = obj;
    }

    @Override // androidx.camera.core.resolutionselector.ResolutionFilter
    public List filter(List list, int i2) {
        return ResolutionSelector_forSizeKt.forSize$lambda$0((Size) this.f$0, list, i2);
    }

    @Override // com.amazon.rabbit.android.presentation.alert.notification.BlockingNotificationFragment.Callbacks
    public void onActionResult(int i2) {
        ((CspAccountActivity) this.f$0).lambda$new$2(i2);
    }
}
