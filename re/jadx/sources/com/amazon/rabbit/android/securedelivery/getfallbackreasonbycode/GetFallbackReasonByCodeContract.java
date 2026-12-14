package com.amazon.rabbit.android.securedelivery.getfallbackreasonbycode;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.amazon.rabbit.android.presentation.reason.FallbackReasonCode;
import com.amazon.rabbit.android.securedelivery.selectfallbackreason.FallbackReason;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetFallbackReasonByCodeContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\u000eJ\u000e\u0010\u000f\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b\u0010J#\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/getfallbackreasonbycode/GetFallbackReasonByCodeContract;", "", "fallbackReasons", "", "Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/FallbackReason;", EzetapConstants.CODE, "Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;", "<init>", "(Ljava/util/Set;Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;)V", "getFallbackReasons$RabbitAndroidSecureDelivery_release", "()Ljava/util/Set;", "getCode$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetFallbackReasonByCodeContract {
    private final FallbackReasonCode code;
    private final Set<FallbackReason> fallbackReasons;

    public GetFallbackReasonByCodeContract(Set<FallbackReason> fallbackReasons, FallbackReasonCode code) {
        Intrinsics.checkNotNullParameter(fallbackReasons, "fallbackReasons");
        Intrinsics.checkNotNullParameter(code, "code");
        this.fallbackReasons = fallbackReasons;
        this.code = code;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetFallbackReasonByCodeContract copy$default(GetFallbackReasonByCodeContract getFallbackReasonByCodeContract, Set set, FallbackReasonCode fallbackReasonCode, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            set = getFallbackReasonByCodeContract.fallbackReasons;
        }
        if ((i2 & 2) != 0) {
            fallbackReasonCode = getFallbackReasonByCodeContract.code;
        }
        return getFallbackReasonByCodeContract.copy(set, fallbackReasonCode);
    }

    public final Set<FallbackReason> component1$RabbitAndroidSecureDelivery_release() {
        return this.fallbackReasons;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final FallbackReasonCode getCode() {
        return this.code;
    }

    public final GetFallbackReasonByCodeContract copy(Set<FallbackReason> fallbackReasons, FallbackReasonCode code) {
        Intrinsics.checkNotNullParameter(fallbackReasons, "fallbackReasons");
        Intrinsics.checkNotNullParameter(code, "code");
        return new GetFallbackReasonByCodeContract(fallbackReasons, code);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetFallbackReasonByCodeContract)) {
            return false;
        }
        GetFallbackReasonByCodeContract getFallbackReasonByCodeContract = (GetFallbackReasonByCodeContract) other;
        return Intrinsics.areEqual(this.fallbackReasons, getFallbackReasonByCodeContract.fallbackReasons) && this.code == getFallbackReasonByCodeContract.code;
    }

    public final FallbackReasonCode getCode$RabbitAndroidSecureDelivery_release() {
        return this.code;
    }

    public final Set<FallbackReason> getFallbackReasons$RabbitAndroidSecureDelivery_release() {
        return this.fallbackReasons;
    }

    public int hashCode() {
        return this.code.hashCode() + (this.fallbackReasons.hashCode() * 31);
    }

    public String toString() {
        return "GetFallbackReasonByCodeContract(fallbackReasons=" + this.fallbackReasons + ", code=" + this.code + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
