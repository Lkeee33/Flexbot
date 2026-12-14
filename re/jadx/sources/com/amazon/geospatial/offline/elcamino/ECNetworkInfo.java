package com.amazon.geospatial.offline.elcamino;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.wifi.WifiManager;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import androidx.annotation.RequiresPermission;
import com.amazon.geo.client.navigation.NetworkInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ECNetworkInfo.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0013\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0015\u001a\u00020\u0016H\u0017J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0018\u001a\u00020\rH\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/amazon/geospatial/offline/elcamino/ECNetworkInfo;", "Lcom/amazon/geo/client/navigation/NetworkInfo;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mWifiManager", "Landroid/net/wifi/WifiManager;", "getMWifiManager$GeospatialAndroidSDK_ProdRelease", "()Landroid/net/wifi/WifiManager;", "setMWifiManager$GeospatialAndroidSDK_ProdRelease", "(Landroid/net/wifi/WifiManager;)V", "mSignalStrengthLevel", "", "getMSignalStrengthLevel$GeospatialAndroidSDK_ProdRelease", "()I", "setMSignalStrengthLevel$GeospatialAndroidSDK_ProdRelease", "(I)V", "phoneState", "com/amazon/geospatial/offline/elcamino/ECNetworkInfo$phoneState$1", "Lcom/amazon/geospatial/offline/elcamino/ECNetworkInfo$phoneState$1;", "isConnectedToWifi", "", "isSignalStrengthAvailable", "signalStrength", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ECNetworkInfo extends NetworkInfo {
    private int mSignalStrengthLevel;
    private WifiManager mWifiManager;
    private final ECNetworkInfo$phoneState$1 phoneState;

    /* JADX WARN: Type inference failed for: r2v4, types: [com.amazon.geospatial.offline.elcamino.ECNetworkInfo$phoneState$1] */
    public ECNetworkInfo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("wifi");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        this.mWifiManager = (WifiManager) systemService;
        this.mSignalStrengthLevel = -1;
        this.phoneState = new PhoneStateListener() { // from class: com.amazon.geospatial.offline.elcamino.ECNetworkInfo$phoneState$1
            @Override // android.telephony.PhoneStateListener
            @TargetApi(23)
            public void onSignalStrengthsChanged(SignalStrength signalStrength) {
                Intrinsics.checkNotNullParameter(signalStrength, "signalStrength");
                this.this$0.setMSignalStrengthLevel$GeospatialAndroidSDK_ProdRelease(signalStrength.getLevel());
            }
        };
    }

    /* JADX INFO: renamed from: getMSignalStrengthLevel$GeospatialAndroidSDK_ProdRelease, reason: from getter */
    public final int getMSignalStrengthLevel() {
        return this.mSignalStrengthLevel;
    }

    /* JADX INFO: renamed from: getMWifiManager$GeospatialAndroidSDK_ProdRelease, reason: from getter */
    public final WifiManager getMWifiManager() {
        return this.mWifiManager;
    }

    @Override // com.amazon.geo.client.navigation.NetworkInfo
    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    public boolean isConnectedToWifi() {
        return this.mWifiManager.getWifiState() == 3;
    }

    @Override // com.amazon.geo.client.navigation.NetworkInfo
    public boolean isSignalStrengthAvailable() {
        return true;
    }

    public final void setMSignalStrengthLevel$GeospatialAndroidSDK_ProdRelease(int i2) {
        this.mSignalStrengthLevel = i2;
    }

    public final void setMWifiManager$GeospatialAndroidSDK_ProdRelease(WifiManager wifiManager) {
        Intrinsics.checkNotNullParameter(wifiManager, "<set-?>");
        this.mWifiManager = wifiManager;
    }

    @Override // com.amazon.geo.client.navigation.NetworkInfo
    public int signalStrength() {
        return this.mSignalStrengthLevel;
    }
}
