package com.amazon.visualnav.internal.ui.views;

import androidx.lifecycle.Observer;
import com.amazon.flex.scheduling.offers.utils.OneTimeEvent;
import com.amazon.flex.scheduling.reservations.workschedule.assignmentdetails.AssignmentDetailsFragment;
import com.amazon.location.model.Distance;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class NavigationViewPager$$ExternalSyntheticLambda15 implements Observer {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ NavigationViewPager$$ExternalSyntheticLambda15(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                NavigationViewPager.maneuverDistanceRemainingObserver_delegate$lambda$0$0((NavigationViewPager) obj2, (Distance) obj);
                break;
            default:
                AssignmentDetailsFragment.observeExternalUrlLaunch$lambda$0((AssignmentDetailsFragment) obj2, (OneTimeEvent) obj);
                break;
        }
    }
}
