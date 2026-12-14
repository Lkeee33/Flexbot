package com.amazon.rabbit.activityhub.promotions.details;

import android.view.View;
import com.amazon.rabbit.android.presentation.dialog.BluetoothNotificationDialog;
import com.amazon.rabbit.lapin.metric.LapinMetric;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class PromotionV2DetailsView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ PromotionV2DetailsView$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                PromotionV2DetailsView.setHyperlink$lambda$0((PromotionV2DetailsView) this.f$0, (LapinMetric) this.f$1, view);
                break;
            default:
                BluetoothNotificationDialog.setupHelpOptionsButton$lambda$0((List) this.f$0, (BluetoothNotificationDialog) this.f$1, view);
                break;
        }
    }
}
