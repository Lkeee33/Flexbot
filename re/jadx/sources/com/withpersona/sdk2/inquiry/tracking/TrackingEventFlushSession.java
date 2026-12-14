package com.withpersona.sdk2.inquiry.tracking;

import com.withpersona.sdk2.inquiry.tracking.model.TrackingEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
public final class TrackingEventFlushSession {
    public final String token;
    public final List<TrackingEvent> trackingEvents;

    /* JADX WARN: Multi-variable type inference failed */
    public TrackingEventFlushSession(List<? extends TrackingEvent> list, String str) {
        list.getClass();
        this.trackingEvents = list;
        this.token = str;
    }
}
