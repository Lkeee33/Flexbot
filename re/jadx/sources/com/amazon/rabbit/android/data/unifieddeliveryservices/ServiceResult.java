package com.amazon.rabbit.android.data.unifieddeliveryservices;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: UnifiedDeliveryServices.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceResult;", "", "status", "", "outcome", "completionTimestamp", "Lorg/joda/time/DateTime;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lorg/joda/time/DateTime;)V", "getStatus", "()Ljava/lang/String;", "setStatus", "(Ljava/lang/String;)V", "getOutcome", "setOutcome", "getCompletionTimestamp", "()Lorg/joda/time/DateTime;", "setCompletionTimestamp", "(Lorg/joda/time/DateTime;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ServiceResult {
    private DateTime completionTimestamp;
    private String outcome;
    private String status;

    public ServiceResult() {
        this(null, null, null, 7, null);
    }

    public ServiceResult(String str, String str2, DateTime dateTime) {
        this.status = str;
        this.outcome = str2;
        this.completionTimestamp = dateTime;
    }

    public /* synthetic */ ServiceResult(String str, String str2, DateTime dateTime, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : dateTime);
    }

    public static /* synthetic */ ServiceResult copy$default(ServiceResult serviceResult, String str, String str2, DateTime dateTime, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = serviceResult.status;
        }
        if ((i2 & 2) != 0) {
            str2 = serviceResult.outcome;
        }
        if ((i2 & 4) != 0) {
            dateTime = serviceResult.completionTimestamp;
        }
        return serviceResult.copy(str, str2, dateTime);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOutcome() {
        return this.outcome;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DateTime getCompletionTimestamp() {
        return this.completionTimestamp;
    }

    public final ServiceResult copy(String status, String outcome, DateTime completionTimestamp) {
        return new ServiceResult(status, outcome, completionTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceResult)) {
            return false;
        }
        ServiceResult serviceResult = (ServiceResult) other;
        return Intrinsics.areEqual(this.status, serviceResult.status) && Intrinsics.areEqual(this.outcome, serviceResult.outcome) && Intrinsics.areEqual(this.completionTimestamp, serviceResult.completionTimestamp);
    }

    public final DateTime getCompletionTimestamp() {
        return this.completionTimestamp;
    }

    public final String getOutcome() {
        return this.outcome;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.outcome;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        DateTime dateTime = this.completionTimestamp;
        return iHashCode2 + (dateTime != null ? dateTime.hashCode() : 0);
    }

    public final void setCompletionTimestamp(DateTime dateTime) {
        this.completionTimestamp = dateTime;
    }

    public final void setOutcome(String str) {
        this.outcome = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public String toString() {
        String str = this.status;
        String str2 = this.outcome;
        DateTime dateTime = this.completionTimestamp;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ServiceResult(status=", str, ", outcome=", str2, ", completionTimestamp=");
        sbM.append(dateTime);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
