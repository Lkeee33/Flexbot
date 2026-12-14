package com.amazon.rabbit.android.routepause.presentation.fullscreenmodal;

import a.F$$ExternalSyntheticOutline1;
import a.F$$ExternalSyntheticOutline2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.routepause.models.EnforcementType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FullScreenModalContract.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/routepause/presentation/fullscreenmodal/SafetyAlertResult;", "", "hasUpdatedEnforcement", "", "enforcementType", "Lcom/amazon/rabbit/android/routepause/models/EnforcementType;", "enforcementStartTime", "", "enforcementEndTime", "<init>", "(ZLcom/amazon/rabbit/android/routepause/models/EnforcementType;JJ)V", "getHasUpdatedEnforcement", "()Z", "getEnforcementType", "()Lcom/amazon/rabbit/android/routepause/models/EnforcementType;", "getEnforcementStartTime", "()J", "getEnforcementEndTime", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidRoutePause_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SafetyAlertResult {
    private final long enforcementEndTime;
    private final long enforcementStartTime;
    private final EnforcementType enforcementType;
    private final boolean hasUpdatedEnforcement;

    public SafetyAlertResult(boolean z2, EnforcementType enforcementType, long j2, long j3) {
        Intrinsics.checkNotNullParameter(enforcementType, "enforcementType");
        this.hasUpdatedEnforcement = z2;
        this.enforcementType = enforcementType;
        this.enforcementStartTime = j2;
        this.enforcementEndTime = j3;
    }

    public static /* synthetic */ SafetyAlertResult copy$default(SafetyAlertResult safetyAlertResult, boolean z2, EnforcementType enforcementType, long j2, long j3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = safetyAlertResult.hasUpdatedEnforcement;
        }
        if ((i2 & 2) != 0) {
            enforcementType = safetyAlertResult.enforcementType;
        }
        if ((i2 & 4) != 0) {
            j2 = safetyAlertResult.enforcementStartTime;
        }
        if ((i2 & 8) != 0) {
            j3 = safetyAlertResult.enforcementEndTime;
        }
        long j4 = j3;
        return safetyAlertResult.copy(z2, enforcementType, j2, j4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasUpdatedEnforcement() {
        return this.hasUpdatedEnforcement;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EnforcementType getEnforcementType() {
        return this.enforcementType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getEnforcementStartTime() {
        return this.enforcementStartTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getEnforcementEndTime() {
        return this.enforcementEndTime;
    }

    public final SafetyAlertResult copy(boolean hasUpdatedEnforcement, EnforcementType enforcementType, long enforcementStartTime, long enforcementEndTime) {
        Intrinsics.checkNotNullParameter(enforcementType, "enforcementType");
        return new SafetyAlertResult(hasUpdatedEnforcement, enforcementType, enforcementStartTime, enforcementEndTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SafetyAlertResult)) {
            return false;
        }
        SafetyAlertResult safetyAlertResult = (SafetyAlertResult) other;
        return this.hasUpdatedEnforcement == safetyAlertResult.hasUpdatedEnforcement && this.enforcementType == safetyAlertResult.enforcementType && this.enforcementStartTime == safetyAlertResult.enforcementStartTime && this.enforcementEndTime == safetyAlertResult.enforcementEndTime;
    }

    public final long getEnforcementEndTime() {
        return this.enforcementEndTime;
    }

    public final long getEnforcementStartTime() {
        return this.enforcementStartTime;
    }

    public final EnforcementType getEnforcementType() {
        return this.enforcementType;
    }

    public final boolean getHasUpdatedEnforcement() {
        return this.hasUpdatedEnforcement;
    }

    public int hashCode() {
        return Long.hashCode(this.enforcementEndTime) + F$$ExternalSyntheticOutline1.m((this.enforcementType.hashCode() + (Boolean.hashCode(this.hasUpdatedEnforcement) * 31)) * 31, 31, this.enforcementStartTime);
    }

    public String toString() {
        boolean z2 = this.hasUpdatedEnforcement;
        EnforcementType enforcementType = this.enforcementType;
        long j2 = this.enforcementStartTime;
        long j3 = this.enforcementEndTime;
        StringBuilder sb = new StringBuilder("SafetyAlertResult(hasUpdatedEnforcement=");
        sb.append(z2);
        sb.append(", enforcementType=");
        sb.append(enforcementType);
        sb.append(", enforcementStartTime=");
        sb.append(j2);
        return F$$ExternalSyntheticOutline2.m(j3, ", enforcementEndTime=", CrashDetailKeys.CLOSED_PARENTHESIS, sb);
    }
}
