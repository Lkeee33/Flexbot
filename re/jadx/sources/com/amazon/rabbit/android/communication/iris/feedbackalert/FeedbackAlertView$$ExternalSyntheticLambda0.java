package com.amazon.rabbit.android.communication.iris.feedbackalert;

import android.view.View;
import com.amazon.rabbit.android.presentation.unabletodeliver.UnableToDeliverReasonSelectionActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class FeedbackAlertView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ View f$0;

    public /* synthetic */ FeedbackAlertView$$ExternalSyntheticLambda0(View view, int i2) {
        this.$r8$classId = i2;
        this.f$0 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        View view = this.f$0;
        switch (i2) {
            case 0:
                FeedbackAlertView.render$lambda$0((FeedbackAlertView) view);
                break;
            default:
                UnableToDeliverReasonSelectionActivity.disableToolbarTitleAllCaps$lambda$0(view);
                break;
        }
    }
}
