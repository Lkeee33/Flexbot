package com.amazon.rabbit.android.pod.util;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: PhotoOnNonDeliveryUtil.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/pod/util/PONDEligibilityResult;", "", "isEnabled", "", "disabledReason", "Lcom/amazon/rabbit/android/pod/util/PONDDisabledReason;", "<init>", "(ZLcom/amazon/rabbit/android/pod/util/PONDDisabledReason;)V", "()Z", "getDisabledReason", "()Lcom/amazon/rabbit/android/pod/util/PONDDisabledReason;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PONDEligibilityResult {
    private final PONDDisabledReason disabledReason;
    private final boolean isEnabled;

    public PONDEligibilityResult(boolean z2, PONDDisabledReason pONDDisabledReason) {
        this.isEnabled = z2;
        this.disabledReason = pONDDisabledReason;
    }

    public static /* synthetic */ PONDEligibilityResult copy$default(PONDEligibilityResult pONDEligibilityResult, boolean z2, PONDDisabledReason pONDDisabledReason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = pONDEligibilityResult.isEnabled;
        }
        if ((i2 & 2) != 0) {
            pONDDisabledReason = pONDEligibilityResult.disabledReason;
        }
        return pONDEligibilityResult.copy(z2, pONDDisabledReason);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PONDDisabledReason getDisabledReason() {
        return this.disabledReason;
    }

    public final PONDEligibilityResult copy(boolean isEnabled, PONDDisabledReason disabledReason) {
        return new PONDEligibilityResult(isEnabled, disabledReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PONDEligibilityResult)) {
            return false;
        }
        PONDEligibilityResult pONDEligibilityResult = (PONDEligibilityResult) other;
        return this.isEnabled == pONDEligibilityResult.isEnabled && this.disabledReason == pONDEligibilityResult.disabledReason;
    }

    public final PONDDisabledReason getDisabledReason() {
        return this.disabledReason;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isEnabled) * 31;
        PONDDisabledReason pONDDisabledReason = this.disabledReason;
        return iHashCode + (pONDDisabledReason == null ? 0 : pONDDisabledReason.hashCode());
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public String toString() {
        return "PONDEligibilityResult(isEnabled=" + this.isEnabled + ", disabledReason=" + this.disabledReason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
