package com.amazon.nebulasdk.utils;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazon.rabbit.android.presentation.reason.FallbackReasonCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FallbackReasonCodeHelper.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/nebulasdk/utils/FallbackReason;", "", EzetapConstants.CODE, "Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;", "failureReason", "", "<init>", "(Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;Ljava/lang/String;)V", "getCode", "()Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;", "getFailureReason", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FallbackReason {
    private final FallbackReasonCode code;
    private final String failureReason;

    /* JADX WARN: Multi-variable type inference failed */
    public FallbackReason() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public FallbackReason(FallbackReasonCode code, String failureReason) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        this.code = code;
        this.failureReason = failureReason;
    }

    public /* synthetic */ FallbackReason(FallbackReasonCode fallbackReasonCode, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? FallbackReasonCode.CLIENT_ERROR : fallbackReasonCode, (i2 & 2) != 0 ? "" : str);
    }

    public static /* synthetic */ FallbackReason copy$default(FallbackReason fallbackReason, FallbackReasonCode fallbackReasonCode, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            fallbackReasonCode = fallbackReason.code;
        }
        if ((i2 & 2) != 0) {
            str = fallbackReason.failureReason;
        }
        return fallbackReason.copy(fallbackReasonCode, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FallbackReasonCode getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFailureReason() {
        return this.failureReason;
    }

    public final FallbackReason copy(FallbackReasonCode code, String failureReason) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        return new FallbackReason(code, failureReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FallbackReason)) {
            return false;
        }
        FallbackReason fallbackReason = (FallbackReason) other;
        return this.code == fallbackReason.code && Intrinsics.areEqual(this.failureReason, fallbackReason.failureReason);
    }

    public final FallbackReasonCode getCode() {
        return this.code;
    }

    public final String getFailureReason() {
        return this.failureReason;
    }

    public int hashCode() {
        return this.failureReason.hashCode() + (this.code.hashCode() * 31);
    }

    public String toString() {
        return "FallbackReason(code=" + this.code + ", failureReason=" + this.failureReason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
