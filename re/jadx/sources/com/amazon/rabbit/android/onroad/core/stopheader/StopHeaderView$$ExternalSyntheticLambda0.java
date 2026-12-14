package com.amazon.rabbit.android.onroad.core.stopheader;

import android.view.View;
import com.amazon.rabbit.android.delivery.displaydeliverysummary.DisplayDeliverySummaryView;
import com.amazon.rabbit.business.nfcscan.nfclatecheckin.NFCLateCheckinView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class StopHeaderView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ StopHeaderView$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((Function1) obj).invoke(view);
                break;
            case 1:
                DisplayDeliverySummaryView.render$lambda$1((DisplayDeliverySummaryView) obj, view);
                break;
            default:
                NFCLateCheckinView._init_$lambda$0((NFCLateCheckinView) obj, view);
                break;
        }
    }
}
