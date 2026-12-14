package com.amazon.rabbit.activityhub.faq.adapter;

import android.view.View;
import com.amazon.rabbit.activityhub.faq.gateway.HyperlinkDefinition;
import com.amazon.rabbit.android.accessinformation.api.guardrail.modal.listener.AccessGuardrailRDSModalButtonsClickListener;
import com.amazon.rabbit.android.questionverification.presentation.optionalquestions.OptionalQuestionView;
import com.amazon.rds.modal.RDSModal;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class FAQListAdapter$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ FAQListAdapter$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                FAQListAdapter.getChildView$lambda$0$0((FAQListAdapter) this.f$0, (HyperlinkDefinition) this.f$1, view);
                break;
            case 1:
                ((AccessGuardrailRDSModalButtonsClickListener) this.f$0).onPrimaryButtonClick((RDSModal) this.f$1);
                break;
            default:
                OptionalQuestionView.updateChoices$lambda$0$2((OptionalQuestionView) this.f$0, (List) this.f$1, view);
                break;
        }
    }
}
