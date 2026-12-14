package com.amazon.rabbit.activityhub.standingsV3.model;

import a.F$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StandingHistoryItem.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/model/StandingHistoryKeyMoment;", "", "keyMomentReason", "Lcom/amazon/rabbit/activityhub/standingsV3/model/KeyMomentReason;", "numberOfIssues", "", "keyFactorDetailIssue", "", "<init>", "(Lcom/amazon/rabbit/activityhub/standingsV3/model/KeyMomentReason;ILjava/lang/String;)V", "getKeyMomentReason", "()Lcom/amazon/rabbit/activityhub/standingsV3/model/KeyMomentReason;", "getNumberOfIssues", "()I", "getKeyFactorDetailIssue", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StandingHistoryKeyMoment {
    public static final int $stable = 0;
    private final String keyFactorDetailIssue;
    private final KeyMomentReason keyMomentReason;
    private final int numberOfIssues;

    public StandingHistoryKeyMoment(KeyMomentReason keyMomentReason, int i2, String keyFactorDetailIssue) {
        Intrinsics.checkNotNullParameter(keyMomentReason, "keyMomentReason");
        Intrinsics.checkNotNullParameter(keyFactorDetailIssue, "keyFactorDetailIssue");
        this.keyMomentReason = keyMomentReason;
        this.numberOfIssues = i2;
        this.keyFactorDetailIssue = keyFactorDetailIssue;
    }

    public static /* synthetic */ StandingHistoryKeyMoment copy$default(StandingHistoryKeyMoment standingHistoryKeyMoment, KeyMomentReason keyMomentReason, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            keyMomentReason = standingHistoryKeyMoment.keyMomentReason;
        }
        if ((i3 & 2) != 0) {
            i2 = standingHistoryKeyMoment.numberOfIssues;
        }
        if ((i3 & 4) != 0) {
            str = standingHistoryKeyMoment.keyFactorDetailIssue;
        }
        return standingHistoryKeyMoment.copy(keyMomentReason, i2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final KeyMomentReason getKeyMomentReason() {
        return this.keyMomentReason;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getNumberOfIssues() {
        return this.numberOfIssues;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getKeyFactorDetailIssue() {
        return this.keyFactorDetailIssue;
    }

    public final StandingHistoryKeyMoment copy(KeyMomentReason keyMomentReason, int numberOfIssues, String keyFactorDetailIssue) {
        Intrinsics.checkNotNullParameter(keyMomentReason, "keyMomentReason");
        Intrinsics.checkNotNullParameter(keyFactorDetailIssue, "keyFactorDetailIssue");
        return new StandingHistoryKeyMoment(keyMomentReason, numberOfIssues, keyFactorDetailIssue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandingHistoryKeyMoment)) {
            return false;
        }
        StandingHistoryKeyMoment standingHistoryKeyMoment = (StandingHistoryKeyMoment) other;
        return this.keyMomentReason == standingHistoryKeyMoment.keyMomentReason && this.numberOfIssues == standingHistoryKeyMoment.numberOfIssues && Intrinsics.areEqual(this.keyFactorDetailIssue, standingHistoryKeyMoment.keyFactorDetailIssue);
    }

    public final String getKeyFactorDetailIssue() {
        return this.keyFactorDetailIssue;
    }

    public final KeyMomentReason getKeyMomentReason() {
        return this.keyMomentReason;
    }

    public final int getNumberOfIssues() {
        return this.numberOfIssues;
    }

    public int hashCode() {
        return this.keyFactorDetailIssue.hashCode() + F$$ExternalSyntheticOutline0.m(this.numberOfIssues, this.keyMomentReason.hashCode() * 31, 31);
    }

    public String toString() {
        KeyMomentReason keyMomentReason = this.keyMomentReason;
        int i2 = this.numberOfIssues;
        String str = this.keyFactorDetailIssue;
        StringBuilder sb = new StringBuilder("StandingHistoryKeyMoment(keyMomentReason=");
        sb.append(keyMomentReason);
        sb.append(", numberOfIssues=");
        sb.append(i2);
        sb.append(", keyFactorDetailIssue=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
