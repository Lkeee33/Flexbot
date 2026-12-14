package com.amazon.rabbit.activityhub.standingsV3.category.widget;

import android.content.Context;
import android.view.View;
import com.amazon.rabbit.android.securedelivery.offlinemodeguardraildialog.OfflineModeGuardrailDialogView;
import com.amazon.rabbit.platform.authentication.ui.brics.securityquestions.SecurityQuestionsView;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class StandingsCategoryTileAdapter$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ StandingsCategoryTileAdapter$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                StandingsCategoryTileAdapter.onBindViewHolder$lambda$0((StandingsCategoryTileAdapter) this.f$0, (CategoryTileViewState) this.f$1, view);
                break;
            case 1:
                OfflineModeGuardrailDialogView.buildModal$lambda$2$0$1((OfflineModeGuardrailDialogView) this.f$0, (RDSModal) this.f$1, view);
                break;
            default:
                SecurityQuestionsView._init_$lambda$1((SecurityQuestionsView) this.f$0, (Context) this.f$1, view);
                break;
        }
    }
}
