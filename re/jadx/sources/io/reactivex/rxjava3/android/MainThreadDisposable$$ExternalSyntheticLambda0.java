package io.reactivex.rxjava3.android;

import com.amazon.rabbit.android.presentation.itinerary.injection.RouteInjectionCardViewModel;
import com.withpersona.sdk2.inquiry.steps.ui.components.helpbottomsheet.HelpBottomSheetController;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MainThreadDisposable$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MainThreadDisposable$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((MainThreadDisposable) obj).onDispose();
                break;
            case 1:
                ((RouteInjectionCardViewModel) obj).onGotItClicked();
                break;
            default:
                HelpBottomSheetController.show$lambda$19((HelpBottomSheetController) obj);
                break;
        }
    }
}
