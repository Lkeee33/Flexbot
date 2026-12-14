package com.amazon.bivis.middleware.metric;

import android.os.SystemClock;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import com.amazon.bivis.middleware.ble.AbstractTransmissionManager$confirmTransactionAcks$2$1$2$$ExternalSyntheticOutline0;
import com.amazon.bivis.middleware.utils.Logger;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MiddlewareMetric.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u0019\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\u001bJ\b\u0010\u001c\u001a\u00020\tH\u0002J\r\u0010\u001d\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u001eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015JT\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010&J\u0014\u0010'\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020*HÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015R\u000e\u0010\u0018\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/amazon/bivis/middleware/metric/MiddlewareMetric;", "", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "", "subEventName", "reasonCode", "success", "", "duration", "", "count", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;)V", "getEventName", "()Ljava/lang/String;", "getSubEventName", "getReasonCode", "getSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDuration", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCount", "timerStartTime", "startDurationTimer", "", "startDurationTimer$BivisAndroidMiddleware_release", "stopDurationTimer", "stopDurationAndGetMetric", "stopDurationAndGetMetric$BivisAndroidMiddleware_release", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;)Lcom/amazon/bivis/middleware/metric/MiddlewareMetric;", "equals", "other", "hashCode", "", "toString", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MiddlewareMetric {
    private final Long count;
    private final Long duration;
    private final String eventName;
    private final String reasonCode;
    private final String subEventName;
    private final Boolean success;
    private volatile long timerStartTime;

    public MiddlewareMetric(String eventName, String str, String str2, Boolean bool, Long l2, Long l3) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
        this.subEventName = str;
        this.reasonCode = str2;
        this.success = bool;
        this.duration = l2;
        this.count = l3;
        this.timerStartTime = -1L;
    }

    public /* synthetic */ MiddlewareMetric(String str, String str2, String str3, Boolean bool, Long l2, Long l3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : bool, (i2 & 16) != 0 ? null : l2, (i2 & 32) != 0 ? null : l3);
    }

    public static /* synthetic */ MiddlewareMetric copy$default(MiddlewareMetric middlewareMetric, String str, String str2, String str3, Boolean bool, Long l2, Long l3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = middlewareMetric.eventName;
        }
        if ((i2 & 2) != 0) {
            str2 = middlewareMetric.subEventName;
        }
        if ((i2 & 4) != 0) {
            str3 = middlewareMetric.reasonCode;
        }
        if ((i2 & 8) != 0) {
            bool = middlewareMetric.success;
        }
        if ((i2 & 16) != 0) {
            l2 = middlewareMetric.duration;
        }
        if ((i2 & 32) != 0) {
            l3 = middlewareMetric.count;
        }
        Long l4 = l2;
        Long l5 = l3;
        return middlewareMetric.copy(str, str2, str3, bool, l4, l5);
    }

    private final long stopDurationTimer() throws DurationNotStarted {
        if (this.timerStartTime != -1) {
            return SystemClock.elapsedRealtime() - this.timerStartTime;
        }
        throw new DurationNotStarted();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubEventName() {
        return this.subEventName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReasonCode() {
        return this.reasonCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getCount() {
        return this.count;
    }

    public final MiddlewareMetric copy(String eventName, String subEventName, String reasonCode, Boolean success, Long duration, Long count) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return new MiddlewareMetric(eventName, subEventName, reasonCode, success, duration, count);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MiddlewareMetric)) {
            return false;
        }
        MiddlewareMetric middlewareMetric = (MiddlewareMetric) other;
        return Intrinsics.areEqual(this.eventName, middlewareMetric.eventName) && Intrinsics.areEqual(this.subEventName, middlewareMetric.subEventName) && Intrinsics.areEqual(this.reasonCode, middlewareMetric.reasonCode) && Intrinsics.areEqual(this.success, middlewareMetric.success) && Intrinsics.areEqual(this.duration, middlewareMetric.duration) && Intrinsics.areEqual(this.count, middlewareMetric.count);
    }

    public final Long getCount() {
        return this.count;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final String getReasonCode() {
        return this.reasonCode;
    }

    public final String getSubEventName() {
        return this.subEventName;
    }

    public final Boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int iHashCode = this.eventName.hashCode() * 31;
        String str = this.subEventName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.reasonCode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.success;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l2 = this.duration;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.count;
        return iHashCode5 + (l3 != null ? l3.hashCode() : 0);
    }

    public final void startDurationTimer$BivisAndroidMiddleware_release() {
        this.timerStartTime = SystemClock.elapsedRealtime();
    }

    public final MiddlewareMetric stopDurationAndGetMetric$BivisAndroidMiddleware_release() throws DurationNotStarted {
        Logger logger = Logger.INSTANCE;
        String strM = TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Creating MiddlewareMetric with subEventName: ", this.subEventName);
        if (logger.getDEBUG()) {
            AbstractTransmissionManager$confirmTransactionAcks$2$1$2$$ExternalSyntheticOutline0.m(logger, "lookupClass(...)", strM);
        }
        return copy$default(this, null, null, null, null, Long.valueOf(stopDurationTimer()), null, 47, null);
    }

    public String toString() {
        String str = this.eventName;
        String str2 = this.subEventName;
        String str3 = this.reasonCode;
        Boolean bool = this.success;
        Long l2 = this.duration;
        Long l3 = this.count;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("MiddlewareMetric(eventName=", str, ", subEventName=", str2, ", reasonCode=");
        DoubleList$$ExternalSyntheticOutline0.m(bool, str3, ", success=", ", duration=", sbM);
        sbM.append(l2);
        sbM.append(", count=");
        sbM.append(l3);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
