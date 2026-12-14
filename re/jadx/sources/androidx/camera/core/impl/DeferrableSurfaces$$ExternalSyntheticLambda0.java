package androidx.camera.core.impl;

import com.google.common.util.concurrent.ListenableFuture;
import com.kizitonwose.calendar.view.internal.CalendarLayoutManager;
import com.kizitonwose.calendar.view.internal.weekcalendar.WeekCalendarLayoutManager;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DeferrableSurfaces$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DeferrableSurfaces$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((ListenableFuture) obj).cancel(true);
                break;
            default:
                CalendarLayoutManager.scrollToIndex$lambda$0((WeekCalendarLayoutManager) obj);
                break;
        }
    }
}
