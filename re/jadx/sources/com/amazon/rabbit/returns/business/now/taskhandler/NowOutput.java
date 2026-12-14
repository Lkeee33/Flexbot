package com.amazon.rabbit.returns.business.now.taskhandler;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.gating.DebriefType;
import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NowTaskHandlerBuilder.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/returns/business/now/taskhandler/NowOutput;", "", "shouldValidateGeofence", "", ReturnsStateMachineInputProviderImpl.DEBRIEF_TYPE, "Lcom/amazon/rabbit/returns/business/gating/DebriefType;", "<init>", "(ZLcom/amazon/rabbit/returns/business/gating/DebriefType;)V", "getShouldValidateGeofence", "()Z", "setShouldValidateGeofence", "(Z)V", "getDebriefType", "()Lcom/amazon/rabbit/returns/business/gating/DebriefType;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NowOutput {
    private final DebriefType debriefType;
    private boolean shouldValidateGeofence;

    public NowOutput(boolean z2, DebriefType debriefType) {
        Intrinsics.checkNotNullParameter(debriefType, "debriefType");
        this.shouldValidateGeofence = z2;
        this.debriefType = debriefType;
    }

    public static /* synthetic */ NowOutput copy$default(NowOutput nowOutput, boolean z2, DebriefType debriefType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = nowOutput.shouldValidateGeofence;
        }
        if ((i2 & 2) != 0) {
            debriefType = nowOutput.debriefType;
        }
        return nowOutput.copy(z2, debriefType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShouldValidateGeofence() {
        return this.shouldValidateGeofence;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DebriefType getDebriefType() {
        return this.debriefType;
    }

    public final NowOutput copy(boolean shouldValidateGeofence, DebriefType debriefType) {
        Intrinsics.checkNotNullParameter(debriefType, "debriefType");
        return new NowOutput(shouldValidateGeofence, debriefType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NowOutput)) {
            return false;
        }
        NowOutput nowOutput = (NowOutput) other;
        return this.shouldValidateGeofence == nowOutput.shouldValidateGeofence && this.debriefType == nowOutput.debriefType;
    }

    public final DebriefType getDebriefType() {
        return this.debriefType;
    }

    public final boolean getShouldValidateGeofence() {
        return this.shouldValidateGeofence;
    }

    public int hashCode() {
        return this.debriefType.hashCode() + (Boolean.hashCode(this.shouldValidateGeofence) * 31);
    }

    public final void setShouldValidateGeofence(boolean z2) {
        this.shouldValidateGeofence = z2;
    }

    public String toString() {
        return "NowOutput(shouldValidateGeofence=" + this.shouldValidateGeofence + ", debriefType=" + this.debriefType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
