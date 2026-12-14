package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility;

import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.StyleRes;
import com.amazon.rabbit.android.data.unifieddeliveryservices.ServiceType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UdsTreeRows.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/utility/UdsDeliveryServiceRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "packageId", "", "name", "serviceType", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceType;", "textAppearance", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceType;I)V", "getPackageId", "()Ljava/lang/String;", "getName", "getServiceType", "()Lcom/amazon/rabbit/android/data/unifieddeliveryservices/ServiceType;", "getTextAppearance", "()I", "isSameItemAs", "", "other", "", "component1", "component2", "component3", "component4", "copy", "equals", "hashCode", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UdsDeliveryServiceRow implements TreeNodeValue {
    private final String name;
    private final String packageId;
    private final ServiceType serviceType;
    private final int textAppearance;

    public UdsDeliveryServiceRow(String packageId, String name, ServiceType serviceType, @StyleRes int i2) {
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        this.packageId = packageId;
        this.name = name;
        this.serviceType = serviceType;
        this.textAppearance = i2;
    }

    public static /* synthetic */ UdsDeliveryServiceRow copy$default(UdsDeliveryServiceRow udsDeliveryServiceRow, String str, String str2, ServiceType serviceType, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = udsDeliveryServiceRow.packageId;
        }
        if ((i3 & 2) != 0) {
            str2 = udsDeliveryServiceRow.name;
        }
        if ((i3 & 4) != 0) {
            serviceType = udsDeliveryServiceRow.serviceType;
        }
        if ((i3 & 8) != 0) {
            i2 = udsDeliveryServiceRow.textAppearance;
        }
        return udsDeliveryServiceRow.copy(str, str2, serviceType, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageId() {
        return this.packageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ServiceType getServiceType() {
        return this.serviceType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTextAppearance() {
        return this.textAppearance;
    }

    public final UdsDeliveryServiceRow copy(String packageId, String name, ServiceType serviceType, @StyleRes int textAppearance) {
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        return new UdsDeliveryServiceRow(packageId, name, serviceType, textAppearance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UdsDeliveryServiceRow)) {
            return false;
        }
        UdsDeliveryServiceRow udsDeliveryServiceRow = (UdsDeliveryServiceRow) other;
        return Intrinsics.areEqual(this.packageId, udsDeliveryServiceRow.packageId) && Intrinsics.areEqual(this.name, udsDeliveryServiceRow.name) && this.serviceType == udsDeliveryServiceRow.serviceType && this.textAppearance == udsDeliveryServiceRow.textAppearance;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPackageId() {
        return this.packageId;
    }

    public final ServiceType getServiceType() {
        return this.serviceType;
    }

    public final int getTextAppearance() {
        return this.textAppearance;
    }

    public int hashCode() {
        return Integer.hashCode(this.textAppearance) + ((this.serviceType.hashCode() + c$$ExternalSyntheticOutline0.m(this.packageId.hashCode() * 31, 31, this.name)) * 31);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!(other instanceof UdsDeliveryServiceRow)) {
            return false;
        }
        UdsDeliveryServiceRow udsDeliveryServiceRow = (UdsDeliveryServiceRow) other;
        return Intrinsics.areEqual(this.packageId, udsDeliveryServiceRow.packageId) && Intrinsics.areEqual(this.name, udsDeliveryServiceRow.name);
    }

    public String toString() {
        String str = this.packageId;
        String str2 = this.name;
        ServiceType serviceType = this.serviceType;
        int i2 = this.textAppearance;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("UdsDeliveryServiceRow(packageId=", str, ", name=", str2, ", serviceType=");
        sbM.append(serviceType);
        sbM.append(", textAppearance=");
        sbM.append(i2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
