package com.amazon.nav.maneuver;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManeuverUpdate.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/nav/maneuver/ManeuverUpdate;", "", "remainingManeuvers", "", "Lcom/amazon/nav/maneuver/Maneuver;", "maneuver", "<init>", "(Ljava/util/List;Lcom/amazon/nav/maneuver/Maneuver;)V", "getRemainingManeuvers", "()Ljava/util/List;", "getManeuver", "()Lcom/amazon/nav/maneuver/Maneuver;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ManeuverUpdate {
    private final Maneuver maneuver;
    private final List<Maneuver> remainingManeuvers;

    public ManeuverUpdate(List<Maneuver> remainingManeuvers, Maneuver maneuver) {
        Intrinsics.checkNotNullParameter(remainingManeuvers, "remainingManeuvers");
        this.remainingManeuvers = remainingManeuvers;
        this.maneuver = maneuver;
    }

    public /* synthetic */ ManeuverUpdate(List list, Maneuver maneuver, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? (Maneuver) CollectionsKt___CollectionsKt.firstOrNull(list) : maneuver);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ManeuverUpdate copy$default(ManeuverUpdate maneuverUpdate, List list, Maneuver maneuver, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = maneuverUpdate.remainingManeuvers;
        }
        if ((i2 & 2) != 0) {
            maneuver = maneuverUpdate.maneuver;
        }
        return maneuverUpdate.copy(list, maneuver);
    }

    public final List<Maneuver> component1() {
        return this.remainingManeuvers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Maneuver getManeuver() {
        return this.maneuver;
    }

    public final ManeuverUpdate copy(List<Maneuver> remainingManeuvers, Maneuver maneuver) {
        Intrinsics.checkNotNullParameter(remainingManeuvers, "remainingManeuvers");
        return new ManeuverUpdate(remainingManeuvers, maneuver);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManeuverUpdate)) {
            return false;
        }
        ManeuverUpdate maneuverUpdate = (ManeuverUpdate) other;
        return Intrinsics.areEqual(this.remainingManeuvers, maneuverUpdate.remainingManeuvers) && Intrinsics.areEqual(this.maneuver, maneuverUpdate.maneuver);
    }

    public final Maneuver getManeuver() {
        return this.maneuver;
    }

    public final List<Maneuver> getRemainingManeuvers() {
        return this.remainingManeuvers;
    }

    public int hashCode() {
        int iHashCode = this.remainingManeuvers.hashCode() * 31;
        Maneuver maneuver = this.maneuver;
        return iHashCode + (maneuver == null ? 0 : maneuver.hashCode());
    }

    public String toString() {
        return "ManeuverUpdate(remainingManeuvers=" + this.remainingManeuvers + ", maneuver=" + this.maneuver + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
