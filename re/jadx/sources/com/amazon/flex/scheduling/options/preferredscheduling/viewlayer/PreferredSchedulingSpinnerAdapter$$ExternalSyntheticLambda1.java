package com.amazon.flex.scheduling.options.preferredscheduling.viewlayer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.amazon.rabbit.platform.authentication.ui.brics.challengeverification.ChallengeVerificationView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class PreferredSchedulingSpinnerAdapter$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ViewGroup f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ PreferredSchedulingSpinnerAdapter$$ExternalSyntheticLambda1(ViewGroup viewGroup, int i2, Object obj) {
        this.$r8$classId = i2;
        this.f$0 = viewGroup;
        this.f$1 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                PreferredSchedulingSpinnerAdapter.getView$lambda$0((RelativeLayout) this.f$0, (PreferredSchedulingSpinnerAdapter) this.f$1, view);
                break;
            default:
                ChallengeVerificationView._init_$lambda$3((ChallengeVerificationView) this.f$0, (Context) this.f$1, view);
                break;
        }
    }
}
