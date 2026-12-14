package com.amazon.rabbit.activityhub.standingsV3.category.widget;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.activityhub.standingsV3.category.utils.CategoryViewStateUtils;
import com.amazon.rabbit.activityhub.standingsV3.model.Severity;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rds.pillbadge.RDSPillBadge;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CategoryTileViewState.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u000bHÆ\u0003JQ\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u00101\u001a\u00020\u00192\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00103\u001a\u00020\u000bHÖ\u0081\u0004J\n\u00104\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001f\u0010 R\u0015\u0010!\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\"\u0010 R\u0013\u0010#\u001a\u0004\u0018\u00010$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0015\u0010'\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b(\u0010 ¨\u00065"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/category/widget/CategoryTileViewState;", "", "categoryId", "", "title", ExtendedNewsfeedRow.ICON, "countryCode", "severity", "Lcom/amazon/rabbit/activityhub/standingsV3/model/Severity;", "issueLabel", "issuesCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/standingsV3/model/Severity;Ljava/lang/String;I)V", "getCategoryId", "()Ljava/lang/String;", "getTitle", "getIcon", "getCountryCode", "getSeverity", "()Lcom/amazon/rabbit/activityhub/standingsV3/model/Severity;", "getIssueLabel", "getIssuesCount", "()I", "shouldDisplayIssues", "", "getShouldDisplayIssues", "()Z", "issueColorResourceId", "Ljava/lang/Integer;", "issueIconColorResourceId", "getIssueIconColorResourceId", "()Ljava/lang/Integer;", "issueBadgeBackgroundColorResourceId", "getIssueBadgeBackgroundColorResourceId", "issueTextColorResourceId", "Lcom/amazon/rds/pillbadge/RDSPillBadge$LabelColor;", "getIssueTextColorResourceId", "()Lcom/amazon/rds/pillbadge/RDSPillBadge$LabelColor;", "issueIconResourceId", "getIssueIconResourceId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CategoryTileViewState {
    public static final int $stable = 0;
    private final String categoryId;
    private final String countryCode;
    private final String icon;
    private final Integer issueBadgeBackgroundColorResourceId;
    private final Integer issueColorResourceId;
    private final Integer issueIconColorResourceId;
    private final Integer issueIconResourceId;
    private final String issueLabel;
    private final RDSPillBadge.LabelColor issueTextColorResourceId;
    private final int issuesCount;
    private final Severity severity;
    private final boolean shouldDisplayIssues;
    private final String title;

    public CategoryTileViewState(String categoryId, String title, String icon, String countryCode, Severity severity, String str, int i2) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(severity, "severity");
        this.categoryId = categoryId;
        this.title = title;
        this.icon = icon;
        this.countryCode = countryCode;
        this.severity = severity;
        this.issueLabel = str;
        this.issuesCount = i2;
        this.shouldDisplayIssues = CollectionsKt__CollectionsKt.listOf((Object[]) new Severity[]{Severity.HIGH, Severity.LOW, Severity.IMPROVING}).contains(severity);
        CategoryViewStateUtils categoryViewStateUtils = CategoryViewStateUtils.INSTANCE;
        Integer issueColorResourceId = categoryViewStateUtils.getIssueColorResourceId(severity);
        this.issueColorResourceId = issueColorResourceId;
        this.issueIconColorResourceId = issueColorResourceId;
        this.issueBadgeBackgroundColorResourceId = issueColorResourceId;
        this.issueTextColorResourceId = categoryViewStateUtils.issueTextColorResourceId(severity);
        this.issueIconResourceId = categoryViewStateUtils.issueIconResourceId(severity);
    }

    public static /* synthetic */ CategoryTileViewState copy$default(CategoryTileViewState categoryTileViewState, String str, String str2, String str3, String str4, Severity severity, String str5, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = categoryTileViewState.categoryId;
        }
        if ((i3 & 2) != 0) {
            str2 = categoryTileViewState.title;
        }
        if ((i3 & 4) != 0) {
            str3 = categoryTileViewState.icon;
        }
        if ((i3 & 8) != 0) {
            str4 = categoryTileViewState.countryCode;
        }
        if ((i3 & 16) != 0) {
            severity = categoryTileViewState.severity;
        }
        if ((i3 & 32) != 0) {
            str5 = categoryTileViewState.issueLabel;
        }
        if ((i3 & 64) != 0) {
            i2 = categoryTileViewState.issuesCount;
        }
        String str6 = str5;
        int i4 = i2;
        Severity severity2 = severity;
        String str7 = str3;
        return categoryTileViewState.copy(str, str2, str7, str4, severity2, str6, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Severity getSeverity() {
        return this.severity;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIssueLabel() {
        return this.issueLabel;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getIssuesCount() {
        return this.issuesCount;
    }

    public final CategoryTileViewState copy(String categoryId, String title, String icon, String countryCode, Severity severity, String issueLabel, int issuesCount) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(severity, "severity");
        return new CategoryTileViewState(categoryId, title, icon, countryCode, severity, issueLabel, issuesCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryTileViewState)) {
            return false;
        }
        CategoryTileViewState categoryTileViewState = (CategoryTileViewState) other;
        return Intrinsics.areEqual(this.categoryId, categoryTileViewState.categoryId) && Intrinsics.areEqual(this.title, categoryTileViewState.title) && Intrinsics.areEqual(this.icon, categoryTileViewState.icon) && Intrinsics.areEqual(this.countryCode, categoryTileViewState.countryCode) && this.severity == categoryTileViewState.severity && Intrinsics.areEqual(this.issueLabel, categoryTileViewState.issueLabel) && this.issuesCount == categoryTileViewState.issuesCount;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final Integer getIssueBadgeBackgroundColorResourceId() {
        return this.issueBadgeBackgroundColorResourceId;
    }

    public final Integer getIssueIconColorResourceId() {
        return this.issueIconColorResourceId;
    }

    public final Integer getIssueIconResourceId() {
        return this.issueIconResourceId;
    }

    public final String getIssueLabel() {
        return this.issueLabel;
    }

    public final RDSPillBadge.LabelColor getIssueTextColorResourceId() {
        return this.issueTextColorResourceId;
    }

    public final int getIssuesCount() {
        return this.issuesCount;
    }

    public final Severity getSeverity() {
        return this.severity;
    }

    public final boolean getShouldDisplayIssues() {
        return this.shouldDisplayIssues;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = (this.severity.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.categoryId.hashCode() * 31, 31, this.title), 31, this.icon), 31, this.countryCode)) * 31;
        String str = this.issueLabel;
        return Integer.hashCode(this.issuesCount) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        String str = this.categoryId;
        String str2 = this.title;
        String str3 = this.icon;
        String str4 = this.countryCode;
        Severity severity = this.severity;
        String str5 = this.issueLabel;
        int i2 = this.issuesCount;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("CategoryTileViewState(categoryId=", str, ", title=", str2, ", icon=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", countryCode=", str4, ", severity=");
        sbM.append(severity);
        sbM.append(", issueLabel=");
        sbM.append(str5);
        sbM.append(", issuesCount=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, i2, sbM);
    }
}
