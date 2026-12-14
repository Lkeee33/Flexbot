package com.amazon.rabbit.android.tedp.presenters.root;

import android.content.Context;
import android.view.View;
import com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.UnqualifiedRewardsTierFragment;
import com.amazon.rabbit.platform.authentication.ui.brics.signinpassword.SignInPasswordView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class RootRenderer$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RootRenderer$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                RootRenderer.renderModel$lambda$0((RootPresenter.Model) obj, view);
                break;
            case 1:
                ((Function1) obj).invoke(view);
                break;
            case 2:
                UnqualifiedRewardsTierFragment.attachOnClickButtonListener$lambda$3((UnqualifiedRewardsTierFragment) obj, view);
                break;
            default:
                SignInPasswordView._init_$lambda$2((Context) obj, view);
                break;
        }
    }
}
