package com.google.android.material.search;

import android.view.View;
import com.amazon.rabbit.android.presentation.followinstructionslistoverlay.FollowInstructionsListOverlayDialog;
import com.amazon.rabbit.android.presentation.wayfinding.WayfindingSelectionFragment;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class SearchView$$ExternalSyntheticLambda10 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SearchView$$ExternalSyntheticLambda10(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                SearchView searchView = (SearchView) obj;
                searchView.editText.setText("");
                searchView.requestFocusAndShowKeyboardIfNeeded();
                break;
            case 1:
                FollowInstructionsListOverlayDialog._init_$lambda$2((FollowInstructionsListOverlayDialog) obj, view);
                break;
            case 2:
                WayfindingSelectionFragment.onViewCreated$lambda$4((WayfindingSelectionFragment) obj, view);
                break;
            default:
                ((RDSModal) obj).dismiss();
                break;
        }
    }
}
