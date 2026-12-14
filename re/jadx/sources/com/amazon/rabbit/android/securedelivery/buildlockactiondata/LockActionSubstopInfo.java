package com.amazon.rabbit.android.securedelivery.buildlockactiondata;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuildLockActionDataTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionSubstopInfo;", "", "stopId", "", "<init>", "(Ljava/lang/String;)V", "getStopId$RabbitAndroidSecureDelivery_release", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockActionSubstopInfo {
    private final String stopId;

    /* JADX WARN: Multi-variable type inference failed */
    public LockActionSubstopInfo() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public LockActionSubstopInfo(String str) {
        this.stopId = str;
    }

    public /* synthetic */ LockActionSubstopInfo(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str);
    }

    public static /* synthetic */ LockActionSubstopInfo copy$default(LockActionSubstopInfo lockActionSubstopInfo, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = lockActionSubstopInfo.stopId;
        }
        return lockActionSubstopInfo.copy(str);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    public final LockActionSubstopInfo copy(String stopId) {
        return new LockActionSubstopInfo(stopId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LockActionSubstopInfo) && Intrinsics.areEqual(this.stopId, ((LockActionSubstopInfo) other).stopId);
    }

    public final String getStopId$RabbitAndroidSecureDelivery_release() {
        return this.stopId;
    }

    public int hashCode() {
        String str = this.stopId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("LockActionSubstopInfo(stopId=", this.stopId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
