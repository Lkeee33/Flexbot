package com.amazon.rabbit.android.keyforbusiness.lockbox.eligibilitycheck;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckLockboxEligibilityTaskInput.kt */
/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/eligibilitycheck/CheckLockboxEligibilityTaskInput;", "", "stopId", "", "hasSecureAccess", "", "<init>", "(Ljava/lang/String;Z)V", "getStopId", "()Ljava/lang/String;", "getHasSecureAccess", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CheckLockboxEligibilityTaskInput {
    public static final int $stable = 0;
    private final boolean hasSecureAccess;
    private final String stopId;

    public CheckLockboxEligibilityTaskInput(String stopId, boolean z2) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        this.stopId = stopId;
        this.hasSecureAccess = z2;
    }

    public static /* synthetic */ CheckLockboxEligibilityTaskInput copy$default(CheckLockboxEligibilityTaskInput checkLockboxEligibilityTaskInput, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = checkLockboxEligibilityTaskInput.stopId;
        }
        if ((i2 & 2) != 0) {
            z2 = checkLockboxEligibilityTaskInput.hasSecureAccess;
        }
        return checkLockboxEligibilityTaskInput.copy(str, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasSecureAccess() {
        return this.hasSecureAccess;
    }

    public final CheckLockboxEligibilityTaskInput copy(String stopId, boolean hasSecureAccess) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        return new CheckLockboxEligibilityTaskInput(stopId, hasSecureAccess);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckLockboxEligibilityTaskInput)) {
            return false;
        }
        CheckLockboxEligibilityTaskInput checkLockboxEligibilityTaskInput = (CheckLockboxEligibilityTaskInput) other;
        return Intrinsics.areEqual(this.stopId, checkLockboxEligibilityTaskInput.stopId) && this.hasSecureAccess == checkLockboxEligibilityTaskInput.hasSecureAccess;
    }

    public final boolean getHasSecureAccess() {
        return this.hasSecureAccess;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public int hashCode() {
        return Boolean.hashCode(this.hasSecureAccess) + (this.stopId.hashCode() * 31);
    }

    public String toString() {
        return FloatFloatMap$$ExternalSyntheticOutline1.m("CheckLockboxEligibilityTaskInput(stopId=", this.stopId, ", hasSecureAccess=", CrashDetailKeys.CLOSED_PARENTHESIS, this.hasSecureAccess);
    }
}
