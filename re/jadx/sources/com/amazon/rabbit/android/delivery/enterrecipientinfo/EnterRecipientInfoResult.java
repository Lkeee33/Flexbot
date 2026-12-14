package com.amazon.rabbit.android.delivery.enterrecipientinfo;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterRecipientInfoContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/delivery/enterrecipientinfo/EnterRecipientInfoResult;", "", "action", "Lcom/amazon/rabbit/android/delivery/enterrecipientinfo/EnterRecipientInfoAction;", "recipientInfo", "", "<init>", "(Lcom/amazon/rabbit/android/delivery/enterrecipientinfo/EnterRecipientInfoAction;Ljava/lang/String;)V", "getAction", "()Lcom/amazon/rabbit/android/delivery/enterrecipientinfo/EnterRecipientInfoAction;", "getRecipientInfo", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EnterRecipientInfoResult {
    private final EnterRecipientInfoAction action;
    private final String recipientInfo;

    public EnterRecipientInfoResult(EnterRecipientInfoAction action, String str) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
        this.recipientInfo = str;
    }

    public /* synthetic */ EnterRecipientInfoResult(EnterRecipientInfoAction enterRecipientInfoAction, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(enterRecipientInfoAction, (i2 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ EnterRecipientInfoResult copy$default(EnterRecipientInfoResult enterRecipientInfoResult, EnterRecipientInfoAction enterRecipientInfoAction, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            enterRecipientInfoAction = enterRecipientInfoResult.action;
        }
        if ((i2 & 2) != 0) {
            str = enterRecipientInfoResult.recipientInfo;
        }
        return enterRecipientInfoResult.copy(enterRecipientInfoAction, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EnterRecipientInfoAction getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRecipientInfo() {
        return this.recipientInfo;
    }

    public final EnterRecipientInfoResult copy(EnterRecipientInfoAction action, String recipientInfo) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new EnterRecipientInfoResult(action, recipientInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnterRecipientInfoResult)) {
            return false;
        }
        EnterRecipientInfoResult enterRecipientInfoResult = (EnterRecipientInfoResult) other;
        return this.action == enterRecipientInfoResult.action && Intrinsics.areEqual(this.recipientInfo, enterRecipientInfoResult.recipientInfo);
    }

    public final EnterRecipientInfoAction getAction() {
        return this.action;
    }

    public final String getRecipientInfo() {
        return this.recipientInfo;
    }

    public int hashCode() {
        int iHashCode = this.action.hashCode() * 31;
        String str = this.recipientInfo;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "EnterRecipientInfoResult(action=" + this.action + ", recipientInfo=" + this.recipientInfo + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
