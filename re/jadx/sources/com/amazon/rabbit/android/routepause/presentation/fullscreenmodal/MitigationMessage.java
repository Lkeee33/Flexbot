package com.amazon.rabbit.android.routepause.presentation.fullscreenmodal;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: FullScreenModalInteractor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/routepause/presentation/fullscreenmodal/MitigationMessage;", "", "shouldMitigate", "", "endTime", "", "<init>", "(ZJ)V", "getShouldMitigate", "()Z", "getEndTime", "()J", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidRoutePause_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MitigationMessage {
    private final long endTime;
    private final boolean shouldMitigate;

    public MitigationMessage(boolean z2, long j2) {
        this.shouldMitigate = z2;
        this.endTime = j2;
    }

    public static /* synthetic */ MitigationMessage copy$default(MitigationMessage mitigationMessage, boolean z2, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = mitigationMessage.shouldMitigate;
        }
        if ((i2 & 2) != 0) {
            j2 = mitigationMessage.endTime;
        }
        return mitigationMessage.copy(z2, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShouldMitigate() {
        return this.shouldMitigate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    public final MitigationMessage copy(boolean shouldMitigate, long endTime) {
        return new MitigationMessage(shouldMitigate, endTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MitigationMessage)) {
            return false;
        }
        MitigationMessage mitigationMessage = (MitigationMessage) other;
        return this.shouldMitigate == mitigationMessage.shouldMitigate && this.endTime == mitigationMessage.endTime;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final boolean getShouldMitigate() {
        return this.shouldMitigate;
    }

    public int hashCode() {
        return Long.hashCode(this.endTime) + (Boolean.hashCode(this.shouldMitigate) * 31);
    }

    public String toString() {
        return "MitigationMessage(shouldMitigate=" + this.shouldMitigate + ", endTime=" + this.endTime + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
