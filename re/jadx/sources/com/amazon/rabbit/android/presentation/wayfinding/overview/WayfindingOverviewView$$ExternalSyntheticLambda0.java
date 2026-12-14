package com.amazon.rabbit.android.presentation.wayfinding.overview;

import android.content.Context;
import android.view.View;
import com.amazon.rabbit.lmp.earnings.presentation.common.recycleradapter.EarningsListRecyclerAdapter;
import com.amazon.rabbit.lmp.earnings.presentation.common.viewholder.earningslist.EarningsRowViewHolder;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class WayfindingOverviewView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ WayfindingOverviewView$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                WayfindingOverviewView._init_$lambda$3((WayfindingOverviewView) this.f$0, (Context) this.f$1, view);
                break;
            default:
                EarningsListRecyclerAdapter.onCreateViewHolder$lambda$0((EarningsRowViewHolder) this.f$0, (EarningsListRecyclerAdapter) this.f$1, view);
                break;
        }
    }
}
