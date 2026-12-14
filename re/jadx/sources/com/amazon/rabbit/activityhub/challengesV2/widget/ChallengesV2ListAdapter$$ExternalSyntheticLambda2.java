package com.amazon.rabbit.activityhub.challengesV2.widget;

import android.view.View;
import com.amazon.rabbit.android.presentation.delivery.DeliveryRecipientsFragment;
import com.amazon.rabbit.android.presentation.reviewitems.rejectitems.ReturnReasonSelectionListAdapter;
import com.amazon.rabbit.android.questionverification.presentation.ImageViewPagerAdapter;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class ChallengesV2ListAdapter$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ChallengesV2ListAdapter$$ExternalSyntheticLambda2(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ChallengesV2ListAdapter.renderHistoryChallenge$lambda$3((ChallengesV2ListAdapter) this.f$0, (ChallengesV2ItemViewState.HistoryViewState) this.f$1, view);
                break;
            case 1:
                ((DeliveryRecipientsFragment) this.f$0).lambda$showAttendedPodDialog$3((RDSModal) this.f$1, view);
                break;
            case 2:
                ReturnReasonSelectionListAdapter.ReturnReasonSelectionViewHolder._init_$lambda$0((ReturnReasonSelectionListAdapter) this.f$0, (ReturnReasonSelectionListAdapter.ReturnReasonSelectionViewHolder) this.f$1, view);
                break;
            default:
                ImageViewPagerAdapter.instantiateItem$lambda$0((ImageViewPagerAdapter) this.f$0, (String) this.f$1, view);
                break;
        }
    }
}
