package com.google.firebase.installations;

import com.amazon.flex.rabbit.sentinel.autoSelfieBRIC.AutoSelfieView;
import com.amazon.rabbit.android.presentation.navigation.NavigationActivity;
import com.amazon.rabbit.android.webview.bric.RabbitWebViewView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes14.dex */
public final /* synthetic */ class FirebaseInstallations$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ FirebaseInstallations$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((FirebaseInstallations) obj).doRegistrationOrRefresh();
                break;
            case 1:
                AutoSelfieView.render$lambda$0((AutoSelfieView) obj);
                break;
            case 2:
                ((NavigationActivity) obj).launchEndBlockDriverSupport();
                break;
            default:
                ((RabbitWebViewView) obj).fireReadyTimeout();
                break;
        }
    }
}
