package androidx.lifecycle;

import com.amazon.rabbit.android.presentation.navigation.NavigationActivity;
import com.amazon.rabbit.android.presentation.stops.coreblelockers.CoreBleDeliveryActivity;
import com.amazon.rabbit.communication.homescreen.dao.DisplayedNewsItemDAO;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class ComputableLiveData$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ComputableLiveData$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ComputableLiveData.refreshRunnable$lambda$0((ComputableLiveData) obj);
                break;
            case 1:
                ((Function0) obj).invoke();
                break;
            case 2:
                ((NavigationActivity) obj).setupToggleView();
                break;
            case 3:
                CoreBleDeliveryActivity.onDestroy$lambda$1((CoreBleDeliveryActivity) obj);
                break;
            default:
                ((DisplayedNewsItemDAO) obj).clearUrgentMessageMark();
                break;
        }
    }
}
