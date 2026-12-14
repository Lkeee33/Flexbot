package com.amazon.rabbit.activityhub.standingsV3.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StandingsImpact.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/model/StandingsImpact;", "", "contentKey", "", ExtendedNewsfeedRow.ICON, "impactType", "Lcom/amazon/rabbit/activityhub/standingsV3/model/ImpactType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/standingsV3/model/ImpactType;)V", "getContentKey", "()Ljava/lang/String;", "getIcon", "getImpactType", "()Lcom/amazon/rabbit/activityhub/standingsV3/model/ImpactType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StandingsImpact {
    public static final int $stable = 0;
    private final String contentKey;
    private final String icon;
    private final ImpactType impactType;

    public StandingsImpact(String contentKey, String str, ImpactType impactType) {
        Intrinsics.checkNotNullParameter(contentKey, "contentKey");
        this.contentKey = contentKey;
        this.icon = str;
        this.impactType = impactType;
    }

    public static /* synthetic */ StandingsImpact copy$default(StandingsImpact standingsImpact, String str, String str2, ImpactType impactType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = standingsImpact.contentKey;
        }
        if ((i2 & 2) != 0) {
            str2 = standingsImpact.icon;
        }
        if ((i2 & 4) != 0) {
            impactType = standingsImpact.impactType;
        }
        return standingsImpact.copy(str, str2, impactType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContentKey() {
        return this.contentKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ImpactType getImpactType() {
        return this.impactType;
    }

    public final StandingsImpact copy(String contentKey, String icon, ImpactType impactType) {
        Intrinsics.checkNotNullParameter(contentKey, "contentKey");
        return new StandingsImpact(contentKey, icon, impactType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandingsImpact)) {
            return false;
        }
        StandingsImpact standingsImpact = (StandingsImpact) other;
        return Intrinsics.areEqual(this.contentKey, standingsImpact.contentKey) && Intrinsics.areEqual(this.icon, standingsImpact.icon) && this.impactType == standingsImpact.impactType;
    }

    public final String getContentKey() {
        return this.contentKey;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final ImpactType getImpactType() {
        return this.impactType;
    }

    public int hashCode() {
        int iHashCode = this.contentKey.hashCode() * 31;
        String str = this.icon;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ImpactType impactType = this.impactType;
        return iHashCode2 + (impactType != null ? impactType.hashCode() : 0);
    }

    public String toString() {
        String str = this.contentKey;
        String str2 = this.icon;
        ImpactType impactType = this.impactType;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("StandingsImpact(contentKey=", str, ", icon=", str2, ", impactType=");
        sbM.append(impactType);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
