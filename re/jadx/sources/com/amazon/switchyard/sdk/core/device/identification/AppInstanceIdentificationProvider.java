package com.amazon.switchyard.sdk.core.device.identification;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.UUID;

/* JADX INFO: loaded from: classes18.dex */
public class AppInstanceIdentificationProvider {
    private static final String FILE_APP_INSTANCE_ID = "app_instance_identification_provider";
    private static final String KEY_APP_INSTANCE_ID = "app_instance_identification_provider.app_instance_id";
    private static final String LOG_TAG = "AppInstanceIdentificationProvider";

    @Nullable
    public static String getAppInstanceId(@NonNull Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(FILE_APP_INSTANCE_ID, 0);
        if (!sharedPreferences.contains(KEY_APP_INSTANCE_ID)) {
            String string = UUID.randomUUID().toString();
            Log.i(LOG_TAG, "Generated new appInstanceId: " + string);
            sharedPreferences.edit().putString(KEY_APP_INSTANCE_ID, string).apply();
        }
        String string2 = sharedPreferences.getString(KEY_APP_INSTANCE_ID, null);
        if (string2 == null) {
            Log.wtf(LOG_TAG, "Retrieved null appInstanceId.");
            return string2;
        }
        Log.i(LOG_TAG, "Retrieved appInstanceId: ".concat(string2));
        return string2;
    }
}
