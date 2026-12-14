package com.amazon.rabbit.android.thirdpartylockers.model.hes;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HesValidateLockerModels.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/ValidateLockerResponse;", "", "requestId", "", "reason", "Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Reason;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Reason;)V", "getRequestId", "()Ljava/lang/String;", "getReason", "()Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Reason;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ValidateLockerResponse {
    private final Reason reason;
    private final String requestId;

    public ValidateLockerResponse(String requestId, Reason reason) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.requestId = requestId;
        this.reason = reason;
    }

    public /* synthetic */ ValidateLockerResponse(String str, Reason reason, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : reason);
    }

    public static /* synthetic */ ValidateLockerResponse copy$default(ValidateLockerResponse validateLockerResponse, String str, Reason reason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = validateLockerResponse.requestId;
        }
        if ((i2 & 2) != 0) {
            reason = validateLockerResponse.reason;
        }
        return validateLockerResponse.copy(str, reason);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Reason getReason() {
        return this.reason;
    }

    public final ValidateLockerResponse copy(String requestId, Reason reason) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        return new ValidateLockerResponse(requestId, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidateLockerResponse)) {
            return false;
        }
        ValidateLockerResponse validateLockerResponse = (ValidateLockerResponse) other;
        return Intrinsics.areEqual(this.requestId, validateLockerResponse.requestId) && Intrinsics.areEqual(this.reason, validateLockerResponse.reason);
    }

    public final Reason getReason() {
        return this.reason;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public int hashCode() {
        int iHashCode = this.requestId.hashCode() * 31;
        Reason reason = this.reason;
        return iHashCode + (reason == null ? 0 : reason.hashCode());
    }

    public String toString() {
        return "ValidateLockerResponse(requestId=" + this.requestId + ", reason=" + this.reason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
