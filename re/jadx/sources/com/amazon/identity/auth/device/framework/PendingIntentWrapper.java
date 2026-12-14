package com.amazon.identity.auth.device.framework;

import android.app.PendingIntent;
import android.content.Intent;
import com.amazon.identity.auth.device.ub;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class PendingIntentWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PendingIntent f1689a;

    /* JADX INFO: compiled from: DCP */
    public enum PendingIntentType {
        Broadcast,
        Service,
        Activity
    }

    private PendingIntentWrapper(PendingIntent pendingIntent) {
        this.f1689a = pendingIntent;
    }

    public static PendingIntentWrapper a(ub ubVar, Intent intent) {
        PendingIntent service = PendingIntent.getService(ubVar, 0, intent, 1140850688);
        PendingIntentType pendingIntentType = PendingIntentType.Broadcast;
        if (service == null) {
            return null;
        }
        return new PendingIntentWrapper(service);
    }
}
