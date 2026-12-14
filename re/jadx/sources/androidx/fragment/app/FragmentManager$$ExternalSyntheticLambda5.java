package androidx.fragment.app;

import com.amazon.rabbit.android.presentation.stops.PickupStopArrivalFragment;
import com.amazon.visualnav.internal.ui.views.NavigationBannerDrawerHandler;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class FragmentManager$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ FragmentManager$$ExternalSyntheticLambda5(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((FragmentManager) obj).lambda$cancelBackStackTransition$4();
                break;
            case 1:
                ((PickupStopArrivalFragment) obj).lambda$showShipperPickupContainerDialog$7();
                break;
            default:
                NavigationBannerDrawerHandler.refreshExpandedHeight$lambda$0((NavigationBannerDrawerHandler) obj);
                break;
        }
    }
}
