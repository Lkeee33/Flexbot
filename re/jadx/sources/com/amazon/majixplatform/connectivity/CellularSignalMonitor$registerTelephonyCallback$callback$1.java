package com.amazon.majixplatform.connectivity;

import android.telephony.SignalStrength;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CellularSignalMonitor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/amazon/majixplatform/connectivity/CellularSignalMonitor$registerTelephonyCallback$callback$1", "Landroid/telephony/TelephonyCallback;", "Landroid/telephony/TelephonyCallback$SignalStrengthsListener;", "onSignalStrengthsChanged", "", "signalStrength", "Landroid/telephony/SignalStrength;", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CellularSignalMonitor$registerTelephonyCallback$callback$1 extends TelephonyCallback implements TelephonyCallback.SignalStrengthsListener {
    final /* synthetic */ TelephonyManager $telephonyManager;
    final /* synthetic */ CellularSignalMonitor this$0;

    public CellularSignalMonitor$registerTelephonyCallback$callback$1(CellularSignalMonitor cellularSignalMonitor, TelephonyManager telephonyManager) {
        this.this$0 = cellularSignalMonitor;
        this.$telephonyManager = telephonyManager;
    }

    @Override // android.telephony.TelephonyCallback.SignalStrengthsListener
    public void onSignalStrengthsChanged(SignalStrength signalStrength) {
        Intrinsics.checkNotNullParameter(signalStrength, "signalStrength");
        this.this$0.onSignalStrength(signalStrength, this.$telephonyManager);
    }
}
