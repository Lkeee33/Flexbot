package com.amazon.flex.scheduling.reservations.workschedule.viewholder;

import android.view.View;
import com.amazon.flex.scheduling.offers.offerlist.data.OffersListDataModel;
import com.amazon.rabbit.androidPokedexLibrary.model.alm.LearningObject;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.learningPortalHome.adapter.LearningPortalALMRecyclerViewAdapter;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class StylizedAssignmentViewHolder$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ StylizedAssignmentViewHolder$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                StylizedAssignmentViewHolder.bindData$lambda$0((StylizedAssignmentViewHolder) this.f$0, (OffersListDataModel.StylizedScheduledAssignmentViewModel) this.f$1, view);
                break;
            default:
                LearningPortalALMRecyclerViewAdapter.onBindViewHolder$lambda$3$0((LearningPortalALMRecyclerViewAdapter) this.f$0, (LearningObject) this.f$1, view);
                break;
        }
    }
}
