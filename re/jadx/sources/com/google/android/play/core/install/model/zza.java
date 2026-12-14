package com.google.android.play.core.install.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.scandit.djinni.Outcome$$ExternalSyntheticLambda6;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.lang3.StringUtils$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: com.google.android.play:app-update@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zza {
    private static final Map zza;
    private static final Map zzb;

    static {
        HashMap map = new HashMap();
        zza = map;
        HashMap map2 = new HashMap();
        zzb = map2;
        Integer numM = Outcome$$ExternalSyntheticLambda6.m(-3, -2, "An unknown error occurred.", "The API is not available on this device.", map);
        Integer numM2 = Outcome$$ExternalSyntheticLambda6.m(-5, -4, "The request that was sent by the app is malformed.", "The install is unavailable to this user or device.", map);
        Integer numM3 = Outcome$$ExternalSyntheticLambda6.m(-7, -6, "The download/install is not allowed, due to the current device state (e.g. low battery, low disk space, ...).", "The install/update has not been (fully) downloaded yet.", map);
        Integer numM4 = Outcome$$ExternalSyntheticLambda6.m(-9, -8, "The install is already in progress and there is no UI flow to resume.", "The Play Store app is either not installed or not the official version.", map);
        Integer numM5 = Outcome$$ExternalSyntheticLambda6.m(-100, -10, "The app is not owned by any user on this device. An app is \"owned\" if it has been acquired from Play.", "An internal error happened in the Play Store.", map);
        map2.put(-2, "ERROR_UNKNOWN");
        map2.put(numM, "ERROR_API_NOT_AVAILABLE");
        map2.put(-4, "ERROR_INVALID_REQUEST");
        map2.put(numM2, "ERROR_INSTALL_UNAVAILABLE");
        map2.put(-6, "ERROR_INSTALL_NOT_ALLOWED");
        map2.put(numM3, "ERROR_DOWNLOAD_NOT_PRESENT");
        map2.put(-8, "ERROR_INSTALL_IN_PROGRESS");
        map2.put(numM5, "ERROR_INTERNAL_ERROR");
        map2.put(numM4, "ERROR_PLAY_STORE_NOT_FOUND");
        map2.put(-10, "ERROR_APP_NOT_OWNED");
        map2.put(numM5, "ERROR_INTERNAL_ERROR");
    }

    public static String zza(int i2) {
        Map map = zza;
        Integer numValueOf = Integer.valueOf(i2);
        if (!map.containsKey(numValueOf)) {
            return "";
        }
        Map map2 = zzb;
        return !map2.containsKey(numValueOf) ? "" : StringUtils$$ExternalSyntheticLambda0.m((String) map.get(numValueOf), " (https://developer.android.com/reference/com/google/android/play/core/install/model/InstallErrorCode#", (String) map2.get(numValueOf), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
