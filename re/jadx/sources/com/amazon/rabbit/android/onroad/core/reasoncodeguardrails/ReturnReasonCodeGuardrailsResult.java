package com.amazon.rabbit.android.onroad.core.reasoncodeguardrails;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnReasonCodeGuardrailsHelper.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ0\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0014\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/reasoncodeguardrails/ReturnReasonCodeGuardrailsResult;", "", "isMaxedOut", "", "consumedCount", "", "threshold", "<init>", "(ZLjava/lang/Integer;Ljava/lang/Integer;)V", "()Z", "getConsumedCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getThreshold", "component1", "component2", "component3", "copy", "(ZLjava/lang/Integer;Ljava/lang/Integer;)Lcom/amazon/rabbit/android/onroad/core/reasoncodeguardrails/ReturnReasonCodeGuardrailsResult;", "equals", "other", "hashCode", "toString", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReturnReasonCodeGuardrailsResult {
    private final Integer consumedCount;
    private final boolean isMaxedOut;
    private final Integer threshold;

    public ReturnReasonCodeGuardrailsResult(boolean z2, Integer num, Integer num2) {
        this.isMaxedOut = z2;
        this.consumedCount = num;
        this.threshold = num2;
    }

    public static /* synthetic */ ReturnReasonCodeGuardrailsResult copy$default(ReturnReasonCodeGuardrailsResult returnReasonCodeGuardrailsResult, boolean z2, Integer num, Integer num2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = returnReasonCodeGuardrailsResult.isMaxedOut;
        }
        if ((i2 & 2) != 0) {
            num = returnReasonCodeGuardrailsResult.consumedCount;
        }
        if ((i2 & 4) != 0) {
            num2 = returnReasonCodeGuardrailsResult.threshold;
        }
        return returnReasonCodeGuardrailsResult.copy(z2, num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsMaxedOut() {
        return this.isMaxedOut;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getConsumedCount() {
        return this.consumedCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getThreshold() {
        return this.threshold;
    }

    public final ReturnReasonCodeGuardrailsResult copy(boolean isMaxedOut, Integer consumedCount, Integer threshold) {
        return new ReturnReasonCodeGuardrailsResult(isMaxedOut, consumedCount, threshold);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReturnReasonCodeGuardrailsResult)) {
            return false;
        }
        ReturnReasonCodeGuardrailsResult returnReasonCodeGuardrailsResult = (ReturnReasonCodeGuardrailsResult) other;
        return this.isMaxedOut == returnReasonCodeGuardrailsResult.isMaxedOut && Intrinsics.areEqual(this.consumedCount, returnReasonCodeGuardrailsResult.consumedCount) && Intrinsics.areEqual(this.threshold, returnReasonCodeGuardrailsResult.threshold);
    }

    public final Integer getConsumedCount() {
        return this.consumedCount;
    }

    public final Integer getThreshold() {
        return this.threshold;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isMaxedOut) * 31;
        Integer num = this.consumedCount;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.threshold;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final boolean isMaxedOut() {
        return this.isMaxedOut;
    }

    public String toString() {
        boolean z2 = this.isMaxedOut;
        Integer num = this.consumedCount;
        Integer num2 = this.threshold;
        StringBuilder sb = new StringBuilder("ReturnReasonCodeGuardrailsResult(isMaxedOut=");
        sb.append(z2);
        sb.append(", consumedCount=");
        sb.append(num);
        sb.append(", threshold=");
        return Transition$$ExternalSyntheticLambda2.m(sb, num2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
