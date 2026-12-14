package com.google.androidbrowserhelper.trusted;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes12.dex */
public class NotificationDelegationExtraCommandHandler implements ExtraCommandHandler {
    static final String COMMAND_CHECK_NOTIFICATION_PERMISSION = "checkNotificationPermission";
    private static final String COMMAND_GET_NOTIFICATION_PERMISSION_REQUEST_PENDING_INTENT = "getNotificationPermissionRequestPendingIntent";
    private static final String KEY_NOTIFICATION_CHANNEL_NAME = "notificationChannelName";
    private static final String KEY_NOTIFICATION_PERMISSION_REQUEST_PENDING_INTENT = "notificationPermissionRequestPendingIntent";

    @Override // com.google.androidbrowserhelper.trusted.ExtraCommandHandler
    @NonNull
    public final Bundle handleExtraCommand(DelegationService delegationService, @NonNull String str, @NonNull Bundle bundle) {
        Bundle bundleM = BackStackRecord$$ExternalSyntheticOutline0.m("success", false);
        String string = bundle.getString(KEY_NOTIFICATION_CHANNEL_NAME);
        str.getClass();
        if (str.equals(COMMAND_CHECK_NOTIFICATION_PERMISSION)) {
            if (!TextUtils.isEmpty(string)) {
                int i2 = !NotificationUtils.areNotificationsEnabled(delegationService, string) ? 1 : 0;
                if (i2 == 1 && !PrefUtils.hasRequestedNotificationPermission(delegationService)) {
                    i2 = 2;
                }
                bundleM.putInt("permissionStatus", i2);
                bundleM.putBoolean("success", true);
                return bundleM;
            }
        } else if (str.equals(COMMAND_GET_NOTIFICATION_PERMISSION_REQUEST_PENDING_INTENT) && !TextUtils.isEmpty(string)) {
            bundleM.putParcelable(KEY_NOTIFICATION_PERMISSION_REQUEST_PENDING_INTENT, NotificationPermissionRequestActivity.createPermissionRequestPendingIntent(delegationService, string));
            bundleM.putBoolean("success", true);
            return bundleM;
        }
        return bundleM;
    }
}
