package com.amazon.maps.engagement.widget;

import android.view.View;
import com.amazon.flex.rabbit.sentinel.statemachine.states.selfieReview.bric.SelfieReviewView;
import com.amazon.rabbit.android.communication.brics.selectconversations.SelectConversationsView;
import com.amazon.rabbit.android.keyforbusiness.lockbox.closeconfirmation.LockboxCloseConfirmationView;
import com.amazon.rabbit.android.questionverification.presentation.textquestions.TextQuestionView;
import com.amazon.rabbit.pickup.nodemetadatasowinfo.NodeMetadataSoWInfoView;
import com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.t0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class PreviewMediaDialog$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ PreviewMediaDialog$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((PreviewMediaDialog) obj).dismiss();
                break;
            case 1:
                SelfieReviewView._init_$lambda$0((SelfieReviewView) obj, view);
                break;
            case 2:
                SelectConversationsView.getActionItems$lambda$1((SelectConversationsView) obj, view);
                break;
            case 3:
                LockboxCloseConfirmationView.lambda$0$0((LockboxCloseConfirmationView) obj, view);
                break;
            case 4:
                TextQuestionView._init_$lambda$0((TextQuestionView) obj, view);
                break;
            case 5:
                NodeMetadataSoWInfoView._init_$lambda$0((NodeMetadataSoWInfoView) obj, view);
                break;
            default:
                t0.a((t0) obj, view);
                break;
        }
    }
}
