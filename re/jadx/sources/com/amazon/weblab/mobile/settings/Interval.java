package com.amazon.weblab.mobile.settings;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes18.dex */
public class Interval {
    private long durationInMillis;

    public Interval(long j2, TimeUnit timeUnit) {
        this.durationInMillis = 0L;
        if (j2 < 0) {
            throw new IllegalArgumentException("duration can't be less than 0.");
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit can't be null.");
        }
        this.durationInMillis = timeUnit.toMillis(j2);
    }

    public long convertTo(TimeUnit timeUnit) {
        return timeUnit.convert(this.durationInMillis, TimeUnit.MILLISECONDS);
    }

    public boolean equals(Object obj) {
        return (obj instanceof Interval) && ((Interval) obj).durationInMillis == this.durationInMillis;
    }

    public int hashCode() {
        long j2 = this.durationInMillis;
        return 31 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        return toString(TimeUnit.MINUTES);
    }

    public String toString(TimeUnit timeUnit) {
        return String.format("%d %s", Long.valueOf(convertTo(timeUnit)), timeUnit.toString().toLowerCase());
    }
}
