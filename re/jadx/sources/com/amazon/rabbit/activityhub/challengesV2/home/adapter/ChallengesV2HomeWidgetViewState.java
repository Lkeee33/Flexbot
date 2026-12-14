package com.amazon.rabbit.activityhub.challengesV2.home.adapter;

import a.B$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChallengesV2HomeWidgetViewState.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/activityhub/challengesV2/home/adapter/ChallengesV2HomeWidgetViewState;", "", "title", "", MetricsConstants.DESCRIPTION, "challengeSections", "", "Lcom/amazon/rabbit/activityhub/challengesV2/home/adapter/ChallengesV2SectionViewState;", "emptyStateDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getChallengeSections", "()Ljava/util/List;", "getEmptyStateDescription", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ChallengesV2HomeWidgetViewState {
    public static final int $stable = 8;
    private final List<ChallengesV2SectionViewState> challengeSections;
    private final String description;
    private final String emptyStateDescription;
    private final String title;

    public ChallengesV2HomeWidgetViewState(String str, String str2, List<ChallengesV2SectionViewState> challengeSections, String str3) {
        Intrinsics.checkNotNullParameter(challengeSections, "challengeSections");
        this.title = str;
        this.description = str2;
        this.challengeSections = challengeSections;
        this.emptyStateDescription = str3;
    }

    public /* synthetic */ ChallengesV2HomeWidgetViewState(String str, String str2, List list, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, list, (i2 & 8) != 0 ? null : str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChallengesV2HomeWidgetViewState copy$default(ChallengesV2HomeWidgetViewState challengesV2HomeWidgetViewState, String str, String str2, List list, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = challengesV2HomeWidgetViewState.title;
        }
        if ((i2 & 2) != 0) {
            str2 = challengesV2HomeWidgetViewState.description;
        }
        if ((i2 & 4) != 0) {
            list = challengesV2HomeWidgetViewState.challengeSections;
        }
        if ((i2 & 8) != 0) {
            str3 = challengesV2HomeWidgetViewState.emptyStateDescription;
        }
        return challengesV2HomeWidgetViewState.copy(str, str2, list, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<ChallengesV2SectionViewState> component3() {
        return this.challengeSections;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEmptyStateDescription() {
        return this.emptyStateDescription;
    }

    public final ChallengesV2HomeWidgetViewState copy(String title, String description, List<ChallengesV2SectionViewState> challengeSections, String emptyStateDescription) {
        Intrinsics.checkNotNullParameter(challengeSections, "challengeSections");
        return new ChallengesV2HomeWidgetViewState(title, description, challengeSections, emptyStateDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChallengesV2HomeWidgetViewState)) {
            return false;
        }
        ChallengesV2HomeWidgetViewState challengesV2HomeWidgetViewState = (ChallengesV2HomeWidgetViewState) other;
        return Intrinsics.areEqual(this.title, challengesV2HomeWidgetViewState.title) && Intrinsics.areEqual(this.description, challengesV2HomeWidgetViewState.description) && Intrinsics.areEqual(this.challengeSections, challengesV2HomeWidgetViewState.challengeSections) && Intrinsics.areEqual(this.emptyStateDescription, challengesV2HomeWidgetViewState.emptyStateDescription);
    }

    public final List<ChallengesV2SectionViewState> getChallengeSections() {
        return this.challengeSections;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getEmptyStateDescription() {
        return this.emptyStateDescription;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.description;
        int iM = B$$ExternalSyntheticOutline0.m((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.challengeSections);
        String str3 = this.emptyStateDescription;
        return iM + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.description;
        return FloatFloatMap$$ExternalSyntheticOutline0.m(", emptyStateDescription=", this.emptyStateDescription, CrashDetailKeys.CLOSED_PARENTHESIS, MetricSchema$$ExternalSyntheticOutline2.m("ChallengesV2HomeWidgetViewState(title=", str, ", description=", str2, ", challengeSections="), this.challengeSections);
    }
}
