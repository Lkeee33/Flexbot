package com.amazon.rabbit.activityhub.rewards.model;

import a.Z$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsDetails.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/TierDetail;", "", "tier", "", "nameId", "summaryId", "details", "", "Lcom/amazon/rabbit/activityhub/rewards/model/DetailItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTier", "()Ljava/lang/String;", "getNameId", "getSummaryId", "getDetails", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TierDetail {
    public static final int $stable = 8;
    private final List<DetailItem> details;
    private final String nameId;
    private final String summaryId;
    private final String tier;

    public TierDetail(String tier, String str, String str2, List<DetailItem> details) {
        Intrinsics.checkNotNullParameter(tier, "tier");
        Intrinsics.checkNotNullParameter(details, "details");
        this.tier = tier;
        this.nameId = str;
        this.summaryId = str2;
        this.details = details;
    }

    public /* synthetic */ TierDetail(String str, String str2, String str3, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TierDetail copy$default(TierDetail tierDetail, String str, String str2, String str3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = tierDetail.tier;
        }
        if ((i2 & 2) != 0) {
            str2 = tierDetail.nameId;
        }
        if ((i2 & 4) != 0) {
            str3 = tierDetail.summaryId;
        }
        if ((i2 & 8) != 0) {
            list = tierDetail.details;
        }
        return tierDetail.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTier() {
        return this.tier;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNameId() {
        return this.nameId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSummaryId() {
        return this.summaryId;
    }

    public final List<DetailItem> component4() {
        return this.details;
    }

    public final TierDetail copy(String tier, String nameId, String summaryId, List<DetailItem> details) {
        Intrinsics.checkNotNullParameter(tier, "tier");
        Intrinsics.checkNotNullParameter(details, "details");
        return new TierDetail(tier, nameId, summaryId, details);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TierDetail)) {
            return false;
        }
        TierDetail tierDetail = (TierDetail) other;
        return Intrinsics.areEqual(this.tier, tierDetail.tier) && Intrinsics.areEqual(this.nameId, tierDetail.nameId) && Intrinsics.areEqual(this.summaryId, tierDetail.summaryId) && Intrinsics.areEqual(this.details, tierDetail.details);
    }

    public final List<DetailItem> getDetails() {
        return this.details;
    }

    public final String getNameId() {
        return this.nameId;
    }

    public final String getSummaryId() {
        return this.summaryId;
    }

    public final String getTier() {
        return this.tier;
    }

    public int hashCode() {
        int iHashCode = this.tier.hashCode() * 31;
        String str = this.nameId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.summaryId;
        return this.details.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.tier;
        String str2 = this.nameId;
        return Z$$ExternalSyntheticOutline0.m(this.summaryId, ", details=", CrashDetailKeys.CLOSED_PARENTHESIS, MetricSchema$$ExternalSyntheticOutline2.m("TierDetail(tier=", str, ", nameId=", str2, ", summaryId="), this.details);
    }
}
