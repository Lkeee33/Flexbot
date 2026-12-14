package com.amazon.rabbit.android.network;

import a.J$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecordItineraryActionsSnapshot.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014J<\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0007HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/network/CallOutcome;", "", "httpCode", "", "httpSuccessful", "", "exception", "", "durationMillis", "", "<init>", "(Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Long;)V", "getHttpCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHttpSuccessful", "()Z", "getException", "()Ljava/lang/String;", "getDurationMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Long;)Lcom/amazon/rabbit/android/network/CallOutcome;", "equals", "other", "hashCode", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CallOutcome {
    public static final int $stable = 0;
    private final Long durationMillis;
    private final String exception;
    private final Integer httpCode;
    private final boolean httpSuccessful;

    public CallOutcome(Integer num, boolean z2, String str, Long l2) {
        this.httpCode = num;
        this.httpSuccessful = z2;
        this.exception = str;
        this.durationMillis = l2;
    }

    public /* synthetic */ CallOutcome(Integer num, boolean z2, String str, Long l2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, z2, str, (i2 & 8) != 0 ? null : l2);
    }

    public static /* synthetic */ CallOutcome copy$default(CallOutcome callOutcome, Integer num, boolean z2, String str, Long l2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = callOutcome.httpCode;
        }
        if ((i2 & 2) != 0) {
            z2 = callOutcome.httpSuccessful;
        }
        if ((i2 & 4) != 0) {
            str = callOutcome.exception;
        }
        if ((i2 & 8) != 0) {
            l2 = callOutcome.durationMillis;
        }
        return callOutcome.copy(num, z2, str, l2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getHttpCode() {
        return this.httpCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHttpSuccessful() {
        return this.httpSuccessful;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getException() {
        return this.exception;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getDurationMillis() {
        return this.durationMillis;
    }

    public final CallOutcome copy(Integer httpCode, boolean httpSuccessful, String exception, Long durationMillis) {
        return new CallOutcome(httpCode, httpSuccessful, exception, durationMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallOutcome)) {
            return false;
        }
        CallOutcome callOutcome = (CallOutcome) other;
        return Intrinsics.areEqual(this.httpCode, callOutcome.httpCode) && this.httpSuccessful == callOutcome.httpSuccessful && Intrinsics.areEqual(this.exception, callOutcome.exception) && Intrinsics.areEqual(this.durationMillis, callOutcome.durationMillis);
    }

    public final Long getDurationMillis() {
        return this.durationMillis;
    }

    public final String getException() {
        return this.exception;
    }

    public final Integer getHttpCode() {
        return this.httpCode;
    }

    public final boolean getHttpSuccessful() {
        return this.httpSuccessful;
    }

    public int hashCode() {
        Integer num = this.httpCode;
        int iM = J$$ExternalSyntheticOutline0.m((num == null ? 0 : num.hashCode()) * 31, 31, this.httpSuccessful);
        String str = this.exception;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.durationMillis;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        return "CallOutcome(httpCode=" + this.httpCode + ", httpSuccessful=" + this.httpSuccessful + ", exception=" + this.exception + ", durationMillis=" + this.durationMillis + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
