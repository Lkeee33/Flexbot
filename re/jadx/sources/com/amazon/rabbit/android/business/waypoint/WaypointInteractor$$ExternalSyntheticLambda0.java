package com.amazon.rabbit.android.business.waypoint;

import com.amazon.rabbit.android.presentation.home.ScheduledDriverHomeScreenFragment;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes28.dex */
public final /* synthetic */ class WaypointInteractor$$ExternalSyntheticLambda0 implements Callable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ WaypointInteractor$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                return WaypointInteractor.getWaypoint$lambda$0((WaypointInteractor) obj);
            default:
                return ScheduledDriverHomeScreenFragment.executePostCheckInV2Flow$lambda$0((ScheduledDriverHomeScreenFragment) obj);
        }
    }
}
