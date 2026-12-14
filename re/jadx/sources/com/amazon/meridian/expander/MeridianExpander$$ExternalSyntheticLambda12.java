package com.amazon.meridian.expander;

import android.view.View;
import com.amazon.rabbit.android.presentation.delivery.ImagePreviewRetakeFragment;
import com.amazon.rabbit.android.presentation.reviewitems.rejectitems.ReturnReasonSelectionView;
import com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.C3002e0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class MeridianExpander$$ExternalSyntheticLambda12 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MeridianExpander$$ExternalSyntheticLambda12(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                MeridianExpander.updateHeaderClickListenerLTR$lambda$0((MeridianExpander) obj, view);
                break;
            case 1:
                ((ImagePreviewRetakeFragment) obj).lambda$onCreateView$0(view);
                break;
            case 2:
                ReturnReasonSelectionView._init_$lambda$1((ReturnReasonSelectionView) obj, view);
                break;
            default:
                C3002e0.a((C3002e0) obj, view);
                break;
        }
    }
}
