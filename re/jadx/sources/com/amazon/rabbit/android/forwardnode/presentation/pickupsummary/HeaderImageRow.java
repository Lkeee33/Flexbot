package com.amazon.rabbit.android.forwardnode.presentation.pickupsummary;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupSummaryTreeRows.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/pickupsummary/HeaderImageRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "imageRes", "", "<init>", "(I)V", "getImageRes", "()I", "isSameItemAs", "", "other", "", "component1", "copy", "equals", "hashCode", "toString", "", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HeaderImageRow implements TreeNodeValue {
    private final int imageRes;

    public HeaderImageRow(int i2) {
        this.imageRes = i2;
    }

    public static /* synthetic */ HeaderImageRow copy$default(HeaderImageRow headerImageRow, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = headerImageRow.imageRes;
        }
        return headerImageRow.copy(i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getImageRes() {
        return this.imageRes;
    }

    public final HeaderImageRow copy(int imageRes) {
        return new HeaderImageRow(imageRes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof HeaderImageRow) && this.imageRes == ((HeaderImageRow) other).imageRes;
    }

    public final int getImageRes() {
        return this.imageRes;
    }

    public int hashCode() {
        return Integer.hashCode(this.imageRes);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof HeaderImageRow) && this.imageRes == ((HeaderImageRow) other).imageRes;
    }

    public String toString() {
        return Transition$$ExternalSyntheticLambda2.m(this.imageRes, "HeaderImageRow(imageRes=", CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
