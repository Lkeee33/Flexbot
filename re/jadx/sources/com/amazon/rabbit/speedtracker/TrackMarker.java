package com.amazon.rabbit.speedtracker;

import com.amazon.rabbit.android.dvic.common.constants.DVICStateMachineParams;
import com.amazon.rabbit.speedtracker.data.TrackMarkerMetaData;
import com.amazon.rabbit.speedtracker.protocols.MarkerIdentifier;
import com.amazon.rabbit.speedtracker.protocols.ScreenIdentifier;
import com.amazon.rabbit.speedtracker.protocols.UserActionTrigger;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import kotlin.Metadata;

/* JADX INFO: compiled from: TrackMarker.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0005H&¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/speedtracker/TrackMarker;", "", "startTrace", "", "originScreen", "Lcom/amazon/rabbit/speedtracker/protocols/ScreenIdentifier;", DVICStateMachineParams.TRIGGER_TYPE, "Lcom/amazon/rabbit/speedtracker/protocols/UserActionTrigger;", "setTimeout", "timeoutPeriod", "", "trackMarkerMetaData", "Lcom/amazon/rabbit/speedtracker/data/TrackMarkerMetaData;", "addCustomMetric", "eventMetrics", "Lcom/amazon/rabbitmobilemetrics/keys/EventMetrics;", "value", "", "addCustomAttribute", "eventAttributes", "Lcom/amazon/rabbitmobilemetrics/keys/EventAttributes;", "", "markPoint", "marker", "Lcom/amazon/rabbit/speedtracker/protocols/MarkerIdentifier;", "endTrace", "targetScreen", "RabbitSpeedTracker-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TrackMarker {
    void addCustomAttribute(EventAttributes eventAttributes, String value);

    void addCustomMetric(EventMetrics eventMetrics, Number value);

    void endTrace(ScreenIdentifier targetScreen);

    void markPoint(MarkerIdentifier marker);

    void setTimeout(long timeoutPeriod);

    void startTrace(ScreenIdentifier originScreen, UserActionTrigger triggerType);

    void startTrace(ScreenIdentifier originScreen, UserActionTrigger triggerType, TrackMarkerMetaData trackMarkerMetaData);
}
