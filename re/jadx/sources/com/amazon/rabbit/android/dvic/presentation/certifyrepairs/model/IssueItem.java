package com.amazon.rabbit.android.dvic.presentation.certifyrepairs.model;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IssueItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jg\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u0018\u0010\u0019¨\u0006*"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/model/IssueItem;", "", "issueId", "", "issueSeverity", "locationId", "locationTitle", "categoryId", "categoryTitle", "checklistItemId", "checklistDescription", "issueRepairedStatusCertifiedByUser", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIssueId", "()Ljava/lang/String;", "getIssueSeverity", "getLocationId", "getLocationTitle", "getCategoryId", "getCategoryTitle", "getChecklistItemId", "getChecklistDescription", "getIssueRepairedStatusCertifiedByUser", "setIssueRepairedStatusCertifiedByUser", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IssueItem {
    public static final int $stable = 8;
    private final String categoryId;
    private final String categoryTitle;
    private final String checklistDescription;
    private final String checklistItemId;
    private final String issueId;
    private String issueRepairedStatusCertifiedByUser;
    private final String issueSeverity;
    private final String locationId;
    private final String locationTitle;

    public IssueItem(String issueId, String str, String locationId, String locationTitle, String categoryId, String categoryTitle, String checklistItemId, String checklistDescription, String str2) {
        Intrinsics.checkNotNullParameter(issueId, "issueId");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(locationTitle, "locationTitle");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(categoryTitle, "categoryTitle");
        Intrinsics.checkNotNullParameter(checklistItemId, "checklistItemId");
        Intrinsics.checkNotNullParameter(checklistDescription, "checklistDescription");
        this.issueId = issueId;
        this.issueSeverity = str;
        this.locationId = locationId;
        this.locationTitle = locationTitle;
        this.categoryId = categoryId;
        this.categoryTitle = categoryTitle;
        this.checklistItemId = checklistItemId;
        this.checklistDescription = checklistDescription;
        this.issueRepairedStatusCertifiedByUser = str2;
    }

    public /* synthetic */ IssueItem(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, str3, str4, str5, str6, str7, str8, (i2 & 256) != 0 ? null : str9);
    }

    public static /* synthetic */ IssueItem copy$default(IssueItem issueItem, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = issueItem.issueId;
        }
        if ((i2 & 2) != 0) {
            str2 = issueItem.issueSeverity;
        }
        if ((i2 & 4) != 0) {
            str3 = issueItem.locationId;
        }
        if ((i2 & 8) != 0) {
            str4 = issueItem.locationTitle;
        }
        if ((i2 & 16) != 0) {
            str5 = issueItem.categoryId;
        }
        if ((i2 & 32) != 0) {
            str6 = issueItem.categoryTitle;
        }
        if ((i2 & 64) != 0) {
            str7 = issueItem.checklistItemId;
        }
        if ((i2 & 128) != 0) {
            str8 = issueItem.checklistDescription;
        }
        if ((i2 & 256) != 0) {
            str9 = issueItem.issueRepairedStatusCertifiedByUser;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return issueItem.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIssueId() {
        return this.issueId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIssueSeverity() {
        return this.issueSeverity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLocationId() {
        return this.locationId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLocationTitle() {
        return this.locationTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCategoryTitle() {
        return this.categoryTitle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getChecklistItemId() {
        return this.checklistItemId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getChecklistDescription() {
        return this.checklistDescription;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getIssueRepairedStatusCertifiedByUser() {
        return this.issueRepairedStatusCertifiedByUser;
    }

    public final IssueItem copy(String issueId, String issueSeverity, String locationId, String locationTitle, String categoryId, String categoryTitle, String checklistItemId, String checklistDescription, String issueRepairedStatusCertifiedByUser) {
        Intrinsics.checkNotNullParameter(issueId, "issueId");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        Intrinsics.checkNotNullParameter(locationTitle, "locationTitle");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(categoryTitle, "categoryTitle");
        Intrinsics.checkNotNullParameter(checklistItemId, "checklistItemId");
        Intrinsics.checkNotNullParameter(checklistDescription, "checklistDescription");
        return new IssueItem(issueId, issueSeverity, locationId, locationTitle, categoryId, categoryTitle, checklistItemId, checklistDescription, issueRepairedStatusCertifiedByUser);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IssueItem)) {
            return false;
        }
        IssueItem issueItem = (IssueItem) other;
        return Intrinsics.areEqual(this.issueId, issueItem.issueId) && Intrinsics.areEqual(this.issueSeverity, issueItem.issueSeverity) && Intrinsics.areEqual(this.locationId, issueItem.locationId) && Intrinsics.areEqual(this.locationTitle, issueItem.locationTitle) && Intrinsics.areEqual(this.categoryId, issueItem.categoryId) && Intrinsics.areEqual(this.categoryTitle, issueItem.categoryTitle) && Intrinsics.areEqual(this.checklistItemId, issueItem.checklistItemId) && Intrinsics.areEqual(this.checklistDescription, issueItem.checklistDescription) && Intrinsics.areEqual(this.issueRepairedStatusCertifiedByUser, issueItem.issueRepairedStatusCertifiedByUser);
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getCategoryTitle() {
        return this.categoryTitle;
    }

    public final String getChecklistDescription() {
        return this.checklistDescription;
    }

    public final String getChecklistItemId() {
        return this.checklistItemId;
    }

    public final String getIssueId() {
        return this.issueId;
    }

    public final String getIssueRepairedStatusCertifiedByUser() {
        return this.issueRepairedStatusCertifiedByUser;
    }

    public final String getIssueSeverity() {
        return this.issueSeverity;
    }

    public final String getLocationId() {
        return this.locationId;
    }

    public final String getLocationTitle() {
        return this.locationTitle;
    }

    public int hashCode() {
        int iHashCode = this.issueId.hashCode() * 31;
        String str = this.issueSeverity;
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.locationId), 31, this.locationTitle), 31, this.categoryId), 31, this.categoryTitle), 31, this.checklistItemId), 31, this.checklistDescription);
        String str2 = this.issueRepairedStatusCertifiedByUser;
        return iM + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setIssueRepairedStatusCertifiedByUser(String str) {
        this.issueRepairedStatusCertifiedByUser = str;
    }

    public String toString() {
        String str = this.issueId;
        String str2 = this.issueSeverity;
        String str3 = this.locationId;
        String str4 = this.locationTitle;
        String str5 = this.categoryId;
        String str6 = this.categoryTitle;
        String str7 = this.checklistItemId;
        String str8 = this.checklistDescription;
        String str9 = this.issueRepairedStatusCertifiedByUser;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("IssueItem(issueId=", str, ", issueSeverity=", str2, ", locationId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", locationTitle=", str4, ", categoryId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", categoryTitle=", str6, ", checklistItemId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str7, ", checklistDescription=", str8, ", issueRepairedStatusCertifiedByUser=");
        return G$$ExternalSyntheticOutline0.m(sbM, str9, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
