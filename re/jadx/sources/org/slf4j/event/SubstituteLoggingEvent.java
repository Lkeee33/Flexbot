package org.slf4j.event;

import java.util.List;
import org.slf4j.Marker;
import org.slf4j.helpers.SubstituteLogger;

/* JADX INFO: loaded from: classes21.dex */
public class SubstituteLoggingEvent implements LoggingEvent {
    public Object[] argArray;
    public Level level;
    public SubstituteLogger logger;
    public String message;
    public Throwable throwable;

    @Override // org.slf4j.event.LoggingEvent
    public final Object[] getArgumentArray() {
        return this.argArray;
    }

    @Override // org.slf4j.event.LoggingEvent
    public final List<KeyValuePair> getKeyValuePairs() {
        return null;
    }

    @Override // org.slf4j.event.LoggingEvent
    public final List<Marker> getMarkers() {
        return null;
    }

    @Override // org.slf4j.event.LoggingEvent
    public final String getMessage() {
        return this.message;
    }

    @Override // org.slf4j.event.LoggingEvent
    public final Throwable getThrowable() {
        return this.throwable;
    }
}
