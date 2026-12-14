package com.amazon.rabbit.activityhub.standings.model;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.transportstops.model.StopRiskStatus;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderStanding.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001#B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÂ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JI\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/activityhub/standings/model/ProviderStanding;", "", "lastUpdatedTimestamp", "", "nextStandingBucket", "Lcom/amazon/rabbit/activityhub/standings/model/ProviderStanding$StandingBucket;", "standingBucket", "standingName", "standingPosition", "", "standingChange", "Lcom/amazon/rabbit/activityhub/standings/model/StandingChange;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/activityhub/standings/model/ProviderStanding$StandingBucket;Lcom/amazon/rabbit/activityhub/standings/model/ProviderStanding$StandingBucket;Ljava/lang/String;ILcom/amazon/rabbit/activityhub/standings/model/StandingChange;)V", "getNextStandingBucket", "()Lcom/amazon/rabbit/activityhub/standings/model/ProviderStanding$StandingBucket;", "getStandingBucket", "getStandingName", "()Ljava/lang/String;", "getStandingPosition", "()I", "getStandingChange", "()Lcom/amazon/rabbit/activityhub/standings/model/StandingChange;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "StandingBucket", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ProviderStanding {
    public static final int $stable = 0;
    private final String lastUpdatedTimestamp;
    private final StandingBucket nextStandingBucket;
    private final StandingBucket standingBucket;
    private final StandingChange standingChange;
    private final String standingName;
    private final int standingPosition;

    /* JADX INFO: compiled from: ProviderStanding.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/activityhub/standings/model/ProviderStanding$StandingBucket;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_AVAILABLE", StopRiskStatus.AT_RISK, "GOOD", "GREAT", "FANTASTIC", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum StandingBucket {
        NOT_AVAILABLE,
        AT_RISK,
        GOOD,
        GREAT,
        FANTASTIC;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<StandingBucket> getEntries() {
            return $ENTRIES;
        }
    }

    public ProviderStanding(String lastUpdatedTimestamp, StandingBucket standingBucket, StandingBucket standingBucket2, String standingName, int i2, StandingChange standingChange) {
        Intrinsics.checkNotNullParameter(lastUpdatedTimestamp, "lastUpdatedTimestamp");
        Intrinsics.checkNotNullParameter(standingBucket2, "standingBucket");
        Intrinsics.checkNotNullParameter(standingName, "standingName");
        this.lastUpdatedTimestamp = lastUpdatedTimestamp;
        this.nextStandingBucket = standingBucket;
        this.standingBucket = standingBucket2;
        this.standingName = standingName;
        this.standingPosition = i2;
        this.standingChange = standingChange;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    public static /* synthetic */ ProviderStanding copy$default(ProviderStanding providerStanding, String str, StandingBucket standingBucket, StandingBucket standingBucket2, String str2, int i2, StandingChange standingChange, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = providerStanding.lastUpdatedTimestamp;
        }
        if ((i3 & 2) != 0) {
            standingBucket = providerStanding.nextStandingBucket;
        }
        if ((i3 & 4) != 0) {
            standingBucket2 = providerStanding.standingBucket;
        }
        if ((i3 & 8) != 0) {
            str2 = providerStanding.standingName;
        }
        if ((i3 & 16) != 0) {
            i2 = providerStanding.standingPosition;
        }
        if ((i3 & 32) != 0) {
            standingChange = providerStanding.standingChange;
        }
        int i4 = i2;
        StandingChange standingChange2 = standingChange;
        return providerStanding.copy(str, standingBucket, standingBucket2, str2, i4, standingChange2);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StandingBucket getNextStandingBucket() {
        return this.nextStandingBucket;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StandingBucket getStandingBucket() {
        return this.standingBucket;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStandingName() {
        return this.standingName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getStandingPosition() {
        return this.standingPosition;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final StandingChange getStandingChange() {
        return this.standingChange;
    }

    public final ProviderStanding copy(String lastUpdatedTimestamp, StandingBucket nextStandingBucket, StandingBucket standingBucket, String standingName, int standingPosition, StandingChange standingChange) {
        Intrinsics.checkNotNullParameter(lastUpdatedTimestamp, "lastUpdatedTimestamp");
        Intrinsics.checkNotNullParameter(standingBucket, "standingBucket");
        Intrinsics.checkNotNullParameter(standingName, "standingName");
        return new ProviderStanding(lastUpdatedTimestamp, nextStandingBucket, standingBucket, standingName, standingPosition, standingChange);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProviderStanding)) {
            return false;
        }
        ProviderStanding providerStanding = (ProviderStanding) other;
        return Intrinsics.areEqual(this.lastUpdatedTimestamp, providerStanding.lastUpdatedTimestamp) && this.nextStandingBucket == providerStanding.nextStandingBucket && this.standingBucket == providerStanding.standingBucket && Intrinsics.areEqual(this.standingName, providerStanding.standingName) && this.standingPosition == providerStanding.standingPosition && this.standingChange == providerStanding.standingChange;
    }

    public final StandingBucket getNextStandingBucket() {
        return this.nextStandingBucket;
    }

    public final StandingBucket getStandingBucket() {
        return this.standingBucket;
    }

    public final StandingChange getStandingChange() {
        return this.standingChange;
    }

    public final String getStandingName() {
        return this.standingName;
    }

    public final int getStandingPosition() {
        return this.standingPosition;
    }

    public int hashCode() {
        int iHashCode = this.lastUpdatedTimestamp.hashCode() * 31;
        StandingBucket standingBucket = this.nextStandingBucket;
        int iM = F$$ExternalSyntheticOutline0.m(this.standingPosition, c$$ExternalSyntheticOutline0.m((this.standingBucket.hashCode() + ((iHashCode + (standingBucket == null ? 0 : standingBucket.hashCode())) * 31)) * 31, 31, this.standingName), 31);
        StandingChange standingChange = this.standingChange;
        return iM + (standingChange != null ? standingChange.hashCode() : 0);
    }

    public String toString() {
        return "ProviderStanding(lastUpdatedTimestamp=" + this.lastUpdatedTimestamp + ", nextStandingBucket=" + this.nextStandingBucket + ", standingBucket=" + this.standingBucket + ", standingName=" + this.standingName + ", standingPosition=" + this.standingPosition + ", standingChange=" + this.standingChange + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
