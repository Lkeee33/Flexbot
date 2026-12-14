package com.amazon.rabbit.avd.presentation.scanid;

import android.view.View;
import android.widget.ImageView;
import com.amazon.rabbit.activityhub.faq.adapter.FAQListAdapter;
import com.amazon.rabbit.activityhub.keyfactors.gateway.KeyFactorDetailDefinition;
import com.amazon.rabbit.android.accessinformation.api.guardrail.modal.listener.AccessGuardrailRDSModalButtonsClickListener;
import com.amazon.rabbit.android.questionverification.presentation.optionalquestions.OptionalQuestionView;
import com.amazon.rds.modal.RDSModal;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes14.dex */
public final /* synthetic */ class ScanIdView$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ScanIdView$$ExternalSyntheticLambda2(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ScanIdView.lambda$3$0((ScanIdView) this.f$0, (ImageView) this.f$1, view);
                break;
            case 1:
                FAQListAdapter.buildStandingsKeyFactorDetailsForType$lambda$0((FAQListAdapter) this.f$0, (KeyFactorDetailDefinition) this.f$1, view);
                break;
            case 2:
                ((AccessGuardrailRDSModalButtonsClickListener) this.f$0).onSecondaryButtonClick((RDSModal) this.f$1);
                break;
            default:
                OptionalQuestionView.updateChoices$lambda$0$3((OptionalQuestionView) this.f$0, (List) this.f$1, view);
                break;
        }
    }
}
