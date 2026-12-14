package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.time.Clock;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SchedulerConfig {
    private static final long BACKOFF_LOG_BASE = 10000;
    private static final long ONE_SECOND = 1000;
    private static final long THIRTY_SECONDS = 30000;
    private static final long TWENTY_FOUR_HOURS = 86400000;

    public static class Builder {
        public Clock clock;
        public HashMap values = new HashMap();
    }

    public static abstract class ConfigValue {

        public static abstract class Builder {
            public abstract AutoValue_SchedulerConfig_ConfigValue.Builder setDelta(long j2);
        }

        public static Builder builder() {
            AutoValue_SchedulerConfig_ConfigValue.Builder builder = new AutoValue_SchedulerConfig_ConfigValue.Builder();
            builder.setFlags(Collections.EMPTY_SET);
            return builder;
        }

        public abstract long getDelta();

        public abstract Set<Flag> getFlags();

        public abstract long getMaxAllowedDelay();
    }

    public enum Flag {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SchedulerConfig create(Clock clock, Map<Priority, ConfigValue> map) {
        return new AutoValue_SchedulerConfig(clock, map);
    }

    public static SchedulerConfig getDefault(Clock clock) {
        Builder builder = builder();
        Priority priority = Priority.DEFAULT;
        AutoValue_SchedulerConfig_ConfigValue.Builder delta = ConfigValue.builder().setDelta(30000L);
        delta.setMaxAllowedDelay();
        builder.values.put(priority, delta.build());
        Priority priority2 = Priority.HIGHEST;
        AutoValue_SchedulerConfig_ConfigValue.Builder delta2 = ConfigValue.builder().setDelta(1000L);
        delta2.setMaxAllowedDelay();
        builder.values.put(priority2, delta2.build());
        Priority priority3 = Priority.VERY_LOW;
        AutoValue_SchedulerConfig_ConfigValue.Builder delta3 = ConfigValue.builder().setDelta(86400000L);
        delta3.setMaxAllowedDelay();
        delta3.setFlags(immutableSetOf(Flag.DEVICE_IDLE));
        builder.values.put(priority3, delta3.build());
        builder.clock = clock;
        if (clock == null) {
            throw new NullPointerException("missing required property: clock");
        }
        if (builder.values.keySet().size() < Priority.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        HashMap map = builder.values;
        builder.values = new HashMap();
        return create(builder.clock, map);
    }

    private static <T> Set<T> immutableSetOf(T... tArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(tArr)));
    }

    public abstract Clock getClock();

    public final long getScheduleDelay(Priority priority, long j2, int i2) {
        long time = j2 - getClock().getTime();
        ConfigValue configValue = getValues().get(priority);
        long delta = configValue.getDelta();
        int i3 = i2 - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, i3) * delta * Math.max(1.0d, Math.log(10000.0d) / Math.log((delta > 1 ? delta : 2L) * ((long) i3)))), time), configValue.getMaxAllowedDelay());
    }

    public abstract Map<Priority, ConfigValue> getValues();
}
