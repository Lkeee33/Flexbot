package com.amazon.rabbit.android.securedelivery.buildlockactiondata;

import a.D$$ExternalSyntheticOutline1;
import a.G$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.parser.CLElement$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.securedelivery.customview.SecureDeliveryMedia;
import com.amazon.rabbit.android.securedelivery.performsecuredeliverylockaction.PerformSecureDeliveryLockActionContract;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuildLockActionDataTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001dJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u001fJ\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b!J\u0016\u0010\"\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÀ\u0003¢\u0006\u0002\b#J\u0012\u0010$\u001a\u0004\u0018\u00010\u000bHÀ\u0003¢\u0006\u0004\b%\u0010\u0018J\u0010\u0010&\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b'J\u0010\u0010(\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b)Jh\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010+J\u0014\u0010,\u001a\u00020\u000b2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020/HÖ\u0081\u0004J\n\u00100\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0016\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013¨\u00061"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/InitLockActionData;", "", "lockActionMedia", "Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMedia;", "lockActionMessage", "", "lockActionSubMessage", "lockActionInstructions", "", "Lcom/amazon/rabbit/android/securedelivery/performsecuredeliverylockaction/PerformSecureDeliveryLockActionContract$LockActionInstructions;", "lockActionInstructionsEnabled", "", "lockActionInProgressMessage", "lockActionCompletedMessage", "<init>", "(Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMedia;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getLockActionMedia$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMedia;", "getLockActionMessage$RabbitAndroidSecureDelivery_release", "()Ljava/lang/String;", "getLockActionSubMessage$RabbitAndroidSecureDelivery_release", "getLockActionInstructions$RabbitAndroidSecureDelivery_release", "()Ljava/util/List;", "getLockActionInstructionsEnabled$RabbitAndroidSecureDelivery_release", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLockActionInProgressMessage$RabbitAndroidSecureDelivery_release", "getLockActionCompletedMessage$RabbitAndroidSecureDelivery_release", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "component3", "component3$RabbitAndroidSecureDelivery_release", "component4", "component4$RabbitAndroidSecureDelivery_release", "component5", "component5$RabbitAndroidSecureDelivery_release", "component6", "component6$RabbitAndroidSecureDelivery_release", "component7", "component7$RabbitAndroidSecureDelivery_release", "copy", "(Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMedia;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/InitLockActionData;", "equals", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InitLockActionData {
    private final String lockActionCompletedMessage;
    private final String lockActionInProgressMessage;
    private final List<PerformSecureDeliveryLockActionContract.LockActionInstructions> lockActionInstructions;
    private final Boolean lockActionInstructionsEnabled;
    private final SecureDeliveryMedia lockActionMedia;
    private final String lockActionMessage;
    private final String lockActionSubMessage;

    public InitLockActionData() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public InitLockActionData(SecureDeliveryMedia secureDeliveryMedia, String str, String str2, List<PerformSecureDeliveryLockActionContract.LockActionInstructions> list, Boolean bool, String str3, String str4) {
        this.lockActionMedia = secureDeliveryMedia;
        this.lockActionMessage = str;
        this.lockActionSubMessage = str2;
        this.lockActionInstructions = list;
        this.lockActionInstructionsEnabled = bool;
        this.lockActionInProgressMessage = str3;
        this.lockActionCompletedMessage = str4;
    }

    public /* synthetic */ InitLockActionData(SecureDeliveryMedia secureDeliveryMedia, String str, String str2, List list, Boolean bool, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : secureDeliveryMedia, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : list, (i2 & 16) != 0 ? null : bool, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : str4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InitLockActionData copy$default(InitLockActionData initLockActionData, SecureDeliveryMedia secureDeliveryMedia, String str, String str2, List list, Boolean bool, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            secureDeliveryMedia = initLockActionData.lockActionMedia;
        }
        if ((i2 & 2) != 0) {
            str = initLockActionData.lockActionMessage;
        }
        if ((i2 & 4) != 0) {
            str2 = initLockActionData.lockActionSubMessage;
        }
        if ((i2 & 8) != 0) {
            list = initLockActionData.lockActionInstructions;
        }
        if ((i2 & 16) != 0) {
            bool = initLockActionData.lockActionInstructionsEnabled;
        }
        if ((i2 & 32) != 0) {
            str3 = initLockActionData.lockActionInProgressMessage;
        }
        if ((i2 & 64) != 0) {
            str4 = initLockActionData.lockActionCompletedMessage;
        }
        String str5 = str3;
        String str6 = str4;
        Boolean bool2 = bool;
        String str7 = str2;
        return initLockActionData.copy(secureDeliveryMedia, str, str7, list, bool2, str5, str6);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final SecureDeliveryMedia getLockActionMedia() {
        return this.lockActionMedia;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getLockActionMessage() {
        return this.lockActionMessage;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getLockActionSubMessage() {
        return this.lockActionSubMessage;
    }

    public final List<PerformSecureDeliveryLockActionContract.LockActionInstructions> component4$RabbitAndroidSecureDelivery_release() {
        return this.lockActionInstructions;
    }

    /* JADX INFO: renamed from: component5$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final Boolean getLockActionInstructionsEnabled() {
        return this.lockActionInstructionsEnabled;
    }

    /* JADX INFO: renamed from: component6$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getLockActionInProgressMessage() {
        return this.lockActionInProgressMessage;
    }

    /* JADX INFO: renamed from: component7$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getLockActionCompletedMessage() {
        return this.lockActionCompletedMessage;
    }

    public final InitLockActionData copy(SecureDeliveryMedia lockActionMedia, String lockActionMessage, String lockActionSubMessage, List<PerformSecureDeliveryLockActionContract.LockActionInstructions> lockActionInstructions, Boolean lockActionInstructionsEnabled, String lockActionInProgressMessage, String lockActionCompletedMessage) {
        return new InitLockActionData(lockActionMedia, lockActionMessage, lockActionSubMessage, lockActionInstructions, lockActionInstructionsEnabled, lockActionInProgressMessage, lockActionCompletedMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitLockActionData)) {
            return false;
        }
        InitLockActionData initLockActionData = (InitLockActionData) other;
        return Intrinsics.areEqual(this.lockActionMedia, initLockActionData.lockActionMedia) && Intrinsics.areEqual(this.lockActionMessage, initLockActionData.lockActionMessage) && Intrinsics.areEqual(this.lockActionSubMessage, initLockActionData.lockActionSubMessage) && Intrinsics.areEqual(this.lockActionInstructions, initLockActionData.lockActionInstructions) && Intrinsics.areEqual(this.lockActionInstructionsEnabled, initLockActionData.lockActionInstructionsEnabled) && Intrinsics.areEqual(this.lockActionInProgressMessage, initLockActionData.lockActionInProgressMessage) && Intrinsics.areEqual(this.lockActionCompletedMessage, initLockActionData.lockActionCompletedMessage);
    }

    public final String getLockActionCompletedMessage$RabbitAndroidSecureDelivery_release() {
        return this.lockActionCompletedMessage;
    }

    public final String getLockActionInProgressMessage$RabbitAndroidSecureDelivery_release() {
        return this.lockActionInProgressMessage;
    }

    public final List<PerformSecureDeliveryLockActionContract.LockActionInstructions> getLockActionInstructions$RabbitAndroidSecureDelivery_release() {
        return this.lockActionInstructions;
    }

    public final Boolean getLockActionInstructionsEnabled$RabbitAndroidSecureDelivery_release() {
        return this.lockActionInstructionsEnabled;
    }

    public final SecureDeliveryMedia getLockActionMedia$RabbitAndroidSecureDelivery_release() {
        return this.lockActionMedia;
    }

    public final String getLockActionMessage$RabbitAndroidSecureDelivery_release() {
        return this.lockActionMessage;
    }

    public final String getLockActionSubMessage$RabbitAndroidSecureDelivery_release() {
        return this.lockActionSubMessage;
    }

    public int hashCode() {
        SecureDeliveryMedia secureDeliveryMedia = this.lockActionMedia;
        int iHashCode = (secureDeliveryMedia == null ? 0 : secureDeliveryMedia.hashCode()) * 31;
        String str = this.lockActionMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lockActionSubMessage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<PerformSecureDeliveryLockActionContract.LockActionInstructions> list = this.lockActionInstructions;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.lockActionInstructionsEnabled;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.lockActionInProgressMessage;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lockActionCompletedMessage;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        SecureDeliveryMedia secureDeliveryMedia = this.lockActionMedia;
        String str = this.lockActionMessage;
        String str2 = this.lockActionSubMessage;
        List<PerformSecureDeliveryLockActionContract.LockActionInstructions> list = this.lockActionInstructions;
        Boolean bool = this.lockActionInstructionsEnabled;
        String str3 = this.lockActionInProgressMessage;
        String str4 = this.lockActionCompletedMessage;
        StringBuilder sb = new StringBuilder("InitLockActionData(lockActionMedia=");
        sb.append(secureDeliveryMedia);
        sb.append(", lockActionMessage=");
        sb.append(str);
        sb.append(", lockActionSubMessage=");
        D$$ExternalSyntheticOutline1.m(str2, ", lockActionInstructions=", ", lockActionInstructionsEnabled=", sb, list);
        CLElement$$ExternalSyntheticOutline0.m(bool, ", lockActionInProgressMessage=", str3, ", lockActionCompletedMessage=", sb);
        return G$$ExternalSyntheticOutline0.m(sb, str4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
