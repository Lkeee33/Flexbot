package com.amazon.rabbit.android.data.scancompliance.model;

import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallStatusResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bB-\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u001b\u0010\u0016\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007HÆ\u0003JB\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\bHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R#\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/data/scancompliance/model/CallStatusResult;", "", "overallCallStatus", "Lcom/amazon/rabbit/android/data/scancompliance/model/CallStatus;", "overallCallDuration", "", "phoneNumberCallStatusMap", "", "", "Lcom/amazon/rabbit/android/data/scancompliance/model/CallStatusWithDuration;", "<init>", "(Lcom/amazon/rabbit/android/data/scancompliance/model/CallStatus;Ljava/lang/Long;Ljava/util/Map;)V", "(Lcom/amazon/rabbit/android/data/scancompliance/model/CallStatus;Ljava/util/Map;)V", "getOverallCallStatus", "()Lcom/amazon/rabbit/android/data/scancompliance/model/CallStatus;", "getOverallCallDuration", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPhoneNumberCallStatusMap", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "(Lcom/amazon/rabbit/android/data/scancompliance/model/CallStatus;Ljava/lang/Long;Ljava/util/Map;)Lcom/amazon/rabbit/android/data/scancompliance/model/CallStatusResult;", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CallStatusResult {
    public static final int $stable = 8;
    private final Long overallCallDuration;
    private final CallStatus overallCallStatus;
    private final Map<String, CallStatusWithDuration> phoneNumberCallStatusMap;

    public CallStatusResult(CallStatus callStatus, Long l2, Map<String, CallStatusWithDuration> map) {
        this.overallCallStatus = callStatus;
        this.overallCallDuration = l2;
        this.phoneNumberCallStatusMap = map;
    }

    public CallStatusResult(CallStatus callStatus, Map<String, CallStatusWithDuration> map) {
        this(callStatus, null, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CallStatusResult copy$default(CallStatusResult callStatusResult, CallStatus callStatus, Long l2, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            callStatus = callStatusResult.overallCallStatus;
        }
        if ((i2 & 2) != 0) {
            l2 = callStatusResult.overallCallDuration;
        }
        if ((i2 & 4) != 0) {
            map = callStatusResult.phoneNumberCallStatusMap;
        }
        return callStatusResult.copy(callStatus, l2, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CallStatus getOverallCallStatus() {
        return this.overallCallStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getOverallCallDuration() {
        return this.overallCallDuration;
    }

    public final Map<String, CallStatusWithDuration> component3() {
        return this.phoneNumberCallStatusMap;
    }

    public final CallStatusResult copy(CallStatus overallCallStatus, Long overallCallDuration, Map<String, CallStatusWithDuration> phoneNumberCallStatusMap) {
        return new CallStatusResult(overallCallStatus, overallCallDuration, phoneNumberCallStatusMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallStatusResult)) {
            return false;
        }
        CallStatusResult callStatusResult = (CallStatusResult) other;
        return this.overallCallStatus == callStatusResult.overallCallStatus && Intrinsics.areEqual(this.overallCallDuration, callStatusResult.overallCallDuration) && Intrinsics.areEqual(this.phoneNumberCallStatusMap, callStatusResult.phoneNumberCallStatusMap);
    }

    public final Long getOverallCallDuration() {
        return this.overallCallDuration;
    }

    public final CallStatus getOverallCallStatus() {
        return this.overallCallStatus;
    }

    public final Map<String, CallStatusWithDuration> getPhoneNumberCallStatusMap() {
        return this.phoneNumberCallStatusMap;
    }

    public int hashCode() {
        CallStatus callStatus = this.overallCallStatus;
        int iHashCode = (callStatus == null ? 0 : callStatus.hashCode()) * 31;
        Long l2 = this.overallCallDuration;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Map<String, CallStatusWithDuration> map = this.phoneNumberCallStatusMap;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        CallStatus callStatus = this.overallCallStatus;
        Long l2 = this.overallCallDuration;
        Map<String, CallStatusWithDuration> map = this.phoneNumberCallStatusMap;
        StringBuilder sb = new StringBuilder("CallStatusResult(overallCallStatus=");
        sb.append(callStatus);
        sb.append(", overallCallDuration=");
        sb.append(l2);
        sb.append(", phoneNumberCallStatusMap=");
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, map, sb);
    }
}
