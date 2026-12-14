package com.withpersona.sdk2.inquiry.integration;

import android.view.View;
import com.amazon.lastmile.incidentreport.presentation.PhotoReviewPresenter;
import com.amazon.rabbit.incidentreport.presentation.PhotoReviewRenderer;
import com.withpersona.sdk2.inquiry.steps.ui.ComponentView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class IntegrationView$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ IntegrationView$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                IntegrationView.showRendering$lambda$6$lambda$3$lambda$1((Function1) this.f$0, (ComponentView) this.f$1, view);
                break;
            default:
                ((PhotoReviewRenderer) this.f$0).showRetakeConfirmationDialog((PhotoReviewPresenter.Model) this.f$1);
                break;
        }
    }
}
