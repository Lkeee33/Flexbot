package org.slf4j.event;

import java.util.List;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes21.dex */
public interface LoggingEvent {
    Object[] getArgumentArray();

    List<KeyValuePair> getKeyValuePairs();

    List<Marker> getMarkers();

    String getMessage();

    Throwable getThrowable();
}
