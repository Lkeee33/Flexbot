package com.amazon.rabbit.android.dvic.models;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DVICStateMachineDataModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/dvic/models/FallbackReasonOtherThanRequestFailure;", "", "error", "", "state", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getState", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FallbackReasonOtherThanRequestFailure {
    public static final int $stable = 0;
    private final String error;
    private final String state;

    /* JADX WARN: Multi-variable type inference failed */
    public FallbackReasonOtherThanRequestFailure() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public FallbackReasonOtherThanRequestFailure(String str, String str2) {
        this.error = str;
        this.state = str2;
    }

    public /* synthetic */ FallbackReasonOtherThanRequestFailure(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ FallbackReasonOtherThanRequestFailure copy$default(FallbackReasonOtherThanRequestFailure fallbackReasonOtherThanRequestFailure, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = fallbackReasonOtherThanRequestFailure.error;
        }
        if ((i2 & 2) != 0) {
            str2 = fallbackReasonOtherThanRequestFailure.state;
        }
        return fallbackReasonOtherThanRequestFailure.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getState() {
        return this.state;
    }

    public final FallbackReasonOtherThanRequestFailure copy(String error, String state) {
        return new FallbackReasonOtherThanRequestFailure(error, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FallbackReasonOtherThanRequestFailure)) {
            return false;
        }
        FallbackReasonOtherThanRequestFailure fallbackReasonOtherThanRequestFailure = (FallbackReasonOtherThanRequestFailure) other;
        return Intrinsics.areEqual(this.error, fallbackReasonOtherThanRequestFailure.error) && Intrinsics.areEqual(this.state, fallbackReasonOtherThanRequestFailure.state);
    }

    public final String getError() {
        return this.error;
    }

    public final String getState() {
        return this.state;
    }

    public int hashCode() {
        String str = this.error;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.state;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("FallbackReasonOtherThanRequestFailure(error=", this.error, ", state=", this.state, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
