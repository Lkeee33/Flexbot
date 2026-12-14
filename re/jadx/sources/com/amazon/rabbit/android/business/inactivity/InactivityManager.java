package com.amazon.rabbit.android.business.inactivity;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes28.dex */
public interface InactivityManager {
    public static final long EXTENDED_INACTIVITY_TIME_INTERVAL;
    public static final long MIDDLE_MILE_INACTIVITY_TIME_INTERVAL;
    public static final String RABBIT_INACTIVITY_INTERVAL = "RabbitInactivityInterval";

    static {
        TimeUnit timeUnit = TimeUnit.HOURS;
        MIDDLE_MILE_INACTIVITY_TIME_INTERVAL = timeUnit.toMillis(7L);
        EXTENDED_INACTIVITY_TIME_INTERVAL = timeUnit.toMillis(4L);
    }

    void cancelInactivityBroadcast();

    boolean isInactivityTimePassed();

    void resetInactivityBroadcast();

    void setInactivityStatus(boolean z2);
}
