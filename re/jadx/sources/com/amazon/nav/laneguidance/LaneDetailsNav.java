package com.amazon.nav.laneguidance;

import a.D$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.guidance.data.DriverGuidanceStateMachineDataSynchronizer;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LaneDetailsNav.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/nav/laneguidance/LaneDetailsNav;", "", DriverGuidanceStateMachineDataSynchronizer.DRIVER_GUIDANCE_STATE_MACHINE_PATH, "Lcom/amazon/nav/laneguidance/LaneManeuverTypeNav;", "index", "", "possible", "", "<init>", "(Lcom/amazon/nav/laneguidance/LaneManeuverTypeNav;ILjava/util/List;)V", "getGuidance", "()Lcom/amazon/nav/laneguidance/LaneManeuverTypeNav;", "getIndex", "()I", "getPossible", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LaneDetailsNav {
    private final LaneManeuverTypeNav guidance;
    private final int index;
    private final List<LaneManeuverTypeNav> possible;

    /* JADX WARN: Multi-variable type inference failed */
    public LaneDetailsNav(LaneManeuverTypeNav laneManeuverTypeNav, int i2, List<? extends LaneManeuverTypeNav> possible) {
        Intrinsics.checkNotNullParameter(possible, "possible");
        this.guidance = laneManeuverTypeNav;
        this.index = i2;
        this.possible = possible;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LaneDetailsNav copy$default(LaneDetailsNav laneDetailsNav, LaneManeuverTypeNav laneManeuverTypeNav, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            laneManeuverTypeNav = laneDetailsNav.guidance;
        }
        if ((i3 & 2) != 0) {
            i2 = laneDetailsNav.index;
        }
        if ((i3 & 4) != 0) {
            list = laneDetailsNav.possible;
        }
        return laneDetailsNav.copy(laneManeuverTypeNav, i2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LaneManeuverTypeNav getGuidance() {
        return this.guidance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    public final List<LaneManeuverTypeNav> component3() {
        return this.possible;
    }

    public final LaneDetailsNav copy(LaneManeuverTypeNav guidance, int index, List<? extends LaneManeuverTypeNav> possible) {
        Intrinsics.checkNotNullParameter(possible, "possible");
        return new LaneDetailsNav(guidance, index, possible);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LaneDetailsNav)) {
            return false;
        }
        LaneDetailsNav laneDetailsNav = (LaneDetailsNav) other;
        return this.guidance == laneDetailsNav.guidance && this.index == laneDetailsNav.index && Intrinsics.areEqual(this.possible, laneDetailsNav.possible);
    }

    public final LaneManeuverTypeNav getGuidance() {
        return this.guidance;
    }

    public final int getIndex() {
        return this.index;
    }

    public final List<LaneManeuverTypeNav> getPossible() {
        return this.possible;
    }

    public int hashCode() {
        LaneManeuverTypeNav laneManeuverTypeNav = this.guidance;
        return this.possible.hashCode() + F$$ExternalSyntheticOutline0.m(this.index, (laneManeuverTypeNav == null ? 0 : laneManeuverTypeNav.hashCode()) * 31, 31);
    }

    public String toString() {
        LaneManeuverTypeNav laneManeuverTypeNav = this.guidance;
        int i2 = this.index;
        List<LaneManeuverTypeNav> list = this.possible;
        StringBuilder sb = new StringBuilder("LaneDetailsNav(guidance=");
        sb.append(laneManeuverTypeNav);
        sb.append(", index=");
        sb.append(i2);
        sb.append(", possible=");
        return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
