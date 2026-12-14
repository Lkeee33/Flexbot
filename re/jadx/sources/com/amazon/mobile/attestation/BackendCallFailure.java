package com.amazon.mobile.attestation;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttestationStageEvent.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ0\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/amazon/mobile/attestation/BackendCallFailure;", "", "reason", "", "status", "", EzetapConstants.CODE, "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getReason", "()Ljava/lang/String;", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCode", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/amazon/mobile/attestation/BackendCallFailure;", "equals", "", "other", "hashCode", "toString", "AppAttestation-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BackendCallFailure {
    private final Integer code;
    private final String reason;
    private final Integer status;

    public BackendCallFailure(String reason, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.reason = reason;
        this.status = num;
        this.code = num2;
    }

    public static /* synthetic */ BackendCallFailure copy$default(BackendCallFailure backendCallFailure, String str, Integer num, Integer num2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = backendCallFailure.reason;
        }
        if ((i2 & 2) != 0) {
            num = backendCallFailure.status;
        }
        if ((i2 & 4) != 0) {
            num2 = backendCallFailure.code;
        }
        return backendCallFailure.copy(str, num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getCode() {
        return this.code;
    }

    public final BackendCallFailure copy(String reason, Integer status, Integer code) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new BackendCallFailure(reason, status, code);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackendCallFailure)) {
            return false;
        }
        BackendCallFailure backendCallFailure = (BackendCallFailure) other;
        return Intrinsics.areEqual(this.reason, backendCallFailure.reason) && Intrinsics.areEqual(this.status, backendCallFailure.status) && Intrinsics.areEqual(this.code, backendCallFailure.code);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final String getReason() {
        return this.reason;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = this.reason.hashCode() * 31;
        Integer num = this.status;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.code;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        String str = this.reason;
        Integer num = this.status;
        Integer num2 = this.code;
        StringBuilder sb = new StringBuilder("BackendCallFailure(reason=");
        sb.append(str);
        sb.append(", status=");
        sb.append(num);
        sb.append(", code=");
        return Transition$$ExternalSyntheticLambda2.m(sb, num2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
