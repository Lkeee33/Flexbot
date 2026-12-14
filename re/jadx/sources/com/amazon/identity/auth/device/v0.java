package com.amazon.identity.auth.device;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.amazon.identity.auth.device.framework.PendingIntentWrapper;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
@SuppressLint({"MissingPermission"})
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AlarmManager f2870a;

    public v0() {
        this.f2870a = null;
    }

    public v0(Context context) {
        this.f2870a = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
    }

    public final void a(long j2, PendingIntentWrapper pendingIntentWrapper) {
        try {
            this.f2870a.set(1, j2, pendingIntentWrapper.f1689a);
        } catch (SecurityException e2) {
            o7.a("AlarmManagerWrapper", "AlarmManagerWrapper set failed!", e2);
        }
    }

    public final void a(PendingIntentWrapper pendingIntentWrapper) {
        try {
            this.f2870a.cancel(pendingIntentWrapper != null ? pendingIntentWrapper.f1689a : null);
        } catch (SecurityException e2) {
            o7.a("AlarmManagerWrapper", "AlarmManagerWrapper cancel failed!", e2);
        }
    }
}
