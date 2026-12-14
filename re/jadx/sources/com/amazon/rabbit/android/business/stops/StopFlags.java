package com.amazon.rabbit.android.business.stops;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import java.util.Set;

/* JADX INFO: loaded from: classes28.dex */
public final class StopFlags {
    private static final String AUTO_ASSIGN_WAITING_FOR_ROUTE_ASSIGN = "rabbit_auto_assign_waiting_for_route_assign";
    private static final String PENDING_STOP_ID_KEY = "rabbit_pending_stop_id";
    private static final String PENDING_TR_IDS_KEY = "rabbit_pending_tr_ids";
    private static final String STOP_FLAGS_SHARED_PREFS_FILE = "rabbit_stop_flags_shared_prefs";

    private StopFlags() {
    }

    public static Boolean getAutoAssignWaitingForRouteAssign(@NonNull Context context) {
        return Boolean.valueOf(getSharedPreferences(context).getBoolean(AUTO_ASSIGN_WAITING_FOR_ROUTE_ASSIGN, false));
    }

    public static String getPendingStopId(@NonNull Context context) {
        return getSharedPreferences(context).getString(PENDING_STOP_ID_KEY, null);
    }

    public static Set<String> getPendingTrIds(@NonNull Context context) {
        return getSharedPreferences(context).getStringSet(PENDING_TR_IDS_KEY, null);
    }

    private static SharedPreferences getSharedPreferences(@NonNull Context context) {
        return context.getSharedPreferences(STOP_FLAGS_SHARED_PREFS_FILE, 0);
    }

    public static void setAutoAssignWaitingForRouteAssign(@NonNull Context context, Boolean bool) {
        SharedPreferences.Editor editorEdit = getSharedPreferences(context).edit();
        editorEdit.putBoolean(AUTO_ASSIGN_WAITING_FOR_ROUTE_ASSIGN, bool.booleanValue());
        editorEdit.apply();
    }

    public static void setPending(@NonNull Context context, String str, Set<String> set) {
        SharedPreferences.Editor editorEdit = getSharedPreferences(context).edit();
        editorEdit.putString(PENDING_STOP_ID_KEY, str);
        editorEdit.putStringSet(PENDING_TR_IDS_KEY, set);
        editorEdit.apply();
    }
}
