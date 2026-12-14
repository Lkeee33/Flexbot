package com.withpersona.sdk2.inquiry.nfc;

import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import kotlin.Metadata;

/* JADX INFO: compiled from: NfcTrackingEventsHolder.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/withpersona/sdk2/inquiry/nfc/NfcTrackingEventsHolder;", "", "<init>", "()V", "trackingEventsLogger", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "getTrackingEventsLogger", "()Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "setTrackingEventsLogger", "(Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;)V", "nfc_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NfcTrackingEventsHolder {
    public static final NfcTrackingEventsHolder INSTANCE = new NfcTrackingEventsHolder();
    private static TrackingEventsLogger trackingEventsLogger;

    private NfcTrackingEventsHolder() {
    }

    public static TrackingEventsLogger getTrackingEventsLogger() {
        return trackingEventsLogger;
    }

    public static void setTrackingEventsLogger(TrackingEventsLogger trackingEventsLogger2) {
        trackingEventsLogger = trackingEventsLogger2;
    }
}
