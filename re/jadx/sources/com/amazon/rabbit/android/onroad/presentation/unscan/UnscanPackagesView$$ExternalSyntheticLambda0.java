package com.amazon.rabbit.android.onroad.presentation.unscan;

import android.view.View;
import com.amazon.rabbit.android.presentation.debug.sreconoverrides.EditSreconOverridesFragment;
import com.amazon.rabbit.android.presentation.workschedule.view.ScheduledDayDetailView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class UnscanPackagesView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ UnscanPackagesView$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                UnscanPackagesView._init_$lambda$1((UnscanPackagesView) obj, view);
                break;
            case 1:
                EditSreconOverridesFragment.onCreateView$lambda$0$3((EditSreconOverridesFragment) obj, view);
                break;
            default:
                ((ScheduledDayDetailView) obj).lambda$setupBindings$0(view);
                break;
        }
    }
}
