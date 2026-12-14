package com.amazon.flex.scheduling.localization;

import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: SchedulingLocationTrackerPreferences.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001e\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0013H\u0016¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/localization/SchedulingLocationTrackerPreferences;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "addRequest", "", "reason", "Lcom/amazon/flex/scheduling/localization/LocationTrackingReason;", "untilUtcMillis", "", "removeRequest", "hasActiveRequest", "", "contains", "removeByPrefixExcept", "prefix", "", "keepKeys", "", "clear", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SchedulingLocationTrackerPreferences extends RabbitPreferences {

    /* JADX INFO: compiled from: SchedulingLocationTrackerPreferences.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Scope getScope(SchedulingLocationTrackerPreferences schedulingLocationTrackerPreferences) {
            return SchedulingLocationTrackerPreferences.super.getScope();
        }
    }

    void addRequest(LocationTrackingReason reason, long untilUtcMillis);

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    void clear();

    boolean contains(LocationTrackingReason reason);

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    default Scope getScope() {
        return Scope.TRANSPORTER;
    }

    boolean hasActiveRequest();

    void removeByPrefixExcept(String prefix, Set<String> keepKeys);

    void removeRequest(LocationTrackingReason reason);
}
