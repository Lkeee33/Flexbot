package com.google.firebase.messaging;

import a.C0742g$$ExternalSyntheticOutline0;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.MissingFormatArgumentException;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes14.dex */
public final class NotificationParams {
    private static final int COLOR_TRANSPARENT_IN_HEX = -16777216;
    private static final int EMPTY_JSON_ARRAY_LENGTH = 1;
    private static final String TAG = "NotificationParams";
    private static final int VISIBILITY_MAX = 1;
    private static final int VISIBILITY_MIN = -1;

    @NonNull
    public final Bundle data;

    public NotificationParams(@NonNull Bundle bundle) {
        this.data = new Bundle(bundle);
    }

    private static int getLightColor(String str) {
        int color = Color.parseColor(str);
        if (color != -16777216) {
            return color;
        }
        throw new IllegalArgumentException("Transparent color is invalid");
    }

    private static boolean isAnalyticsKey(String str) {
        return str.startsWith("google.c.a.") || str.equals("from");
    }

    public static boolean isNotification(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString(keyWithOldPrefix("gcm.n.e")));
    }

    private static boolean isReservedKey(String str) {
        return str.startsWith(Constants.MessagePayloadKeys.RESERVED_CLIENT_LIB_PREFIX) || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.");
    }

    private static String keyWithOldPrefix(String str) {
        return !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
    }

    private static String userFriendlyKey(String str) {
        return str.startsWith("gcm.n.") ? str.substring(6) : str;
    }

    public final boolean getBoolean(String str) {
        String string = getString(str);
        return "1".equals(string) || Boolean.parseBoolean(string);
    }

    public final Integer getInteger(String str) {
        String string = getString(str);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(string));
        } catch (NumberFormatException unused) {
            Log.w(TAG, C0742g$$ExternalSyntheticOutline0.m(new StringBuilder("Couldn't parse value of "), userFriendlyKey(str), "(", string, ") into an int"));
            return null;
        }
    }

    @Nullable
    public final JSONArray getJSONArray(String str) {
        String string = getString(str);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return new JSONArray(string);
        } catch (JSONException unused) {
            Log.w(TAG, C0742g$$ExternalSyntheticOutline0.m(new StringBuilder("Malformed JSON for key "), userFriendlyKey(str), ": ", string, ", falling back to default"));
            return null;
        }
    }

    @Nullable
    public final int[] getLightSettings() {
        JSONArray jSONArray = getJSONArray("gcm.n.light_settings");
        if (jSONArray == null) {
            return null;
        }
        int[] iArr = new int[3];
        try {
            if (jSONArray.length() != 3) {
                throw new JSONException("lightSettings don't have all three fields");
            }
            iArr[0] = getLightColor(jSONArray.optString(0));
            iArr[1] = jSONArray.optInt(1);
            iArr[2] = jSONArray.optInt(2);
            return iArr;
        } catch (IllegalArgumentException e2) {
            Log.w(TAG, "LightSettings is invalid: " + jSONArray + ". " + e2.getMessage() + ". Skipping setting LightSettings");
            return null;
        } catch (JSONException unused) {
            Log.w(TAG, "LightSettings is invalid: " + jSONArray + ". Skipping setting LightSettings");
            return null;
        }
    }

    public final Long getLong() {
        String string = getString("gcm.n.event_time");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(string));
        } catch (NumberFormatException unused) {
            Log.w(TAG, C0742g$$ExternalSyntheticOutline0.m(new StringBuilder("Couldn't parse value of "), userFriendlyKey("gcm.n.event_time"), "(", string, ") into a long"));
            return null;
        }
    }

    public final String getPossiblyLocalizedString(Resources resources, String str, String str2) {
        String[] strArr;
        String string = getString(str2);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String string2 = getString(str2.concat("_loc_key"));
        if (TextUtils.isEmpty(string2)) {
            return null;
        }
        int identifier = resources.getIdentifier(string2, "string", str);
        if (identifier == 0) {
            Log.w(TAG, C0742g$$ExternalSyntheticOutline0.m(new StringBuilder(), userFriendlyKey(str2.concat("_loc_key")), " resource not found: ", str2, " Default value will be used."));
            return null;
        }
        JSONArray jSONArray = getJSONArray(str2.concat("_loc_args"));
        if (jSONArray == null) {
            strArr = null;
        } else {
            int length = jSONArray.length();
            strArr = new String[length];
            for (int i2 = 0; i2 < length; i2++) {
                strArr[i2] = jSONArray.optString(i2);
            }
        }
        if (strArr == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, strArr);
        } catch (MissingFormatArgumentException e2) {
            Log.w(TAG, "Missing format argument for " + userFriendlyKey(str2) + ": " + Arrays.toString(strArr) + " Default value will be used.", e2);
            return null;
        }
    }

    public final String getString(String str) {
        Bundle bundle = this.data;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            String strKeyWithOldPrefix = keyWithOldPrefix(str);
            if (bundle.containsKey(strKeyWithOldPrefix)) {
                str = strKeyWithOldPrefix;
            }
        }
        return bundle.getString(str);
    }

    public final Bundle paramsForAnalyticsIntent() {
        Bundle bundle = this.data;
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle.keySet()) {
            if (!isAnalyticsKey(str)) {
                bundle2.remove(str);
            }
        }
        return bundle2;
    }

    public final Bundle paramsWithReservedKeysRemoved() {
        Bundle bundle = this.data;
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle.keySet()) {
            if (isReservedKey(str)) {
                bundle2.remove(str);
            }
        }
        return bundle2;
    }
}
