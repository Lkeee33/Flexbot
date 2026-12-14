package com.google.androidbrowserhelper.trusted;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.core.app.ActivityCompat;

/* JADX INFO: loaded from: classes12.dex */
public class NotificationPermissionRequestActivity extends Activity {
    private static final String EXTRA_MESSENGER = "messenger";
    private static final String EXTRA_NOTIFICATION_CHANNEL_NAME = "notificationChannelName";
    static final String KEY_PERMISSION_STATUS = "permissionStatus";
    private static final String PERMISSION_POST_NOTIFICATIONS = "android.permission.POST_NOTIFICATIONS";
    private static final String TAG = "Notifications";
    private static final int VERSION_T = 33;
    public String mChannelName;
    public Messenger mMessenger;

    public static PendingIntent createPermissionRequestPendingIntent(Context context, String str) {
        Intent intent = new Intent(context.getApplicationContext(), (Class<?>) NotificationPermissionRequestActivity.class);
        intent.putExtra(EXTRA_NOTIFICATION_CHANNEL_NAME, str);
        return PendingIntent.getActivity(context.getApplicationContext(), 0, intent, GroupFlagsKt.HasAuxSlotFlag);
    }

    private static void sendPermissionMessage(Messenger messenger, boolean z2) {
        Bundle bundle = new Bundle();
        bundle.putInt(KEY_PERMISSION_STATUS, !z2 ? 1 : 0);
        Message messageObtain = Message.obtain();
        messageObtain.setData(bundle);
        try {
            messenger.send(messageObtain);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mChannelName = getIntent().getStringExtra(EXTRA_NOTIFICATION_CHANNEL_NAME);
        Messenger messenger = (Messenger) getIntent().getParcelableExtra(EXTRA_MESSENGER);
        this.mMessenger = messenger;
        if (this.mChannelName == null || messenger == null) {
            Log.w(TAG, "Finishing because no channel name or messenger for returning the result was provided.");
            finish();
        } else {
            if (getApplicationContext().getApplicationInfo().targetSdkVersion < 33) {
                NotificationUtils.createNotificationChannel(this, this.mChannelName);
            }
            ActivityCompat.requestPermissions(this, new String[]{PERMISSION_POST_NOTIFICATIONS}, 0);
        }
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        boolean zAreNotificationsEnabled = false;
        for (int i3 = 0; i3 < strArr.length; i3++) {
            if (strArr[i3].equals(PERMISSION_POST_NOTIFICATIONS)) {
                PrefUtils.setHasRequestedNotificationPermission(this);
                if (iArr[i3] != 0) {
                    break;
                }
                zAreNotificationsEnabled = true;
                break;
            }
        }
        if (!zAreNotificationsEnabled) {
            zAreNotificationsEnabled = NotificationUtils.areNotificationsEnabled(this, this.mChannelName);
        }
        sendPermissionMessage(this.mMessenger, zAreNotificationsEnabled);
        finish();
    }
}
