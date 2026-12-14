package com.amazon.majixplatform.metrics;

import kotlin.Metadata;

/* JADX INFO: compiled from: MapsAnalyticsRecorder.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/majixplatform/metrics/MapsAnalyticsRecorder;", "", "recordEvent", "", "mapsAnalyticsEvent", "Lcom/amazon/majixplatform/metrics/MapsAnalyticsEvent;", "submit", "", "submitEvents", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MapsAnalyticsRecorder {

    /* JADX INFO: compiled from: MapsAnalyticsRecorder.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void recordEvent$default(MapsAnalyticsRecorder mapsAnalyticsRecorder, MapsAnalyticsEvent mapsAnalyticsEvent, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordEvent");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        mapsAnalyticsRecorder.recordEvent(mapsAnalyticsEvent, z2);
    }

    void recordEvent(MapsAnalyticsEvent mapsAnalyticsEvent, boolean submit);

    void submitEvents();
}
