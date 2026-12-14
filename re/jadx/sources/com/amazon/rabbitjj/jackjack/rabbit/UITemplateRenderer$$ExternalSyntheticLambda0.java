package com.amazon.rabbitjj.jackjack.rabbit;

import android.view.View;
import com.amazon.rabbit.android.presentation.core.RabbitDrawerManager;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes17.dex */
public final /* synthetic */ class UITemplateRenderer$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ UITemplateRenderer$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                UITemplateRenderer.renderButtonComponent$lambda$0((UITemplateRenderer) this.f$0, (ButtonConfig) this.f$1, view);
                break;
            default:
                RabbitDrawerManager.setUpHomeButtonToolbar$lambda$0((Class) this.f$0, (RabbitDrawerManager) this.f$1, view);
                break;
        }
    }
}
