package com.amazon.rabbit.android.presentation.biometrics;

import android.view.View;
import com.amazon.rabbit.android.presentation.core.RabbitDrawerManager;
import com.amazon.rabbit.android.presentation.geofence.GeocodeCorrectionFragment;
import com.amazon.rabbit.android.presentation.stops.LockerStopArrivalFragment;
import com.amazon.rabbit.communication.homescreen.brics.newsfeed.m2.NewsFeedItemViewHolder;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class TakeSelfieView$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ TakeSelfieView$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                TakeSelfieView._init_$lambda$4((TakeSelfieView) obj, view);
                break;
            case 1:
                RabbitDrawerManager.setupLogWtf$lambda$0$0((RabbitDrawerManager) obj, view);
                break;
            case 2:
                GeocodeCorrectionFragment.onCreateView$lambda$0((GeocodeCorrectionFragment) obj, view);
                break;
            case 3:
                ((LockerStopArrivalFragment) obj).lambda$onCreateView$0(view);
                break;
            default:
                ((NewsFeedItemViewHolder) obj).toggleMessageText();
                break;
        }
    }
}
