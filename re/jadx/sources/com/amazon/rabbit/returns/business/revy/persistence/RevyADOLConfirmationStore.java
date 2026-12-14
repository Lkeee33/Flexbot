package com.amazon.rabbit.returns.business.revy.persistence;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RevyADOLConfirmationStore.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\rJ'\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0005H&¢\u0006\u0002\u0010\tJ\n\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\f\u001a\u00020\u0003H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/persistence/RevyADOLConfirmationStore;", "", CorrelationIdMetricsHelper.ATTRIBUTE_SAVE, "", "sessionId", "", "returnByEpochMillis", "", "locationName", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "load", "Lcom/amazon/rabbit/returns/business/revy/persistence/RevyADOLConfirmationStore$ScheduledConfirmation;", "clear", "ScheduledConfirmation", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RevyADOLConfirmationStore {

    /* JADX INFO: compiled from: RevyADOLConfirmationStore.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/persistence/RevyADOLConfirmationStore$ScheduledConfirmation;", "", "sessionId", "", "returnByEpochMillis", "", "locationName", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "getReturnByEpochMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLocationName", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lcom/amazon/rabbit/returns/business/revy/persistence/RevyADOLConfirmationStore$ScheduledConfirmation;", "equals", "", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ScheduledConfirmation {
        private final String locationName;
        private final Long returnByEpochMillis;
        private final String sessionId;

        public ScheduledConfirmation(String sessionId, Long l2, String locationName) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(locationName, "locationName");
            this.sessionId = sessionId;
            this.returnByEpochMillis = l2;
            this.locationName = locationName;
        }

        public static /* synthetic */ ScheduledConfirmation copy$default(ScheduledConfirmation scheduledConfirmation, String str, Long l2, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = scheduledConfirmation.sessionId;
            }
            if ((i2 & 2) != 0) {
                l2 = scheduledConfirmation.returnByEpochMillis;
            }
            if ((i2 & 4) != 0) {
                str2 = scheduledConfirmation.locationName;
            }
            return scheduledConfirmation.copy(str, l2, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Long getReturnByEpochMillis() {
            return this.returnByEpochMillis;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLocationName() {
            return this.locationName;
        }

        public final ScheduledConfirmation copy(String sessionId, Long returnByEpochMillis, String locationName) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(locationName, "locationName");
            return new ScheduledConfirmation(sessionId, returnByEpochMillis, locationName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScheduledConfirmation)) {
                return false;
            }
            ScheduledConfirmation scheduledConfirmation = (ScheduledConfirmation) other;
            return Intrinsics.areEqual(this.sessionId, scheduledConfirmation.sessionId) && Intrinsics.areEqual(this.returnByEpochMillis, scheduledConfirmation.returnByEpochMillis) && Intrinsics.areEqual(this.locationName, scheduledConfirmation.locationName);
        }

        public final String getLocationName() {
            return this.locationName;
        }

        public final Long getReturnByEpochMillis() {
            return this.returnByEpochMillis;
        }

        public final String getSessionId() {
            return this.sessionId;
        }

        public int hashCode() {
            int iHashCode = this.sessionId.hashCode() * 31;
            Long l2 = this.returnByEpochMillis;
            return this.locationName.hashCode() + ((iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31);
        }

        public String toString() {
            String str = this.sessionId;
            Long l2 = this.returnByEpochMillis;
            String str2 = this.locationName;
            StringBuilder sb = new StringBuilder("ScheduledConfirmation(sessionId=");
            sb.append(str);
            sb.append(", returnByEpochMillis=");
            sb.append(l2);
            sb.append(", locationName=");
            return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    void clear();

    ScheduledConfirmation load();

    void save(String sessionId, Long returnByEpochMillis, String locationName);
}
