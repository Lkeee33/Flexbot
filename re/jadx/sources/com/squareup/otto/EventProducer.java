package com.squareup.otto;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes19.dex */
public final class EventProducer {
    public final int hashCode;
    public final Method method;
    public final Object target;

    public EventProducer(Object obj, Method method) {
        if (method == null) {
            throw new NullPointerException("EventProducer method cannot be null.");
        }
        this.target = obj;
        this.method = method;
        method.setAccessible(true);
        this.hashCode = obj.hashCode() + ((method.hashCode() + 31) * 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || EventProducer.class != obj.getClass()) {
            return false;
        }
        EventProducer eventProducer = (EventProducer) obj;
        return this.method.equals(eventProducer.method) && this.target == eventProducer.target;
    }

    public final int hashCode() {
        return this.hashCode;
    }

    public final String toString() {
        return "[EventProducer " + this.method + "]";
    }
}
