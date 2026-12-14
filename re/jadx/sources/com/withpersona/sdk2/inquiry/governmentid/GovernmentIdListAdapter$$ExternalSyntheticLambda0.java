package com.withpersona.sdk2.inquiry.governmentid;

import android.view.View;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import com.amazon.rabbit.android.presentation.debug.WeblabSelectionAdapter;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class GovernmentIdListAdapter$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ GovernmentIdListAdapter$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                GovernmentIdListAdapter.onBindViewHolder$lambda$3((GovernmentIdListAdapter) this.f$0, (EnabledIdClass) this.f$1, view);
                break;
            default:
                WeblabSelectionAdapter.getView$lambda$0((WeblabSelectionAdapter) this.f$0, (WeblabId) this.f$1, view);
                break;
        }
    }
}
