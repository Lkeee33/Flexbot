package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.serviceschecklist;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility.UdsDeliveryServiceRow;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UdsChecklistTreeRows.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/serviceschecklist/UdsChecklistDeliveryServiceRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "packageId", "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPackageId", "()Ljava/lang/String;", "getName", "isSameItemAs", "", "other", "", "component1", "component2", "copy", "equals", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UdsChecklistDeliveryServiceRow implements TreeNodeValue {
    private final String name;
    private final String packageId;

    public UdsChecklistDeliveryServiceRow(String packageId, String name) {
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        Intrinsics.checkNotNullParameter(name, "name");
        this.packageId = packageId;
        this.name = name;
    }

    public static /* synthetic */ UdsChecklistDeliveryServiceRow copy$default(UdsChecklistDeliveryServiceRow udsChecklistDeliveryServiceRow, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = udsChecklistDeliveryServiceRow.packageId;
        }
        if ((i2 & 2) != 0) {
            str2 = udsChecklistDeliveryServiceRow.name;
        }
        return udsChecklistDeliveryServiceRow.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageId() {
        return this.packageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final UdsChecklistDeliveryServiceRow copy(String packageId, String name) {
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        Intrinsics.checkNotNullParameter(name, "name");
        return new UdsChecklistDeliveryServiceRow(packageId, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UdsChecklistDeliveryServiceRow)) {
            return false;
        }
        UdsChecklistDeliveryServiceRow udsChecklistDeliveryServiceRow = (UdsChecklistDeliveryServiceRow) other;
        return Intrinsics.areEqual(this.packageId, udsChecklistDeliveryServiceRow.packageId) && Intrinsics.areEqual(this.name, udsChecklistDeliveryServiceRow.name);
    }

    public final String getName() {
        return this.name;
    }

    public final String getPackageId() {
        return this.packageId;
    }

    public int hashCode() {
        return this.name.hashCode() + (this.packageId.hashCode() * 31);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!(other instanceof UdsDeliveryServiceRow)) {
            return false;
        }
        UdsDeliveryServiceRow udsDeliveryServiceRow = (UdsDeliveryServiceRow) other;
        return Intrinsics.areEqual(this.packageId, udsDeliveryServiceRow.getPackageId()) && Intrinsics.areEqual(this.name, udsDeliveryServiceRow.getName());
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("UdsChecklistDeliveryServiceRow(packageId=", this.packageId, ", name=", this.name, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
