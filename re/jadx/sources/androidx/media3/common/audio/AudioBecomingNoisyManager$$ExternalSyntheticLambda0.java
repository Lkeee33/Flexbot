package androidx.media3.common.audio;

import com.amazon.rabbit.android.presentation.stops.BulkPickupStopArrivalFragment;
import com.kizitonwose.calendar.view.internal.weekcalendar.WeekCalendarAdapter;
import com.scandit.datacapture.core.internal.sdk.ui.overlay.TrackedObjectAdvancedOverlay;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class AudioBecomingNoisyManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ AudioBecomingNoisyManager$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((AudioBecomingNoisyManager) obj).lambda$setEnabled$0();
                break;
            case 1:
                ((BulkPickupStopArrivalFragment) obj).lambda$syncItinerary$2();
                break;
            case 2:
                WeekCalendarAdapter.onAttachedToRecyclerView$lambda$0((WeekCalendarAdapter) obj);
                break;
            default:
                TrackedObjectAdvancedOverlay.TrackedObjectAugmenterHost.b((Function0) obj);
                break;
        }
    }
}
