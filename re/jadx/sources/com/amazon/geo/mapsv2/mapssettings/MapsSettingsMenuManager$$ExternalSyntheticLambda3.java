package com.amazon.geo.mapsv2.mapssettings;

import android.content.Context;
import android.view.View;
import com.amazon.deposits.model.DepositItem;
import com.amazon.rabbit.android.presentation.bottledeposit.collectdeposititem.CollectDepositItemView;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.learningPortalArticleDisplay.LearningPortalArticleDisplayView;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.learningPortalArticleDisplay.LearningPortalArticleDisplayViewState;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MapsSettingsMenuManager$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ MapsSettingsMenuManager$$ExternalSyntheticLambda3(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                MapsSettingsMenuManager._init_$lambda$1((MapsSettingsMenuManager) this.f$0, (Context) this.f$1, view);
                break;
            case 1:
                CollectDepositItemView.createDepositAdapterView$lambda$0$2((CollectDepositItemView) this.f$0, (DepositItem) this.f$1, view);
                break;
            default:
                LearningPortalArticleDisplayView.setUpFeedbackRatingButtons$lambda$1((LearningPortalArticleDisplayView) this.f$0, (LearningPortalArticleDisplayViewState) this.f$1, view);
                break;
        }
    }
}
