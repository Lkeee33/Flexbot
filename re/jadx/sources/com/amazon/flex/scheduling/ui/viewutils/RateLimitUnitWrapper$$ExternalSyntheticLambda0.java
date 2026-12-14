package com.amazon.flex.scheduling.ui.viewutils;

import androidx.core.util.Consumer;
import androidx.window.layout.adapter.extensions.ExtensionWindowBackendApi0;
import com.amazon.rabbit.android.presentation.home.dsp.DspAvailabilityFlowActivity;
import com.reactnativecommunity.netinfo.NetworkCallbackConnectivityReceiver;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class RateLimitUnitWrapper$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RateLimitUnitWrapper$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                RateLimitUnitWrapper.runDelayed$lambda$0((RateLimitUnitWrapper) obj);
                break;
            case 1:
                ExtensionWindowBackendApi0.registerLayoutChangeCallback$lambda$0((Consumer) obj);
                break;
            case 2:
                ((DspAvailabilityFlowActivity) obj).lambda$completeAvailabilityFlow$1();
                break;
            default:
                NetworkCallbackConnectivityReceiver networkCallbackConnectivityReceiver = (NetworkCallbackConnectivityReceiver) obj;
                networkCallbackConnectivityReceiver.getClass();
                try {
                    networkCallbackConnectivityReceiver.mCapabilities = networkCallbackConnectivityReceiver.mConnectivityManager.getNetworkCapabilities(networkCallbackConnectivityReceiver.mNetwork);
                    networkCallbackConnectivityReceiver.updateAndSend();
                } catch (SecurityException unused) {
                    return;
                }
                break;
        }
    }
}
