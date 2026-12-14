package com.amazon.maps.visualnav.ui;

import android.view.View;
import com.amazon.rabbit.android.presentation.bottledeposit.collectdeposititem.DepositItemAdapter;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class PoiDetailView$$ExternalSyntheticLambda24 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ PoiDetailView$$ExternalSyntheticLambda24(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                PoiDetailView.setClickListener$lambda$0((PoiDetailView) this.f$0, (PoiDetailView.PoiDetailViewListener) this.f$1, view);
                break;
            default:
                DepositItemAdapter.DepositItemViewHolder._init_$lambda$0((DepositItemAdapter.DepositItemViewHolder) this.f$0, (DepositItemAdapter) this.f$1, view);
                break;
        }
    }
}
