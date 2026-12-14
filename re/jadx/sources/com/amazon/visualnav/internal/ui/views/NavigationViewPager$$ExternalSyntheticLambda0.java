package com.amazon.visualnav.internal.ui.views;

import androidx.lifecycle.Observer;
import com.amazon.nav.laneguidance.LaneGuidanceUpdateNav;
import com.amazon.rabbit.android.data.config.GatewayConfigManagerImpl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class NavigationViewPager$$ExternalSyntheticLambda0 implements Observer {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ NavigationViewPager$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                NavigationViewPager.laneGuidanceObserver_delegate$lambda$0$0((NavigationViewPager) obj2, (LaneGuidanceUpdateNav) obj);
                break;
            default:
                ((GatewayConfigManagerImpl) obj2).lambda$new$0((String) obj);
                break;
        }
    }
}
