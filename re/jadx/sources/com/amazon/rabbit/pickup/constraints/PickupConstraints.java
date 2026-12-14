package com.amazon.rabbit.pickup.constraints;

import a.B$$ExternalSyntheticOutline0;
import androidx.collection.ArraySet$$ExternalSyntheticOutline0;
import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda4;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupConstraints.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u0007HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007HÆ\u0003J_\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007HÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/pickup/constraints/PickupConstraints;", "", "routeCode", "", "stagingPhase", "Lcom/amazon/rabbit/pickup/constraints/StagingPhase;", "stagingLocations", "", "Lcom/amazon/rabbit/pickup/constraints/StagingLocation;", "scanConstraints", "Lcom/amazon/rabbit/pickup/constraints/PickupScanConstraint;", "verificationConstraints", "Lcom/amazon/rabbit/pickup/constraints/VerificationConstraint;", "loadoutConstraints", "Lcom/amazon/rabbit/pickup/constraints/LoadoutConstraint;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/pickup/constraints/StagingPhase;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getRouteCode", "()Ljava/lang/String;", "getStagingPhase", "()Lcom/amazon/rabbit/pickup/constraints/StagingPhase;", "getStagingLocations", "()Ljava/util/List;", "getScanConstraints", "getVerificationConstraints", "getLoadoutConstraints", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PickupConstraints {
    private final List<LoadoutConstraint> loadoutConstraints;
    private final String routeCode;
    private final List<PickupScanConstraint> scanConstraints;
    private final List<StagingLocation> stagingLocations;
    private final StagingPhase stagingPhase;
    private final List<VerificationConstraint> verificationConstraints;

    public PickupConstraints() {
        this(null, null, null, null, null, null, 63, null);
    }

    public PickupConstraints(String str, StagingPhase stagingPhase, List<StagingLocation> stagingLocations, List<PickupScanConstraint> scanConstraints, List<VerificationConstraint> verificationConstraints, List<LoadoutConstraint> loadoutConstraints) {
        Intrinsics.checkNotNullParameter(stagingPhase, "stagingPhase");
        Intrinsics.checkNotNullParameter(stagingLocations, "stagingLocations");
        Intrinsics.checkNotNullParameter(scanConstraints, "scanConstraints");
        Intrinsics.checkNotNullParameter(verificationConstraints, "verificationConstraints");
        Intrinsics.checkNotNullParameter(loadoutConstraints, "loadoutConstraints");
        this.routeCode = str;
        this.stagingPhase = stagingPhase;
        this.stagingLocations = stagingLocations;
        this.scanConstraints = scanConstraints;
        this.verificationConstraints = verificationConstraints;
        this.loadoutConstraints = loadoutConstraints;
    }

    public /* synthetic */ PickupConstraints(String str, StagingPhase stagingPhase, List list, List list2, List list3, List list4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? StagingPhase.Unknown : stagingPhase, (i2 & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i2 & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2, (i2 & 16) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list3, (i2 & 32) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PickupConstraints copy$default(PickupConstraints pickupConstraints, String str, StagingPhase stagingPhase, List list, List list2, List list3, List list4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pickupConstraints.routeCode;
        }
        if ((i2 & 2) != 0) {
            stagingPhase = pickupConstraints.stagingPhase;
        }
        if ((i2 & 4) != 0) {
            list = pickupConstraints.stagingLocations;
        }
        if ((i2 & 8) != 0) {
            list2 = pickupConstraints.scanConstraints;
        }
        if ((i2 & 16) != 0) {
            list3 = pickupConstraints.verificationConstraints;
        }
        if ((i2 & 32) != 0) {
            list4 = pickupConstraints.loadoutConstraints;
        }
        List list5 = list3;
        List list6 = list4;
        return pickupConstraints.copy(str, stagingPhase, list, list2, list5, list6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRouteCode() {
        return this.routeCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StagingPhase getStagingPhase() {
        return this.stagingPhase;
    }

    public final List<StagingLocation> component3() {
        return this.stagingLocations;
    }

    public final List<PickupScanConstraint> component4() {
        return this.scanConstraints;
    }

    public final List<VerificationConstraint> component5() {
        return this.verificationConstraints;
    }

    public final List<LoadoutConstraint> component6() {
        return this.loadoutConstraints;
    }

    public final PickupConstraints copy(String routeCode, StagingPhase stagingPhase, List<StagingLocation> stagingLocations, List<PickupScanConstraint> scanConstraints, List<VerificationConstraint> verificationConstraints, List<LoadoutConstraint> loadoutConstraints) {
        Intrinsics.checkNotNullParameter(stagingPhase, "stagingPhase");
        Intrinsics.checkNotNullParameter(stagingLocations, "stagingLocations");
        Intrinsics.checkNotNullParameter(scanConstraints, "scanConstraints");
        Intrinsics.checkNotNullParameter(verificationConstraints, "verificationConstraints");
        Intrinsics.checkNotNullParameter(loadoutConstraints, "loadoutConstraints");
        return new PickupConstraints(routeCode, stagingPhase, stagingLocations, scanConstraints, verificationConstraints, loadoutConstraints);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupConstraints)) {
            return false;
        }
        PickupConstraints pickupConstraints = (PickupConstraints) other;
        return Intrinsics.areEqual(this.routeCode, pickupConstraints.routeCode) && this.stagingPhase == pickupConstraints.stagingPhase && Intrinsics.areEqual(this.stagingLocations, pickupConstraints.stagingLocations) && Intrinsics.areEqual(this.scanConstraints, pickupConstraints.scanConstraints) && Intrinsics.areEqual(this.verificationConstraints, pickupConstraints.verificationConstraints) && Intrinsics.areEqual(this.loadoutConstraints, pickupConstraints.loadoutConstraints);
    }

    public final List<LoadoutConstraint> getLoadoutConstraints() {
        return this.loadoutConstraints;
    }

    public final String getRouteCode() {
        return this.routeCode;
    }

    public final List<PickupScanConstraint> getScanConstraints() {
        return this.scanConstraints;
    }

    public final List<StagingLocation> getStagingLocations() {
        return this.stagingLocations;
    }

    public final StagingPhase getStagingPhase() {
        return this.stagingPhase;
    }

    public final List<VerificationConstraint> getVerificationConstraints() {
        return this.verificationConstraints;
    }

    public int hashCode() {
        String str = this.routeCode;
        return this.loadoutConstraints.hashCode() + B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((this.stagingPhase.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31, 31, this.stagingLocations), 31, this.scanConstraints), 31, this.verificationConstraints);
    }

    public String toString() {
        String str = this.routeCode;
        StagingPhase stagingPhase = this.stagingPhase;
        List<StagingLocation> list = this.stagingLocations;
        List<PickupScanConstraint> list2 = this.scanConstraints;
        List<VerificationConstraint> list3 = this.verificationConstraints;
        List<LoadoutConstraint> list4 = this.loadoutConstraints;
        StringBuilder sb = new StringBuilder("PickupConstraints(routeCode=");
        sb.append(str);
        sb.append(", stagingPhase=");
        sb.append(stagingPhase);
        sb.append(", stagingLocations=");
        IonBufferConfiguration$Builder$$ExternalSyntheticLambda4.m(sb, list, ", scanConstraints=", list2, ", verificationConstraints=");
        return ArraySet$$ExternalSyntheticOutline0.m(sb, list3, ", loadoutConstraints=", list4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
