package com.amazon.rabbit.android.accessinformation.accessdialog;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.blockextension.taskhandlers.CompareAgainstSntpTimeTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessModels.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/accessdialog/OneClickExitInfo;", "", "timerMessage", "", CompareAgainstSntpTimeTask.IS_EXPIRED_OUTPUT_KEY, "", "<init>", "(Ljava/lang/String;Z)V", "getTimerMessage", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OneClickExitInfo {
    public static final int $stable = 0;
    private final boolean isExpired;
    private final String timerMessage;

    public OneClickExitInfo(String timerMessage, boolean z2) {
        Intrinsics.checkNotNullParameter(timerMessage, "timerMessage");
        this.timerMessage = timerMessage;
        this.isExpired = z2;
    }

    public static /* synthetic */ OneClickExitInfo copy$default(OneClickExitInfo oneClickExitInfo, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = oneClickExitInfo.timerMessage;
        }
        if ((i2 & 2) != 0) {
            z2 = oneClickExitInfo.isExpired;
        }
        return oneClickExitInfo.copy(str, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTimerMessage() {
        return this.timerMessage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsExpired() {
        return this.isExpired;
    }

    public final OneClickExitInfo copy(String timerMessage, boolean isExpired) {
        Intrinsics.checkNotNullParameter(timerMessage, "timerMessage");
        return new OneClickExitInfo(timerMessage, isExpired);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneClickExitInfo)) {
            return false;
        }
        OneClickExitInfo oneClickExitInfo = (OneClickExitInfo) other;
        return Intrinsics.areEqual(this.timerMessage, oneClickExitInfo.timerMessage) && this.isExpired == oneClickExitInfo.isExpired;
    }

    public final String getTimerMessage() {
        return this.timerMessage;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isExpired) + (this.timerMessage.hashCode() * 31);
    }

    public final boolean isExpired() {
        return this.isExpired;
    }

    public String toString() {
        return FloatFloatMap$$ExternalSyntheticOutline1.m("OneClickExitInfo(timerMessage=", this.timerMessage, ", isExpired=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isExpired);
    }
}
