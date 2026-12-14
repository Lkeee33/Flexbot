package com.google.android.play.core.review.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.scandit.djinni.Outcome$$ExternalSyntheticLambda6;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.lang3.StringUtils$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes12.dex */
public final class zza {
    private static final Map zza;
    private static final Map zzb;

    static {
        HashMap map = new HashMap();
        zza = map;
        HashMap map2 = new HashMap();
        zzb = map2;
        Integer numM = Outcome$$ExternalSyntheticLambda6.m(-2, -1, "The Play Store app is either not installed or not the official version.", "Call first requestReviewFlow to get the ReviewInfo.", map);
        map.put(-100, "Retry with an exponential backoff. Consider filing a bug if fails consistently.");
        map2.put(-1, "PLAY_STORE_NOT_FOUND");
        map2.put(numM, "INVALID_REQUEST");
        map2.put(-100, "INTERNAL_ERROR");
    }

    public static String zza(int i2) {
        Map map = zza;
        Integer numValueOf = Integer.valueOf(i2);
        return !map.containsKey(numValueOf) ? "" : StringUtils$$ExternalSyntheticLambda0.m((String) map.get(numValueOf), " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#", (String) zzb.get(numValueOf), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
