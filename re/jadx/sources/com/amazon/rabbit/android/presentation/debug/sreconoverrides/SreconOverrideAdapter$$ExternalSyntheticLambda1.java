package com.amazon.rabbit.android.presentation.debug.sreconoverrides;

import android.view.MenuItem;
import android.view.View;
import com.amazon.rabbit.android.presentation.checkin.PostCheckinStateMachineActivity$sdsHelpMenuListener$1;
import kotlin.Pair;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class SreconOverrideAdapter$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ SreconOverrideAdapter$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                SreconOverrideAdapter.getView$lambda$1((SreconOverrideAdapter) this.f$0, (Pair) this.f$1, view);
                break;
            default:
                ((PostCheckinStateMachineActivity$sdsHelpMenuListener$1) this.f$0).onMenuOptionSelected((MenuItem) this.f$1);
                break;
        }
    }
}
