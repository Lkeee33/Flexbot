package com.amazon.rabbit.android.onroad.presentation.gotolocation;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.amazon.rabbit.lmp.earnings.presentation.common.view.EarningsDetailLineItem;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class GoToLocationView$$ExternalSyntheticLambda7 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ViewGroup f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ GoToLocationView$$ExternalSyntheticLambda7(ViewGroup viewGroup, int i2, Object obj) {
        this.$r8$classId = i2;
        this.f$0 = viewGroup;
        this.f$1 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                GoToLocationView._init_$lambda$7((GoToLocationView) this.f$0, (Context) this.f$1, view);
                break;
            default:
                EarningsDetailLineItem.setInformationSheet$lambda$0$0$0((EarningsDetailLineItem) this.f$0, (EarningsDetailLineItem.InformationSheet) this.f$1, view);
                break;
        }
    }
}
