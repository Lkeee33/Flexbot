package com.amazon.rabbit.android.auth;

import android.content.Intent;
import android.content.SharedPreferences;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.amazon.rabbit.android.log.RLog;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class MAPAuthenticator$3$$ExternalSyntheticOutline0 {
    public static String m(int i2, String str, String str2, String str3) {
        return str + str2 + str3 + i2;
    }

    public static void m(SharedPreferences sharedPreferences, String str, String str2) {
        sharedPreferences.edit().putString(str, str2).apply();
    }

    public static void m(String str, LocalBroadcastManager localBroadcastManager) {
        localBroadcastManager.sendBroadcast(new Intent(str));
    }

    public static void m(String str, Exception exc, String str2) {
        RLog.e(str2, str + exc);
    }
}
