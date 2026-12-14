package com.google.android.play.core.integrity.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.thirdpartylockers.business.hes.HesGatewayImpl;
import com.scandit.djinni.Outcome$$ExternalSyntheticLambda6;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.lang3.StringUtils$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f3270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f3271b;

    static {
        HashMap map = new HashMap();
        f3270a = map;
        HashMap map2 = new HashMap();
        f3271b = map2;
        Integer numM = Outcome$$ExternalSyntheticLambda6.m(-2, -1, "Standard Integrity API is not available.\nStandard Integrity API is not enabled, or the Play Store version might be old.\nRecommended actions:\n1) Make sure to be allowlisted to use Standard Integrity API.\n2) Make sure that Integrity API is enabled in Google Play Console.\n3) Ask the user to update Play Store.\n", "The Play Store app is either not installed or not the official version.\nAsk the user to install an official and recent version of Play Store.\n", map);
        Integer numM2 = Outcome$$ExternalSyntheticLambda6.m(-5, -3, "Network error: unable to obtain integrity details.\nAsk the user to check for a connection.\n", "PackageManager could not find this app.\nSomething is wrong (possibly an attack). Non-actionable.\n", map);
        Integer numM3 = Outcome$$ExternalSyntheticLambda6.m(-7, -6, "Google Play Services is not available or version is too old.\nAsk the user to Install or Update Play Services.\n", "The calling app UID (user id) does not match the one from Package Manager.\nSomething is wrong (possibly an attack). Non-actionable.\n", map);
        Integer numM4 = Outcome$$ExternalSyntheticLambda6.m(-9, -8, "The calling app is making too many requests to the API and hence is throttled.\nRetry with an exponential backoff.\n", "Binding to the service in the Play Store has failed. This can be due to having an old Play Store version installed on the device.\nAsk the user to update Play Store.\n", map);
        Integer numM5 = Outcome$$ExternalSyntheticLambda6.m(-14, -12, "Unknown internal Google server error.\nRetry with an exponential backoff. Consider filing a bug if fails consistently.\n", "The Play Store needs to be updated.\nAsk the user to update the Google Play Store.\n", map);
        Integer numM6 = Outcome$$ExternalSyntheticLambda6.m(-16, -15, "Play Services needs to be updated.\nAsk the user to update Google Play Services.\n", "The provided cloud project number is invalid.\nUse the cloud project number which can be found in Project info in your Google Cloud Console for the cloud project where Play Integrity API is enabled.\n", map);
        Integer numM7 = Outcome$$ExternalSyntheticLambda6.m(-100, -17, "The provided request hash is too long. The request hash length must be less than 500 bytes.\nRetry with a shorter request hash.", "Unknown error processing integrity request.\nRetry with an exponential backoff. Consider filing a bug if fails consistently.\n", map);
        map2.put(-1, "API_NOT_AVAILABLE");
        map2.put(-3, HesGatewayImpl.ERROR_CODE_NETWORK);
        map2.put(numM, "PLAY_STORE_NOT_FOUND");
        map2.put(numM5, "PLAY_STORE_VERSION_OUTDATED");
        map2.put(numM2, "APP_NOT_INSTALLED");
        map2.put(-6, "PLAY_SERVICES_NOT_FOUND");
        map2.put(-15, "PLAY_SERVICES_VERSION_OUTDATED");
        map2.put(numM3, "APP_UID_MISMATCH");
        map2.put(-8, "TOO_MANY_REQUESTS");
        map2.put(numM4, "CANNOT_BIND_TO_SERVICE");
        map2.put(numM6, "CLOUD_PROJECT_NUMBER_IS_INVALID");
        map2.put(-17, "REQUEST_HASH_TOO_LONG");
        map2.put(-12, "GOOGLE_SERVER_UNAVAILABLE");
        map2.put(numM7, "INTERNAL_ERROR");
    }

    public static String a(int i2) {
        Map map = f3270a;
        Integer numValueOf = Integer.valueOf(i2);
        if (!map.containsKey(numValueOf)) {
            return "";
        }
        Map map2 = f3271b;
        return !map2.containsKey(numValueOf) ? "" : StringUtils$$ExternalSyntheticLambda0.m((String) map.get(numValueOf), " (https://developer.android.com/google/play/integrity/reference/com/google/android/play/core/integrity/model/StandardIntegrityErrorCode.html#", (String) map2.get(numValueOf), CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
