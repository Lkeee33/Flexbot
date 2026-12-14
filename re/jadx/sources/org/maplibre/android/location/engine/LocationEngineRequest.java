package org.maplibre.android.location.engine;

/* JADX INFO: loaded from: classes21.dex */
public final class LocationEngineRequest {
    public static final int PRIORITY_BALANCED_POWER_ACCURACY = 1;
    public static final int PRIORITY_HIGH_ACCURACY = 0;
    public static final int PRIORITY_LOW_POWER = 2;
    public static final int PRIORITY_NO_POWER = 3;
    public final float displacement;
    public final long fastestInterval;
    public final long interval;
    public final long maxWaitTime;

    public static final class Builder {
        public final long interval;
        public float displacement = 0.0f;
        public long maxWaitTime = 0;
        public long fastestInterval = 0;

        public Builder(long j2) {
            this.interval = j2;
        }
    }

    public LocationEngineRequest(Builder builder) {
        this.interval = builder.interval;
        this.displacement = builder.displacement;
        this.maxWaitTime = builder.maxWaitTime;
        this.fastestInterval = builder.fastestInterval;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LocationEngineRequest.class != obj.getClass()) {
            return false;
        }
        LocationEngineRequest locationEngineRequest = (LocationEngineRequest) obj;
        return this.interval == locationEngineRequest.interval && Float.compare(locationEngineRequest.displacement, this.displacement) == 0 && this.maxWaitTime == locationEngineRequest.maxWaitTime && this.fastestInterval == locationEngineRequest.fastestInterval;
    }

    public final int hashCode() {
        long j2 = this.interval;
        int i2 = ((int) (j2 ^ (j2 >>> 32))) * 961;
        float f2 = this.displacement;
        int iFloatToIntBits = f2 != 0.0f ? Float.floatToIntBits(f2) : 0;
        long j3 = this.maxWaitTime;
        int i3 = (((i2 + iFloatToIntBits) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.fastestInterval;
        return i3 + ((int) ((j4 >>> 32) ^ j4));
    }
}
