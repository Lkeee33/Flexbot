package com.amazon.rds.filterchipcontainer;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rds.filterchip.RDSFilterChip;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RDSFilterChipContainer.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rds/filterchipcontainer/InternalFilterChip;", "", "label", "", "rdsFilterChipType", "Lcom/amazon/rds/filterchip/RDSFilterChip$FilterChipType;", "<init>", "(Ljava/lang/String;Lcom/amazon/rds/filterchip/RDSFilterChip$FilterChipType;)V", "getLabel", "()Ljava/lang/String;", "getRdsFilterChipType", "()Lcom/amazon/rds/filterchip/RDSFilterChip$FilterChipType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InternalFilterChip {
    private final String label;
    private final RDSFilterChip.FilterChipType rdsFilterChipType;

    public InternalFilterChip(String label, RDSFilterChip.FilterChipType rdsFilterChipType) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(rdsFilterChipType, "rdsFilterChipType");
        this.label = label;
        this.rdsFilterChipType = rdsFilterChipType;
    }

    public static /* synthetic */ InternalFilterChip copy$default(InternalFilterChip internalFilterChip, String str, RDSFilterChip.FilterChipType filterChipType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = internalFilterChip.label;
        }
        if ((i2 & 2) != 0) {
            filterChipType = internalFilterChip.rdsFilterChipType;
        }
        return internalFilterChip.copy(str, filterChipType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RDSFilterChip.FilterChipType getRdsFilterChipType() {
        return this.rdsFilterChipType;
    }

    public final InternalFilterChip copy(String label, RDSFilterChip.FilterChipType rdsFilterChipType) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(rdsFilterChipType, "rdsFilterChipType");
        return new InternalFilterChip(label, rdsFilterChipType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InternalFilterChip)) {
            return false;
        }
        InternalFilterChip internalFilterChip = (InternalFilterChip) other;
        return Intrinsics.areEqual(this.label, internalFilterChip.label) && this.rdsFilterChipType == internalFilterChip.rdsFilterChipType;
    }

    public final String getLabel() {
        return this.label;
    }

    public final RDSFilterChip.FilterChipType getRdsFilterChipType() {
        return this.rdsFilterChipType;
    }

    public int hashCode() {
        return this.rdsFilterChipType.hashCode() + (this.label.hashCode() * 31);
    }

    public String toString() {
        return "InternalFilterChip(label=" + this.label + ", rdsFilterChipType=" + this.rdsFilterChipType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
