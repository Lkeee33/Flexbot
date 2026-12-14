package com.amazon.rabbit.android.onroad.navigation;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: NavigateToLocationContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/onroad/navigation/NavigateToLocationResult;", "", "tbtSkipped", "", "returnToStation", "<init>", "(ZZ)V", "getTbtSkipped$RabbitAndroidOnRoad_release", "()Z", "getReturnToStation$RabbitAndroidOnRoad_release", "component1", "component1$RabbitAndroidOnRoad_release", "component2", "component2$RabbitAndroidOnRoad_release", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NavigateToLocationResult {
    private final boolean returnToStation;
    private final boolean tbtSkipped;

    public NavigateToLocationResult(boolean z2, boolean z3) {
        this.tbtSkipped = z2;
        this.returnToStation = z3;
    }

    public /* synthetic */ NavigateToLocationResult(boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, (i2 & 2) != 0 ? false : z3);
    }

    public static /* synthetic */ NavigateToLocationResult copy$default(NavigateToLocationResult navigateToLocationResult, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = navigateToLocationResult.tbtSkipped;
        }
        if ((i2 & 2) != 0) {
            z3 = navigateToLocationResult.returnToStation;
        }
        return navigateToLocationResult.copy(z2, z3);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
    public final boolean getTbtSkipped() {
        return this.tbtSkipped;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidOnRoad_release, reason: from getter */
    public final boolean getReturnToStation() {
        return this.returnToStation;
    }

    public final NavigateToLocationResult copy(boolean tbtSkipped, boolean returnToStation) {
        return new NavigateToLocationResult(tbtSkipped, returnToStation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigateToLocationResult)) {
            return false;
        }
        NavigateToLocationResult navigateToLocationResult = (NavigateToLocationResult) other;
        return this.tbtSkipped == navigateToLocationResult.tbtSkipped && this.returnToStation == navigateToLocationResult.returnToStation;
    }

    public final boolean getReturnToStation$RabbitAndroidOnRoad_release() {
        return this.returnToStation;
    }

    public final boolean getTbtSkipped$RabbitAndroidOnRoad_release() {
        return this.tbtSkipped;
    }

    public int hashCode() {
        return Boolean.hashCode(this.returnToStation) + (Boolean.hashCode(this.tbtSkipped) * 31);
    }

    public String toString() {
        return LMSigParameters$1$$ExternalSyntheticOutline0.m("NavigateToLocationResult(tbtSkipped=", ", returnToStation=", CrashDetailKeys.CLOSED_PARENTHESIS, this.tbtSkipped, this.returnToStation);
    }
}
