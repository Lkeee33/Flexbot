package com.amazon.rabbit.android.presentation.home;

import com.amazon.rabbit.doorstepservices.business.exchange.update.UpdateItemQuestionsInteractor;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class ScheduledDriverHomeScreenActivity$$ExternalSyntheticLambda1 implements Callable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ScheduledDriverHomeScreenActivity$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                return ScheduledDriverHomeScreenActivity.onCreateOptionsMenu$lambda$0((ScheduledDriverHomeScreenActivity) obj);
            default:
                return UpdateItemQuestionsInteractor.onAttach$lambda$0((UpdateItemQuestionsInteractor) obj);
        }
    }
}
