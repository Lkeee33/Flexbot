package com.amazon.rabbit.android.onroad.core.packages;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageTreeRows.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/packages/ServicesRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "parcelId", "", "services", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getParcelId", "()Ljava/lang/String;", "getServices", "()Ljava/util/List;", "isSameItemAs", "", "other", "", "component1", "component2", "copy", "equals", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ServicesRow implements TreeNodeValue {
    private final String parcelId;
    private final List<String> services;

    public ServicesRow(String parcelId, List<String> services) {
        Intrinsics.checkNotNullParameter(parcelId, "parcelId");
        Intrinsics.checkNotNullParameter(services, "services");
        this.parcelId = parcelId;
        this.services = services;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServicesRow copy$default(ServicesRow servicesRow, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = servicesRow.parcelId;
        }
        if ((i2 & 2) != 0) {
            list = servicesRow.services;
        }
        return servicesRow.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParcelId() {
        return this.parcelId;
    }

    public final List<String> component2() {
        return this.services;
    }

    public final ServicesRow copy(String parcelId, List<String> services) {
        Intrinsics.checkNotNullParameter(parcelId, "parcelId");
        Intrinsics.checkNotNullParameter(services, "services");
        return new ServicesRow(parcelId, services);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServicesRow)) {
            return false;
        }
        ServicesRow servicesRow = (ServicesRow) other;
        return Intrinsics.areEqual(this.parcelId, servicesRow.parcelId) && Intrinsics.areEqual(this.services, servicesRow.services);
    }

    public final String getParcelId() {
        return this.parcelId;
    }

    public final List<String> getServices() {
        return this.services;
    }

    public int hashCode() {
        return this.services.hashCode() + (this.parcelId.hashCode() * 31);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof ServicesRow) && Intrinsics.areEqual(this.parcelId, ((ServicesRow) other).parcelId);
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("ServicesRow(parcelId=", this.parcelId, ", services=", CrashDetailKeys.CLOSED_PARENTHESIS, this.services);
    }
}
