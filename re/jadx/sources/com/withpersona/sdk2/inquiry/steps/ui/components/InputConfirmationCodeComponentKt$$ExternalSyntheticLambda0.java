package com.withpersona.sdk2.inquiry.steps.ui.components;

import android.view.View;
import android.widget.EditText;
import com.amazon.rabbit.platform.authentication.ui.brics.challengeverification.ChallengeVerificationView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class InputConfirmationCodeComponentKt$$ExternalSyntheticLambda0 implements View.OnFocusChangeListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ View f$0;

    public /* synthetic */ InputConfirmationCodeComponentKt$$ExternalSyntheticLambda0(View view, int i2) {
        this.$r8$classId = i2;
        this.f$0 = view;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z2) {
        int i2 = this.$r8$classId;
        View view2 = this.f$0;
        switch (i2) {
            case 0:
                InputConfirmationCodeComponentKt.setupFocusChangeListener$lambda$8((EditText) view2, view, z2);
                break;
            default:
                ((ChallengeVerificationView) view2).handleInputFocusChangeEvent(z2);
                break;
        }
    }
}
