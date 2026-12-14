package com.amazon.rabbit.android.business.ironhidehelpers.multidarepository;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnpairWithHelperStateMachineInput.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/business/ironhidehelpers/multidarepository/UnpairWithHelperStateMachineInput;", "", "driverShortSessionId", "", "<init>", "(Ljava/lang/String;)V", "getDriverShortSessionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UnpairWithHelperStateMachineInput {
    public static final int $stable = 0;
    private final String driverShortSessionId;

    public UnpairWithHelperStateMachineInput(String driverShortSessionId) {
        Intrinsics.checkNotNullParameter(driverShortSessionId, "driverShortSessionId");
        this.driverShortSessionId = driverShortSessionId;
    }

    public static /* synthetic */ UnpairWithHelperStateMachineInput copy$default(UnpairWithHelperStateMachineInput unpairWithHelperStateMachineInput, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = unpairWithHelperStateMachineInput.driverShortSessionId;
        }
        return unpairWithHelperStateMachineInput.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDriverShortSessionId() {
        return this.driverShortSessionId;
    }

    public final UnpairWithHelperStateMachineInput copy(String driverShortSessionId) {
        Intrinsics.checkNotNullParameter(driverShortSessionId, "driverShortSessionId");
        return new UnpairWithHelperStateMachineInput(driverShortSessionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UnpairWithHelperStateMachineInput) && Intrinsics.areEqual(this.driverShortSessionId, ((UnpairWithHelperStateMachineInput) other).driverShortSessionId);
    }

    public final String getDriverShortSessionId() {
        return this.driverShortSessionId;
    }

    public int hashCode() {
        return this.driverShortSessionId.hashCode();
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("UnpairWithHelperStateMachineInput(driverShortSessionId=", this.driverShortSessionId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
