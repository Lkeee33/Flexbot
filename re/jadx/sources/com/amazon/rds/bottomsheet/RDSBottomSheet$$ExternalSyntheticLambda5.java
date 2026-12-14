package com.amazon.rds.bottomsheet;

import android.view.View;
import com.amazon.rabbit.activityhub.achievements.listpage.AchievementListAdapter;
import com.amazon.rabbit.android.presentation.alcohol.ScanVerifiedDeliveryFragment;
import com.amazon.rabbit.android.presentation.debug.sreconoverrides.AddBulkOverridesFragment;
import com.amazon.rabbit.android.reasonselection.autoreasonselection.AutoReasonSelectionView;
import com.scandit.datacapture.core.internal.module.ui.control.ToggleImageButton;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class RDSBottomSheet$$ExternalSyntheticLambda5 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RDSBottomSheet$$ExternalSyntheticLambda5(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((RDSBottomSheet) obj).navigateBack();
                break;
            case 1:
                AchievementListAdapter.setupSeeAllHyperlink$lambda$0((AchievementListAdapter) obj, view);
                break;
            case 2:
                ((ScanVerifiedDeliveryFragment) obj).lambda$onViewCreated$0(view);
                break;
            case 3:
                AddBulkOverridesFragment.onCreateView$lambda$1((AddBulkOverridesFragment) obj, view);
                break;
            case 4:
                AutoReasonSelectionView.render$lambda$2$0((AutoReasonSelectionView) obj, view);
                break;
            default:
                ToggleImageButton.a((ToggleImageButton) obj, view);
                break;
        }
    }
}
