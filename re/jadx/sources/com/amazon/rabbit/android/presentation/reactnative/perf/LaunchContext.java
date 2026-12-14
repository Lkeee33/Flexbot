package com.amazon.rabbit.android.presentation.reactnative.perf;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.telephony.TelephonyManager;
import androidx.autofill.HintConstants;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentMetrics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LaunchContext.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\u000e\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/perf/LaunchContext;", "", "<init>", "()V", "TAG", "", "networkType", "context", "Landroid/content/Context;", "cellularTier", "memoryClassMb", "", "lowMemoryAtLaunch", "", "cpuCores", "appFlavor", "FLAVOR_PROD", "FLAVOR_GAMMA", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LaunchContext {
    public static final int $stable = 0;
    private static final String FLAVOR_GAMMA = "gamma";
    private static final String FLAVOR_PROD = "prod";
    public static final LaunchContext INSTANCE = new LaunchContext();
    private static final String TAG = "PioneerLaunchContext";

    private LaunchContext() {
    }

    @SuppressLint({"MissingPermission"})
    private final String cellularTier(Context context) {
        try {
            Object systemService = context.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            Integer numValueOf = telephonyManager != null ? Integer.valueOf(telephonyManager.getDataNetworkType()) : null;
            if (numValueOf != null && numValueOf.intValue() == 20) {
                return "5g";
            }
            if (numValueOf != null && numValueOf.intValue() == 13) {
                return "lte";
            }
            if (numValueOf == null || numValueOf.intValue() != 3) {
                if (numValueOf == null || numValueOf.intValue() != 8) {
                    if (numValueOf == null || numValueOf.intValue() != 9) {
                        if (numValueOf == null || numValueOf.intValue() != 10) {
                            if (numValueOf == null || numValueOf.intValue() != 15) {
                                if (numValueOf == null || numValueOf.intValue() != 5) {
                                    if (numValueOf == null || numValueOf.intValue() != 6) {
                                        if (numValueOf != null && numValueOf.intValue() == 12) {
                                        }
                                        if (numValueOf != null && numValueOf.intValue() == 1) {
                                            return "2g";
                                        }
                                        if (numValueOf != null && numValueOf.intValue() == 2) {
                                            return "2g";
                                        }
                                        if (numValueOf != null && numValueOf.intValue() == 4) {
                                            return "2g";
                                        }
                                        if (numValueOf != null && numValueOf.intValue() == 7) {
                                            return "2g";
                                        }
                                        return "unknown";
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return "3g";
        } catch (Exception unused) {
            return "unknown";
        }
    }

    public final String appFlavor() {
        return "prod";
    }

    public final long cpuCores() {
        return Runtime.getRuntime().availableProcessors();
    }

    public final boolean lowMemoryAtLaunch(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
            }
            return memoryInfo.lowMemory;
        } catch (Exception unused) {
            return false;
        }
    }

    public final long memoryClassMb(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            return activityManager != null ? activityManager.getMemoryClass() : 0;
        } catch (Exception unused) {
            return 0L;
        }
    }

    public final String networkType(Context context) {
        Network activeNetwork;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService(LicensePlateEnrollmentMetrics.DESCRIPTION_CONNECTIVITY);
            NetworkCapabilities networkCapabilities = null;
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null && (activeNetwork = connectivityManager.getActiveNetwork()) != null) {
                networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            }
            if (networkCapabilities == null) {
                return "none";
            }
            if (networkCapabilities.hasTransport(1)) {
                return "wifi";
            }
            return networkCapabilities.hasTransport(0) ? cellularTier(context) : "unknown";
        } catch (Exception e2) {
            MotionLayout$$ExternalSyntheticOutline0.m("networkType read failed: ", e2.getMessage(), TAG);
            return "unknown";
        }
    }
}
