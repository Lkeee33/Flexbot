package com.amazon.rabbit.android.presentation.account;

import android.view.View;
import com.amazon.rabbit.android.presentation.account.loguploadsetting.LogUploadMode;
import com.amazon.rabbit.android.presentation.bottledeposit.collectdeposititem.DepositItemAdapter;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.learningPortalCategoryDisplay.adapter.LearningPortalRecyclerViewAdapter;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.learningPortalCategoryDisplay.model.LearningContentDataModel;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class DspAccountHomeFragment$$ExternalSyntheticLambda6 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ DspAccountHomeFragment$$ExternalSyntheticLambda6(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                DspAccountHomeFragment.onViewCreated$lambda$4((DspAccountHomeFragment) this.f$0, (LogUploadMode) this.f$1, view);
                break;
            case 1:
                DepositItemAdapter.DepositItemViewHolder._init_$lambda$2((DepositItemAdapter) this.f$0, (DepositItemAdapter.DepositItemViewHolder) this.f$1, view);
                break;
            default:
                LearningPortalRecyclerViewAdapter.onBindViewHolder$lambda$0$0((LearningPortalRecyclerViewAdapter) this.f$0, (LearningContentDataModel) this.f$1, view);
                break;
        }
    }
}
