package com.amazon.rabbit.android.data.scancompliance.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallStatusWithDuration.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/data/scancompliance/model/CallStatusWithDuration;", "", "callStatus", "Lcom/amazon/rabbit/android/data/scancompliance/model/CallStatus;", "callDuration", "", "<init>", "(Lcom/amazon/rabbit/android/data/scancompliance/model/CallStatus;J)V", "getCallStatus", "()Lcom/amazon/rabbit/android/data/scancompliance/model/CallStatus;", "setCallStatus", "(Lcom/amazon/rabbit/android/data/scancompliance/model/CallStatus;)V", "getCallDuration", "()J", "setCallDuration", "(J)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CallStatusWithDuration {
    public static final int $stable = 8;
    private long callDuration;
    private CallStatus callStatus;

    public CallStatusWithDuration(CallStatus callStatus, long j2) {
        Intrinsics.checkNotNullParameter(callStatus, "callStatus");
        this.callStatus = callStatus;
        this.callDuration = j2;
    }

    public static /* synthetic */ CallStatusWithDuration copy$default(CallStatusWithDuration callStatusWithDuration, CallStatus callStatus, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            callStatus = callStatusWithDuration.callStatus;
        }
        if ((i2 & 2) != 0) {
            j2 = callStatusWithDuration.callDuration;
        }
        return callStatusWithDuration.copy(callStatus, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CallStatus getCallStatus() {
        return this.callStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getCallDuration() {
        return this.callDuration;
    }

    public final CallStatusWithDuration copy(CallStatus callStatus, long callDuration) {
        Intrinsics.checkNotNullParameter(callStatus, "callStatus");
        return new CallStatusWithDuration(callStatus, callDuration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallStatusWithDuration)) {
            return false;
        }
        CallStatusWithDuration callStatusWithDuration = (CallStatusWithDuration) other;
        return this.callStatus == callStatusWithDuration.callStatus && this.callDuration == callStatusWithDuration.callDuration;
    }

    public final long getCallDuration() {
        return this.callDuration;
    }

    public final CallStatus getCallStatus() {
        return this.callStatus;
    }

    public int hashCode() {
        return Long.hashCode(this.callDuration) + (this.callStatus.hashCode() * 31);
    }

    public final void setCallDuration(long j2) {
        this.callDuration = j2;
    }

    public final void setCallStatus(CallStatus callStatus) {
        Intrinsics.checkNotNullParameter(callStatus, "<set-?>");
        this.callStatus = callStatus;
    }

    public String toString() {
        return "CallStatusWithDuration(callStatus=" + this.callStatus + ", callDuration=" + this.callDuration + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
