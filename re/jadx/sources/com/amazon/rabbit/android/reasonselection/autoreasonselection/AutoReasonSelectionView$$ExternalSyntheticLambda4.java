package com.amazon.rabbit.android.reasonselection.autoreasonselection;

import androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class AutoReasonSelectionView$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ AutoReasonSelectionView$$ExternalSyntheticLambda4(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return AutoReasonSelectionView.render$lambda$4((AutoReasonSelectionView) this.f$0, (String) this.f$1);
            default:
                return ((AndroidTextContextMenuToolbarProvider) this.f$0).observeAndGetBounds((TextContextMenuDataProvider) this.f$1);
        }
    }
}
