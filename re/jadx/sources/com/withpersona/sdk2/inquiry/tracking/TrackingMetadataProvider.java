package com.withpersona.sdk2.inquiry.tracking;

import android.app.ActivityManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import android.telephony.TelephonyManager;
import androidx.autofill.HintConstants;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.amazon.geo.client.navigation.OfflineRegionConstants;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentMetrics;
import com.withpersona.sdk2.inquiry.BuildConfig;
import com.withpersona.sdk2.inquiry.device.EmulatorDeviceUtilsKt;
import com.withpersona.sdk2.inquiry.tracking.model.TrackingMetadata;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.TimeZone;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/TrackingMetadataProvider;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TrackingMetadataProvider {
    public final String appNamespace;
    public final String appVersion;
    public final Context context;
    public final String deviceModel;
    public volatile LinkedHashMap featureFlags;
    public final boolean isSimulator;

    @Inject
    public TrackingMetadataProvider(Context context) {
        Object objM21538constructorimpl;
        context.getClass();
        this.context = context;
        try {
            Result.Companion companion = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        this.appVersion = (String) (Result.m21544isFailureimpl(objM21538constructorimpl) ? null : objM21538constructorimpl);
        String packageName = this.context.getPackageName();
        packageName.getClass();
        this.appNamespace = packageName;
        this.deviceModel = Exif$$ExternalSyntheticOutline0.m(Build.MANUFACTURER, " ", Build.MODEL);
        this.isSimulator = EmulatorDeviceUtilsKt.isDeviceEmulator();
    }

    public final TrackingMetadata collect() {
        Object objM21538constructorimpl;
        Object objM21538constructorimpl2;
        Object objM21538constructorimpl3;
        Object objM21538constructorimpl4;
        Object objM21538constructorimpl5;
        Object objM21538constructorimpl6;
        Object objM21538constructorimpl7;
        Object objM21538constructorimpl8;
        Object objM21538constructorimpl9;
        Object objM21538constructorimpl10;
        int intProperty;
        String str;
        String str2 = this.appVersion;
        String str3 = this.appNamespace;
        String str4 = this.deviceModel;
        Boolean boolValueOf = Boolean.valueOf(this.isSimulator);
        String str5 = Build.VERSION.RELEASE;
        try {
            Result.Companion companion = Result.Companion;
            String str6 = "unknown";
            Object systemService = this.context.getSystemService(LicensePlateEnrollmentMetrics.DESCRIPTION_CONNECTIVITY);
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager == null) {
                str6 = null;
            } else {
                Network activeNetwork = connectivityManager.getActiveNetwork();
                if (activeNetwork == null) {
                    str6 = OfflineRegionConstants.OFFLINEDIR;
                } else {
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                    if (networkCapabilities != null) {
                        if (networkCapabilities.hasTransport(1)) {
                            str6 = "wifi";
                        } else if (networkCapabilities.hasTransport(0)) {
                            str6 = "cellular";
                        }
                    }
                }
            }
            objM21538constructorimpl = Result.m21538constructorimpl(str6);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m21544isFailureimpl(objM21538constructorimpl)) {
            objM21538constructorimpl = null;
        }
        String str7 = (String) objM21538constructorimpl;
        try {
            Object systemService2 = this.context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
            TelephonyManager telephonyManager = systemService2 instanceof TelephonyManager ? (TelephonyManager) systemService2 : null;
            if (telephonyManager != null) {
                int dataNetworkType = telephonyManager.getDataNetworkType();
                if (dataNetworkType != 20) {
                    switch (dataNetworkType) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                            str = "2g";
                            break;
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            str = "3g";
                            break;
                        case 13:
                            str = "4g";
                            break;
                        default:
                            str = null;
                            break;
                    }
                } else {
                    str = "5g";
                }
            } else {
                str = null;
            }
            objM21538constructorimpl2 = Result.m21538constructorimpl(str);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            objM21538constructorimpl2 = Result.m21538constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m21544isFailureimpl(objM21538constructorimpl2)) {
            objM21538constructorimpl2 = null;
        }
        String str8 = (String) objM21538constructorimpl2;
        try {
            String str9 = "fair";
            Object systemService3 = this.context.getSystemService("power");
            PowerManager powerManager = systemService3 instanceof PowerManager ? (PowerManager) systemService3 : null;
            if (powerManager != null) {
                switch (powerManager.getCurrentThermalStatus()) {
                    case 0:
                        str9 = "nominal";
                        break;
                    case 1:
                    case 2:
                        break;
                    case 3:
                        str9 = "serious";
                        break;
                    case 4:
                    case 5:
                    case 6:
                        str9 = "critical";
                        break;
                    default:
                        str9 = null;
                        break;
                }
            } else {
                str9 = null;
            }
            objM21538constructorimpl3 = Result.m21538constructorimpl(str9);
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.Companion;
            objM21538constructorimpl3 = Result.m21538constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m21544isFailureimpl(objM21538constructorimpl3)) {
            objM21538constructorimpl3 = null;
        }
        String str10 = (String) objM21538constructorimpl3;
        try {
            Object systemService4 = this.context.getSystemService("activity");
            systemService4.getClass();
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) systemService4).getMemoryInfo(memoryInfo);
            try {
                objM21538constructorimpl4 = Result.m21538constructorimpl(Double.valueOf(memoryInfo.availMem / 1048576.0d));
            } catch (Throwable th4) {
                th = th4;
                Result.Companion companion5 = Result.Companion;
                objM21538constructorimpl4 = Result.m21538constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th5) {
            th = th5;
        }
        if (Result.m21544isFailureimpl(objM21538constructorimpl4)) {
            objM21538constructorimpl4 = null;
        }
        Double d2 = (Double) objM21538constructorimpl4;
        try {
            Object systemService5 = this.context.getSystemService("batterymanager");
            BatteryManager batteryManager = systemService5 instanceof BatteryManager ? (BatteryManager) systemService5 : null;
            objM21538constructorimpl5 = Result.m21538constructorimpl((batteryManager != null && (intProperty = batteryManager.getIntProperty(4)) >= 0) ? Double.valueOf(((double) intProperty) / 100.0d) : null);
        } catch (Throwable th6) {
            Result.Companion companion6 = Result.Companion;
            objM21538constructorimpl5 = Result.m21538constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m21544isFailureimpl(objM21538constructorimpl5)) {
            objM21538constructorimpl5 = null;
        }
        Double d3 = (Double) objM21538constructorimpl5;
        try {
            Object systemService6 = this.context.getSystemService("power");
            PowerManager powerManager2 = systemService6 instanceof PowerManager ? (PowerManager) systemService6 : null;
            objM21538constructorimpl6 = Result.m21538constructorimpl(Boolean.valueOf(powerManager2 == null ? false : powerManager2.isPowerSaveMode()));
        } catch (Throwable th7) {
            Result.Companion companion7 = Result.Companion;
            objM21538constructorimpl6 = Result.m21538constructorimpl(ResultKt.createFailure(th7));
        }
        if (Result.m21544isFailureimpl(objM21538constructorimpl6)) {
            objM21538constructorimpl6 = null;
        }
        Boolean bool = (Boolean) objM21538constructorimpl6;
        Runtime runtime = Runtime.getRuntime();
        Long lValueOf = runtime == null ? null : Long.valueOf((runtime.totalMemory() - runtime.freeMemory()) / ((long) 1048576));
        try {
            Object systemService7 = this.context.getSystemService("batterymanager");
            BatteryManager batteryManager2 = systemService7 instanceof BatteryManager ? (BatteryManager) systemService7 : null;
            objM21538constructorimpl7 = Result.m21538constructorimpl(batteryManager2 == null ? null : Boolean.valueOf(batteryManager2.isCharging()));
        } catch (Throwable th8) {
            Result.Companion companion8 = Result.Companion;
            objM21538constructorimpl7 = Result.m21538constructorimpl(ResultKt.createFailure(th8));
        }
        if (Result.m21544isFailureimpl(objM21538constructorimpl7)) {
            objM21538constructorimpl7 = null;
        }
        Boolean bool2 = (Boolean) objM21538constructorimpl7;
        try {
            objM21538constructorimpl8 = Result.m21538constructorimpl(Boolean.valueOf(!ProcessLifecycleOwner.INSTANCE.get().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)));
        } catch (Throwable th9) {
            Result.Companion companion9 = Result.Companion;
            objM21538constructorimpl8 = Result.m21538constructorimpl(ResultKt.createFailure(th9));
        }
        if (Result.m21544isFailureimpl(objM21538constructorimpl8)) {
            objM21538constructorimpl8 = null;
        }
        Boolean bool3 = (Boolean) objM21538constructorimpl8;
        try {
            objM21538constructorimpl9 = Result.m21538constructorimpl(Locale.getDefault().toString());
        } catch (Throwable th10) {
            Result.Companion companion10 = Result.Companion;
            objM21538constructorimpl9 = Result.m21538constructorimpl(ResultKt.createFailure(th10));
        }
        if (Result.m21544isFailureimpl(objM21538constructorimpl9)) {
            objM21538constructorimpl9 = null;
        }
        String str11 = (String) objM21538constructorimpl9;
        try {
            objM21538constructorimpl10 = Result.m21538constructorimpl(TimeZone.getDefault().getID());
        } catch (Throwable th11) {
            Result.Companion companion11 = Result.Companion;
            objM21538constructorimpl10 = Result.m21538constructorimpl(ResultKt.createFailure(th11));
        }
        return new TrackingMetadata("persona-android", BuildConfig.INQUIRY_SDK_VERSION, str2, str3, str4, boolValueOf, str5, str7, str8, str10, d2, d3, bool, lValueOf, bool2, bool3, str11, (String) (Result.m21544isFailureimpl(objM21538constructorimpl10) ? null : objM21538constructorimpl10), this.featureFlags);
    }
}
