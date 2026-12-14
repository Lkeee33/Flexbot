package com.amazon.flex.scheduling.localization;

import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationTrackingRequestManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\bf\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001e\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH&J\b\u0010\u0010\u001a\u00020\u0003H&J\u001c\u0010\u0011\u001a\u00020\u00032\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\u0013H\u0016¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/localization/LocationTrackingRequestManager;", "", "trackLocation", "", "reason", "Lcom/amazon/flex/scheduling/localization/LocationTrackingReason;", "untilUtcMillis", "", "stopTracking", "isTracking", "", "removeOrphanedRequestsExcept", "prefix", "", "keepKeys", "", "ensureServiceStarted", "maybeStartLocationTracking", "assignments", "", "Companion", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LocationTrackingRequestManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final long SCHEDULE_BUFFER_MILLIS = 900000;

    /* JADX INFO: compiled from: LocationTrackingRequestManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/flex/scheduling/localization/LocationTrackingRequestManager$Companion;", "", "<init>", "()V", "SCHEDULE_BUFFER_MILLIS", "", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final long SCHEDULE_BUFFER_MILLIS = 900000;

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LocationTrackingRequestManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void maybeStartLocationTracking(LocationTrackingRequestManager locationTrackingRequestManager, Map<String, Long> assignments) {
            Intrinsics.checkNotNullParameter(assignments, "assignments");
            LocationTrackingRequestManager.super.maybeStartLocationTracking(assignments);
        }
    }

    void ensureServiceStarted();

    boolean isTracking(LocationTrackingReason reason);

    default void maybeStartLocationTracking(Map<String, Long> assignments) {
        Intrinsics.checkNotNullParameter(assignments, "assignments");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry<String, Long> entry : assignments.entrySet()) {
            String key = entry.getKey();
            long jLongValue = entry.getValue().longValue();
            LocationTrackingReason.ScheduleRequired scheduleRequired = new LocationTrackingReason.ScheduleRequired(key);
            linkedHashSet.add(scheduleRequired.getKey());
            if (!isTracking(scheduleRequired)) {
                trackLocation(scheduleRequired, jLongValue + 900000);
            }
        }
        removeOrphanedRequestsExcept(LocationTrackingReason.ScheduleRequired.PREFIX, linkedHashSet);
        if (linkedHashSet.isEmpty()) {
            return;
        }
        ensureServiceStarted();
    }

    void removeOrphanedRequestsExcept(String prefix, Set<String> keepKeys);

    void stopTracking(LocationTrackingReason reason);

    void trackLocation(LocationTrackingReason reason, long untilUtcMillis);
}
