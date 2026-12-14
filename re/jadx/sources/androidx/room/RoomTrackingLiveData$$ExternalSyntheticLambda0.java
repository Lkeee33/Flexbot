package androidx.room;

import androidx.core.widget.ContentLoadingProgressBar;
import com.amazon.rabbit.android.presentation.core.BaseActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class RoomTrackingLiveData$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RoomTrackingLiveData$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                RoomTrackingLiveData.refreshRunnable$lambda$0((RoomTrackingLiveData) obj);
                break;
            case 1:
                ((ContentLoadingProgressBar) obj).showOnUiThread();
                break;
            default:
                ((BaseActivity) obj).lambda$startInAppChat$2();
                break;
        }
    }
}
