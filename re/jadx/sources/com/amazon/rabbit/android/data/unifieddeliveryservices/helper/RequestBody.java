package com.amazon.rabbit.android.data.unifieddeliveryservices.helper;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: UdsDocumentConverterHelper.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/helper/RequestBody;", "", "serviceType", "", "outcome", "completionTimestamp", "Lorg/joda/time/DateTime;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lorg/joda/time/DateTime;)V", "getServiceType", "()Ljava/lang/String;", "getOutcome", "getCompletionTimestamp", "()Lorg/joda/time/DateTime;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class RequestBody {
    private final DateTime completionTimestamp;
    private final String outcome;
    private final String serviceType;

    public RequestBody(String serviceType, String outcome, DateTime completionTimestamp) {
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(completionTimestamp, "completionTimestamp");
        this.serviceType = serviceType;
        this.outcome = outcome;
        this.completionTimestamp = completionTimestamp;
    }

    public static /* synthetic */ RequestBody copy$default(RequestBody requestBody, String str, String str2, DateTime dateTime, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = requestBody.serviceType;
        }
        if ((i2 & 2) != 0) {
            str2 = requestBody.outcome;
        }
        if ((i2 & 4) != 0) {
            dateTime = requestBody.completionTimestamp;
        }
        return requestBody.copy(str, str2, dateTime);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getServiceType() {
        return this.serviceType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOutcome() {
        return this.outcome;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DateTime getCompletionTimestamp() {
        return this.completionTimestamp;
    }

    public final RequestBody copy(String serviceType, String outcome, DateTime completionTimestamp) {
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(completionTimestamp, "completionTimestamp");
        return new RequestBody(serviceType, outcome, completionTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestBody)) {
            return false;
        }
        RequestBody requestBody = (RequestBody) other;
        return Intrinsics.areEqual(this.serviceType, requestBody.serviceType) && Intrinsics.areEqual(this.outcome, requestBody.outcome) && Intrinsics.areEqual(this.completionTimestamp, requestBody.completionTimestamp);
    }

    public final DateTime getCompletionTimestamp() {
        return this.completionTimestamp;
    }

    public final String getOutcome() {
        return this.outcome;
    }

    public final String getServiceType() {
        return this.serviceType;
    }

    public int hashCode() {
        return this.completionTimestamp.hashCode() + c$$ExternalSyntheticOutline0.m(this.serviceType.hashCode() * 31, 31, this.outcome);
    }

    public String toString() {
        String str = this.serviceType;
        String str2 = this.outcome;
        DateTime dateTime = this.completionTimestamp;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("RequestBody(serviceType=", str, ", outcome=", str2, ", completionTimestamp=");
        sbM.append(dateTime);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
