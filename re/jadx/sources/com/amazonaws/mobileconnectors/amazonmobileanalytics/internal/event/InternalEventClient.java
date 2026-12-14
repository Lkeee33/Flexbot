package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.event;

import com.amazonaws.mobileconnectors.amazonmobileanalytics.AnalyticsEvent;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.EventClient;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public interface InternalEventClient extends EventClient {
    void addEventObserver(EventObserver eventObserver);

    AnalyticsEvent createEvent(String str, boolean z2);

    InternalEvent createInternalEvent(String str, long j2, Long l2, Long l3);

    String getSessionId();

    long getSessionStartTime();

    void removeEventObserver(EventObserver eventObserver);

    void setSessionId(String str);

    void setSessionStartTime(long j2);
}
