package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.overview;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OverviewContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0012J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0014J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÀ\u0003¢\u0006\u0004\b\u0018\u0010\u000fJ>\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewResources;", "", "descTextOne", "", "descTextTwo", "descTextThree", "shouldShowDisclaimer", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getDescTextOne$RabbitDriverToVehicle_Android_release", "()Ljava/lang/String;", "getDescTextTwo$RabbitDriverToVehicle_Android_release", "getDescTextThree$RabbitDriverToVehicle_Android_release", "getShouldShowDisclaimer$RabbitDriverToVehicle_Android_release", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component1$RabbitDriverToVehicle_Android_release", "component2", "component2$RabbitDriverToVehicle_Android_release", "component3", "component3$RabbitDriverToVehicle_Android_release", "component4", "component4$RabbitDriverToVehicle_Android_release", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewResources;", "equals", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OverviewResources {
    public static final int $stable = 0;
    private final String descTextOne;
    private final String descTextThree;
    private final String descTextTwo;
    private final Boolean shouldShowDisclaimer;

    public OverviewResources(String str, String str2, String str3, Boolean bool) {
        this.descTextOne = str;
        this.descTextTwo = str2;
        this.descTextThree = str3;
        this.shouldShowDisclaimer = bool;
    }

    public static /* synthetic */ OverviewResources copy$default(OverviewResources overviewResources, String str, String str2, String str3, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = overviewResources.descTextOne;
        }
        if ((i2 & 2) != 0) {
            str2 = overviewResources.descTextTwo;
        }
        if ((i2 & 4) != 0) {
            str3 = overviewResources.descTextThree;
        }
        if ((i2 & 8) != 0) {
            bool = overviewResources.shouldShowDisclaimer;
        }
        return overviewResources.copy(str, str2, str3, bool);
    }

    /* JADX INFO: renamed from: component1$RabbitDriverToVehicle_Android_release, reason: from getter */
    public final String getDescTextOne() {
        return this.descTextOne;
    }

    /* JADX INFO: renamed from: component2$RabbitDriverToVehicle_Android_release, reason: from getter */
    public final String getDescTextTwo() {
        return this.descTextTwo;
    }

    /* JADX INFO: renamed from: component3$RabbitDriverToVehicle_Android_release, reason: from getter */
    public final String getDescTextThree() {
        return this.descTextThree;
    }

    /* JADX INFO: renamed from: component4$RabbitDriverToVehicle_Android_release, reason: from getter */
    public final Boolean getShouldShowDisclaimer() {
        return this.shouldShowDisclaimer;
    }

    public final OverviewResources copy(String descTextOne, String descTextTwo, String descTextThree, Boolean shouldShowDisclaimer) {
        return new OverviewResources(descTextOne, descTextTwo, descTextThree, shouldShowDisclaimer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverviewResources)) {
            return false;
        }
        OverviewResources overviewResources = (OverviewResources) other;
        return Intrinsics.areEqual(this.descTextOne, overviewResources.descTextOne) && Intrinsics.areEqual(this.descTextTwo, overviewResources.descTextTwo) && Intrinsics.areEqual(this.descTextThree, overviewResources.descTextThree) && Intrinsics.areEqual(this.shouldShowDisclaimer, overviewResources.shouldShowDisclaimer);
    }

    public final String getDescTextOne$RabbitDriverToVehicle_Android_release() {
        return this.descTextOne;
    }

    public final String getDescTextThree$RabbitDriverToVehicle_Android_release() {
        return this.descTextThree;
    }

    public final String getDescTextTwo$RabbitDriverToVehicle_Android_release() {
        return this.descTextTwo;
    }

    public final Boolean getShouldShowDisclaimer$RabbitDriverToVehicle_Android_release() {
        return this.shouldShowDisclaimer;
    }

    public int hashCode() {
        String str = this.descTextOne;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.descTextTwo;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.descTextThree;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.shouldShowDisclaimer;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        String str = this.descTextOne;
        String str2 = this.descTextTwo;
        String str3 = this.descTextThree;
        Boolean bool = this.shouldShowDisclaimer;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("OverviewResources(descTextOne=", str, ", descTextTwo=", str2, ", descTextThree=");
        sbM.append(str3);
        sbM.append(", shouldShowDisclaimer=");
        sbM.append(bool);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
