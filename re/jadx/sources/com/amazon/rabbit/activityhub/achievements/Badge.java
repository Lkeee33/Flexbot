package com.amazon.rabbit.activityhub.achievements;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Badge.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J[\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/activityhub/achievements/Badge;", "", "badgeId", "", "image", "imageName", "title", "detailedTitle", "category", MetricsConstants.DESCRIPTION, "shortDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBadgeId", "()Ljava/lang/String;", "getImage", "getImageName", "getTitle", "getDetailedTitle", "getCategory", "getDescription", "getShortDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Badge {
    public static final int $stable = 0;
    private final String badgeId;
    private final String category;
    private final String description;
    private final String detailedTitle;
    private final String image;
    private final String imageName;
    private final String shortDescription;
    private final String title;

    public Badge(String badgeId, String image, String imageName, String title, String detailedTitle, String category, String description, String str) {
        Intrinsics.checkNotNullParameter(badgeId, "badgeId");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(imageName, "imageName");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(detailedTitle, "detailedTitle");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(description, "description");
        this.badgeId = badgeId;
        this.image = image;
        this.imageName = imageName;
        this.title = title;
        this.detailedTitle = detailedTitle;
        this.category = category;
        this.description = description;
        this.shortDescription = str;
    }

    public /* synthetic */ Badge(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, (i2 & 128) != 0 ? null : str8);
    }

    public static /* synthetic */ Badge copy$default(Badge badge, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = badge.badgeId;
        }
        if ((i2 & 2) != 0) {
            str2 = badge.image;
        }
        if ((i2 & 4) != 0) {
            str3 = badge.imageName;
        }
        if ((i2 & 8) != 0) {
            str4 = badge.title;
        }
        if ((i2 & 16) != 0) {
            str5 = badge.detailedTitle;
        }
        if ((i2 & 32) != 0) {
            str6 = badge.category;
        }
        if ((i2 & 64) != 0) {
            str7 = badge.description;
        }
        if ((i2 & 128) != 0) {
            str8 = badge.shortDescription;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return badge.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBadgeId() {
        return this.badgeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageName() {
        return this.imageName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDetailedTitle() {
        return this.detailedTitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getShortDescription() {
        return this.shortDescription;
    }

    public final Badge copy(String badgeId, String image, String imageName, String title, String detailedTitle, String category, String description, String shortDescription) {
        Intrinsics.checkNotNullParameter(badgeId, "badgeId");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(imageName, "imageName");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(detailedTitle, "detailedTitle");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(description, "description");
        return new Badge(badgeId, image, imageName, title, detailedTitle, category, description, shortDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Badge)) {
            return false;
        }
        Badge badge = (Badge) other;
        return Intrinsics.areEqual(this.badgeId, badge.badgeId) && Intrinsics.areEqual(this.image, badge.image) && Intrinsics.areEqual(this.imageName, badge.imageName) && Intrinsics.areEqual(this.title, badge.title) && Intrinsics.areEqual(this.detailedTitle, badge.detailedTitle) && Intrinsics.areEqual(this.category, badge.category) && Intrinsics.areEqual(this.description, badge.description) && Intrinsics.areEqual(this.shortDescription, badge.shortDescription);
    }

    public final String getBadgeId() {
        return this.badgeId;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDetailedTitle() {
        return this.detailedTitle;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getImageName() {
        return this.imageName;
    }

    public final String getShortDescription() {
        return this.shortDescription;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.badgeId.hashCode() * 31, 31, this.image), 31, this.imageName), 31, this.title), 31, this.detailedTitle), 31, this.category), 31, this.description);
        String str = this.shortDescription;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.badgeId;
        String str2 = this.image;
        String str3 = this.imageName;
        String str4 = this.title;
        String str5 = this.detailedTitle;
        String str6 = this.category;
        String str7 = this.description;
        String str8 = this.shortDescription;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Badge(badgeId=", str, ", image=", str2, ", imageName=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", title=", str4, ", detailedTitle=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", category=", str6, ", description=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str7, ", shortDescription=", str8, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
