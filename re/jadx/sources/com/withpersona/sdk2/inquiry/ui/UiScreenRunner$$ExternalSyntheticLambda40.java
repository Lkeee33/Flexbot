package com.withpersona.sdk2.inquiry.ui;

import android.view.View;
import com.amazon.rabbit.lmp.earnings.presentation.cashout.bric.CashoutView;
import com.amazon.rds.modal.RDSModal;
import com.withpersona.sdk2.inquiry.shared.ui.ButtonWithLoadingIndicator;
import com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class UiScreenRunner$$ExternalSyntheticLambda40 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ UiScreenRunner$$ExternalSyntheticLambda40(Object obj, Object obj2, int i2, Object obj3) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                UiScreenRunner.updateRendering$lambda$43$lambda$42((ButtonWithLoadingIndicator) this.f$0, (UiComponent) this.f$1, (View) this.f$2, view);
                break;
            default:
                CashoutView.showErrorModal$lambda$1$0$1((RDSModal) this.f$0, (CashoutView) this.f$1, (String) this.f$2, view);
                break;
        }
    }
}
