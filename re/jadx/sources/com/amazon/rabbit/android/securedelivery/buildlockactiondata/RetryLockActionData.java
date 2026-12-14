package com.amazon.rabbit.android.securedelivery.buildlockactiondata;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.securedelivery.customview.SecureDeliveryNotification;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuildLockActionDataTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÀ\u0003¢\u0006\u0002\b\u0013J-\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/RetryLockActionData;", "", "lockActionMessage", "", "lockActionInProgressMessage", "retryNote", "Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryNotification;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryNotification;)V", "getLockActionMessage$RabbitAndroidSecureDelivery_release", "()Ljava/lang/String;", "getLockActionInProgressMessage$RabbitAndroidSecureDelivery_release", "getRetryNote$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryNotification;", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "component3", "component3$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RetryLockActionData {
    private final String lockActionInProgressMessage;
    private final String lockActionMessage;
    private final SecureDeliveryNotification retryNote;

    public RetryLockActionData() {
        this(null, null, null, 7, null);
    }

    public RetryLockActionData(String str, String str2, SecureDeliveryNotification secureDeliveryNotification) {
        this.lockActionMessage = str;
        this.lockActionInProgressMessage = str2;
        this.retryNote = secureDeliveryNotification;
    }

    public /* synthetic */ RetryLockActionData(String str, String str2, SecureDeliveryNotification secureDeliveryNotification, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : secureDeliveryNotification);
    }

    public static /* synthetic */ RetryLockActionData copy$default(RetryLockActionData retryLockActionData, String str, String str2, SecureDeliveryNotification secureDeliveryNotification, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = retryLockActionData.lockActionMessage;
        }
        if ((i2 & 2) != 0) {
            str2 = retryLockActionData.lockActionInProgressMessage;
        }
        if ((i2 & 4) != 0) {
            secureDeliveryNotification = retryLockActionData.retryNote;
        }
        return retryLockActionData.copy(str, str2, secureDeliveryNotification);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getLockActionMessage() {
        return this.lockActionMessage;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getLockActionInProgressMessage() {
        return this.lockActionInProgressMessage;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final SecureDeliveryNotification getRetryNote() {
        return this.retryNote;
    }

    public final RetryLockActionData copy(String lockActionMessage, String lockActionInProgressMessage, SecureDeliveryNotification retryNote) {
        return new RetryLockActionData(lockActionMessage, lockActionInProgressMessage, retryNote);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RetryLockActionData)) {
            return false;
        }
        RetryLockActionData retryLockActionData = (RetryLockActionData) other;
        return Intrinsics.areEqual(this.lockActionMessage, retryLockActionData.lockActionMessage) && Intrinsics.areEqual(this.lockActionInProgressMessage, retryLockActionData.lockActionInProgressMessage) && Intrinsics.areEqual(this.retryNote, retryLockActionData.retryNote);
    }

    public final String getLockActionInProgressMessage$RabbitAndroidSecureDelivery_release() {
        return this.lockActionInProgressMessage;
    }

    public final String getLockActionMessage$RabbitAndroidSecureDelivery_release() {
        return this.lockActionMessage;
    }

    public final SecureDeliveryNotification getRetryNote$RabbitAndroidSecureDelivery_release() {
        return this.retryNote;
    }

    public int hashCode() {
        String str = this.lockActionMessage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lockActionInProgressMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        SecureDeliveryNotification secureDeliveryNotification = this.retryNote;
        return iHashCode2 + (secureDeliveryNotification != null ? secureDeliveryNotification.hashCode() : 0);
    }

    public String toString() {
        String str = this.lockActionMessage;
        String str2 = this.lockActionInProgressMessage;
        SecureDeliveryNotification secureDeliveryNotification = this.retryNote;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("RetryLockActionData(lockActionMessage=", str, ", lockActionInProgressMessage=", str2, ", retryNote=");
        sbM.append(secureDeliveryNotification);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
