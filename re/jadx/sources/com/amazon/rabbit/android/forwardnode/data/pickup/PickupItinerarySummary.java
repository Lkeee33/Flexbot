package com.amazon.rabbit.android.forwardnode.data.pickup;

import a.B$$ExternalSyntheticOutline0;
import androidx.collection.ArraySet$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupItinerarySummary.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0003JA\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/data/pickup/PickupItinerarySummary;", "", "stopKey", "", "subHeader", "containers", "", "Lcom/amazon/rabbit/android/forwardnode/data/pickup/MMotPickupContainer;", "oversizedPackages", "Lcom/amazon/rabbit/android/forwardnode/data/pickup/MMotPickupPackage;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getStopKey", "()Ljava/lang/String;", "getSubHeader", "getContainers", "()Ljava/util/List;", "getOversizedPackages", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PickupItinerarySummary {
    private final List<MMotPickupContainer> containers;
    private final List<MMotPickupPackage> oversizedPackages;
    private final String stopKey;
    private final String subHeader;

    public PickupItinerarySummary() {
        this(null, null, null, null, 15, null);
    }

    public PickupItinerarySummary(String str, String str2, List<MMotPickupContainer> containers, List<MMotPickupPackage> oversizedPackages) {
        Intrinsics.checkNotNullParameter(containers, "containers");
        Intrinsics.checkNotNullParameter(oversizedPackages, "oversizedPackages");
        this.stopKey = str;
        this.subHeader = str2;
        this.containers = containers;
        this.oversizedPackages = oversizedPackages;
    }

    public /* synthetic */ PickupItinerarySummary(String str, String str2, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i2 & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PickupItinerarySummary copy$default(PickupItinerarySummary pickupItinerarySummary, String str, String str2, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pickupItinerarySummary.stopKey;
        }
        if ((i2 & 2) != 0) {
            str2 = pickupItinerarySummary.subHeader;
        }
        if ((i2 & 4) != 0) {
            list = pickupItinerarySummary.containers;
        }
        if ((i2 & 8) != 0) {
            list2 = pickupItinerarySummary.oversizedPackages;
        }
        return pickupItinerarySummary.copy(str, str2, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopKey() {
        return this.stopKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubHeader() {
        return this.subHeader;
    }

    public final List<MMotPickupContainer> component3() {
        return this.containers;
    }

    public final List<MMotPickupPackage> component4() {
        return this.oversizedPackages;
    }

    public final PickupItinerarySummary copy(String stopKey, String subHeader, List<MMotPickupContainer> containers, List<MMotPickupPackage> oversizedPackages) {
        Intrinsics.checkNotNullParameter(containers, "containers");
        Intrinsics.checkNotNullParameter(oversizedPackages, "oversizedPackages");
        return new PickupItinerarySummary(stopKey, subHeader, containers, oversizedPackages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupItinerarySummary)) {
            return false;
        }
        PickupItinerarySummary pickupItinerarySummary = (PickupItinerarySummary) other;
        return Intrinsics.areEqual(this.stopKey, pickupItinerarySummary.stopKey) && Intrinsics.areEqual(this.subHeader, pickupItinerarySummary.subHeader) && Intrinsics.areEqual(this.containers, pickupItinerarySummary.containers) && Intrinsics.areEqual(this.oversizedPackages, pickupItinerarySummary.oversizedPackages);
    }

    public final List<MMotPickupContainer> getContainers() {
        return this.containers;
    }

    public final List<MMotPickupPackage> getOversizedPackages() {
        return this.oversizedPackages;
    }

    public final String getStopKey() {
        return this.stopKey;
    }

    public final String getSubHeader() {
        return this.subHeader;
    }

    public int hashCode() {
        String str = this.stopKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subHeader;
        return this.oversizedPackages.hashCode() + B$$ExternalSyntheticOutline0.m((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.containers);
    }

    public String toString() {
        String str = this.stopKey;
        String str2 = this.subHeader;
        return ArraySet$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("PickupItinerarySummary(stopKey=", str, ", subHeader=", str2, ", containers="), this.containers, ", oversizedPackages=", this.oversizedPackages, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
