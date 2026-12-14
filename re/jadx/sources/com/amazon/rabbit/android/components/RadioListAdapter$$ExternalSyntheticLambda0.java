package com.amazon.rabbit.android.components;

import android.content.Context;
import android.view.View;
import com.amazon.meridian.modal.MeridianModal;
import com.amazon.rabbit.platform.authentication.ui.brics.signinpassword.SignInPasswordView;
import com.amazon.rabbit.poi.brics.poiexecutor.PoiExecutorRouter;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RadioListAdapter$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ RadioListAdapter$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                RadioListAdapter.onCreateViewHolder$lambda$0((RadioListAdapter) this.f$0, (RadioListAdapter.RadioListViewHolder) this.f$1, view);
                break;
            case 1:
                SignInPasswordView._init_$lambda$3((SignInPasswordView) this.f$0, (Context) this.f$1, view);
                break;
            default:
                PoiExecutorRouter.presentBreakOptions$lambda$3$0((MeridianModal) this.f$0, (PoiExecutorRouter) this.f$1, view);
                break;
        }
    }
}
