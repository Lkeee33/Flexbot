package com.amazon.rabbit.android.securedelivery.performsecuredeliverystep;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformSecureDeliveryStepContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverystep/PerformSecureDeliveryStepAction;", "", "type", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverystep/PerformSecureDeliveryStepActionType;", "message", "", "<init>", "(Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverystep/PerformSecureDeliveryStepActionType;Ljava/lang/String;)V", "getType", "()Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverystep/PerformSecureDeliveryStepActionType;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PerformSecureDeliveryStepAction {
    private final String message;
    private final PerformSecureDeliveryStepActionType type;

    public PerformSecureDeliveryStepAction(PerformSecureDeliveryStepActionType type, String message) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        this.type = type;
        this.message = message;
    }

    public static /* synthetic */ PerformSecureDeliveryStepAction copy$default(PerformSecureDeliveryStepAction performSecureDeliveryStepAction, PerformSecureDeliveryStepActionType performSecureDeliveryStepActionType, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            performSecureDeliveryStepActionType = performSecureDeliveryStepAction.type;
        }
        if ((i2 & 2) != 0) {
            str = performSecureDeliveryStepAction.message;
        }
        return performSecureDeliveryStepAction.copy(performSecureDeliveryStepActionType, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PerformSecureDeliveryStepActionType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final PerformSecureDeliveryStepAction copy(PerformSecureDeliveryStepActionType type, String message) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        return new PerformSecureDeliveryStepAction(type, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerformSecureDeliveryStepAction)) {
            return false;
        }
        PerformSecureDeliveryStepAction performSecureDeliveryStepAction = (PerformSecureDeliveryStepAction) other;
        return this.type == performSecureDeliveryStepAction.type && Intrinsics.areEqual(this.message, performSecureDeliveryStepAction.message);
    }

    public final String getMessage() {
        return this.message;
    }

    public final PerformSecureDeliveryStepActionType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.message.hashCode() + (this.type.hashCode() * 31);
    }

    public String toString() {
        return "PerformSecureDeliveryStepAction(type=" + this.type + ", message=" + this.message + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
