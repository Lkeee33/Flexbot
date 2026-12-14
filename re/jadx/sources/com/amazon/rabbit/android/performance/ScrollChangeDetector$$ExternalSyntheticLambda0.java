package com.amazon.rabbit.android.performance;

import android.widget.TextView;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.geofence.geofencemap.GeofenceMapRouter;
import com.amazon.rabbit.business.checkininfo.CheckinInfoFragment;
import com.kizitonwose.calendar.view.internal.CalendarLayoutManager;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class ScrollChangeDetector$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ScrollChangeDetector$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ScrollChangeDetector.scrollStopRunnable$lambda$0((ScrollChangeDetector) obj);
                break;
            case 1:
                ((TextView) obj).setSingleLine(false);
                break;
            case 2:
                GeofenceMapRouter.handleCommand$lambda$1((GeofenceMapRouter) obj);
                break;
            case 3:
                CheckinInfoFragment.showPhotoModal$lambda$0$0((MeridianText) obj);
                break;
            default:
                CalendarLayoutManager.scrollToDay$lambda$3$lambda$2((CalendarLayoutManager) obj);
                break;
        }
    }
}
