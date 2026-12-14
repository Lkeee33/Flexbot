package com.amazon.rabbit.android.onroad.presentation.stopsummary;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: StopSummaryTreeAdapterDelegate.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/stopsummary/OneClickExitRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "showOneClickExit", "", "isTimerExpired", "<init>", "(ZZ)V", "getShowOneClickExit", "()Z", "isSameItemAs", "other", "", "component1", "component2", "copy", "equals", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OneClickExitRow implements TreeNodeValue {
    private final boolean isTimerExpired;
    private final boolean showOneClickExit;

    public OneClickExitRow(boolean z2, boolean z3) {
        this.showOneClickExit = z2;
        this.isTimerExpired = z3;
    }

    public static /* synthetic */ OneClickExitRow copy$default(OneClickExitRow oneClickExitRow, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = oneClickExitRow.showOneClickExit;
        }
        if ((i2 & 2) != 0) {
            z3 = oneClickExitRow.isTimerExpired;
        }
        return oneClickExitRow.copy(z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShowOneClickExit() {
        return this.showOneClickExit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsTimerExpired() {
        return this.isTimerExpired;
    }

    public final OneClickExitRow copy(boolean showOneClickExit, boolean isTimerExpired) {
        return new OneClickExitRow(showOneClickExit, isTimerExpired);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneClickExitRow)) {
            return false;
        }
        OneClickExitRow oneClickExitRow = (OneClickExitRow) other;
        return this.showOneClickExit == oneClickExitRow.showOneClickExit && this.isTimerExpired == oneClickExitRow.isTimerExpired;
    }

    public final boolean getShowOneClickExit() {
        return this.showOneClickExit;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isTimerExpired) + (Boolean.hashCode(this.showOneClickExit) * 31);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return equals(other);
    }

    public final boolean isTimerExpired() {
        return this.isTimerExpired;
    }

    public String toString() {
        return LMSigParameters$1$$ExternalSyntheticOutline0.m("OneClickExitRow(showOneClickExit=", ", isTimerExpired=", CrashDetailKeys.CLOSED_PARENTHESIS, this.showOneClickExit, this.isTimerExpired);
    }
}
