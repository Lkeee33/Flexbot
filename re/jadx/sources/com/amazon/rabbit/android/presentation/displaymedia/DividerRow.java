package com.amazon.rabbit.android.presentation.displaymedia;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.meridian.divider.MeridianDivider;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayMediaTreeRows.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/displaymedia/DividerRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", MetricsConfigurationConstants.SIZE_KEY, "Lcom/amazon/meridian/divider/MeridianDivider$Size;", "<init>", "(Lcom/amazon/meridian/divider/MeridianDivider$Size;)V", "getSize", "()Lcom/amazon/meridian/divider/MeridianDivider$Size;", "isSameItemAs", "", "other", "", "component1", "copy", "equals", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DividerRow implements TreeNodeValue {
    public static final int $stable = 0;
    private final MeridianDivider.Size size;

    public DividerRow(MeridianDivider.Size size) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.size = size;
    }

    public static /* synthetic */ DividerRow copy$default(DividerRow dividerRow, MeridianDivider.Size size, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            size = dividerRow.size;
        }
        return dividerRow.copy(size);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MeridianDivider.Size getSize() {
        return this.size;
    }

    public final DividerRow copy(MeridianDivider.Size size) {
        Intrinsics.checkNotNullParameter(size, "size");
        return new DividerRow(size);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DividerRow) && this.size == ((DividerRow) other).size;
    }

    public final MeridianDivider.Size getSize() {
        return this.size;
    }

    public int hashCode() {
        return this.size.hashCode();
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof DividerRow) && this.size == ((DividerRow) other).size;
    }

    public String toString() {
        return "DividerRow(size=" + this.size + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
