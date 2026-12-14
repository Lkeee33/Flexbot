package com.amazon.rabbit.android.business.weblabs;

import androidx.lifecycle.Observer;
import com.amazon.rabbit.android.presentation.workschedule.WorkScheduleActivity;
import com.amazon.rabbit.android.presentation.workschedule.presentation.WorkScheduleViewState;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes28.dex */
public final /* synthetic */ class RabbitWeblabClientImpl$$ExternalSyntheticLambda0 implements Observer {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RabbitWeblabClientImpl$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                RabbitWeblabClientImpl.mCountryObserver$lambda$0((RabbitWeblabClientImpl) obj2, (String) obj);
                break;
            default:
                ((WorkScheduleActivity) obj2).lambda$setupViewModelAndObservers$0((WorkScheduleViewState) obj);
                break;
        }
    }
}
