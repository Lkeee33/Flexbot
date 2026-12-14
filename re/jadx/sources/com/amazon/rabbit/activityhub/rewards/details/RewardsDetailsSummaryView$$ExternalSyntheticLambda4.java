package com.amazon.rabbit.activityhub.rewards.details;

import android.app.AlertDialog;
import android.view.View;
import com.amazon.rabbit.android.business.businesshours.photoreview.BusinessHoursPhotoReviewView;
import com.amazon.rabbit.android.communication.iris.media.previewmedia.PreviewMediaAnnotationDialog;
import com.amazon.rabbit.android.presentation.instant.offers.IOHomeScreenFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class RewardsDetailsSummaryView$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RewardsDetailsSummaryView$$ExternalSyntheticLambda4(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((AlertDialog) obj).dismiss();
                break;
            case 1:
                BusinessHoursPhotoReviewView._init_$lambda$1((BusinessHoursPhotoReviewView) obj, view);
                break;
            case 2:
                PreviewMediaAnnotationDialog.setupMenuButtons$lambda$2((PreviewMediaAnnotationDialog) obj, view);
                break;
            default:
                ((IOHomeScreenFragment) obj).lambda$onViewCreated$1(view);
                break;
        }
    }
}
