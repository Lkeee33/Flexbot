package com.amazon.rabbit.android.presentation.account;

import android.view.View;
import com.amazon.rabbit.android.dvic.presentation.dvicscanvin.overview.ScanVINOverviewView;
import com.amazon.rabbit.lmp.earnings.presentation.common.viewholder.widgetfeed.IncludedInPaymentWidgetViewHolder;
import com.scandit.datacapture.barcode.count.capture.map.BarcodeSpatialGridEditorView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class DspAccountHomeFragment$$ExternalSyntheticLambda11 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DspAccountHomeFragment$$ExternalSyntheticLambda11(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                DspAccountHomeFragment.setupBindings$lambda$0((DspAccountHomeFragment) obj, view);
                break;
            case 1:
                ScanVINOverviewView._init_$lambda$0((ScanVINOverviewView) obj, view);
                break;
            case 2:
                IncludedInPaymentWidgetViewHolder.renderBlocksIncludedInPayment$lambda$0((IncludedInPaymentWidgetViewHolder) obj, view);
                break;
            default:
                BarcodeSpatialGridEditorView.b((BarcodeSpatialGridEditorView) obj, view);
                break;
        }
    }
}
