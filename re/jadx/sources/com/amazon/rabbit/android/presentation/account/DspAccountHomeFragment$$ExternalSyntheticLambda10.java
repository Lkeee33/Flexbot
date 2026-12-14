package com.amazon.rabbit.android.presentation.account;

import android.view.View;
import com.amazon.rabbit.lmp.earnings.presentation.common.viewholder.earningslist.InstantPayBannerViewHolder;
import com.scandit.datacapture.barcode.count.capture.map.BarcodeSpatialGridEditorView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class DspAccountHomeFragment$$ExternalSyntheticLambda10 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DspAccountHomeFragment$$ExternalSyntheticLambda10(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((DspAccountHomeFragment) obj).onClearCacheClicked();
                break;
            case 1:
                ((InstantPayBannerViewHolder) obj).onInstantPayInfoClicked();
                break;
            default:
                BarcodeSpatialGridEditorView.a((BarcodeSpatialGridEditorView) obj, view);
                break;
        }
    }
}
