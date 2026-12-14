package com.kizitonwose.calendar.view;

import com.amazon.visualnav.internal.ui.tripsafety.TripSafetyView;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes16.dex */
public final /* synthetic */ class WeekCalendarView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ WeekCalendarView$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                WeekCalendarView.invalidateViewHolders$lambda$3((WeekCalendarView) obj);
                break;
            case 1:
                ((TripSafetyView) obj).beginPresentAnimation();
                break;
            default:
                ((CarouselLayoutManager) obj).refreshKeylineState();
                break;
        }
    }
}
