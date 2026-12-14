package com.amazon.rabbit.activityhub.achievements.model;

import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BadgeFromJson.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/activityhub/achievements/model/BadgeFromJson;", "", "badgeId", "", "imageName", "showProgress", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getBadgeId", "()Ljava/lang/String;", "setBadgeId", "(Ljava/lang/String;)V", "getImageName", "setImageName", "getShowProgress", "()Z", "setShowProgress", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BadgeFromJson {
    public static final int $stable = 8;
    private String badgeId;
    private String imageName;
    private boolean showProgress;

    public BadgeFromJson(String badgeId, String imageName, boolean z2) {
        Intrinsics.checkNotNullParameter(badgeId, "badgeId");
        Intrinsics.checkNotNullParameter(imageName, "imageName");
        this.badgeId = badgeId;
        this.imageName = imageName;
        this.showProgress = z2;
    }

    public static /* synthetic */ BadgeFromJson copy$default(BadgeFromJson badgeFromJson, String str, String str2, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = badgeFromJson.badgeId;
        }
        if ((i2 & 2) != 0) {
            str2 = badgeFromJson.imageName;
        }
        if ((i2 & 4) != 0) {
            z2 = badgeFromJson.showProgress;
        }
        return badgeFromJson.copy(str, str2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBadgeId() {
        return this.badgeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageName() {
        return this.imageName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShowProgress() {
        return this.showProgress;
    }

    public final BadgeFromJson copy(String badgeId, String imageName, boolean showProgress) {
        Intrinsics.checkNotNullParameter(badgeId, "badgeId");
        Intrinsics.checkNotNullParameter(imageName, "imageName");
        return new BadgeFromJson(badgeId, imageName, showProgress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BadgeFromJson)) {
            return false;
        }
        BadgeFromJson badgeFromJson = (BadgeFromJson) other;
        return Intrinsics.areEqual(this.badgeId, badgeFromJson.badgeId) && Intrinsics.areEqual(this.imageName, badgeFromJson.imageName) && this.showProgress == badgeFromJson.showProgress;
    }

    public final String getBadgeId() {
        return this.badgeId;
    }

    public final String getImageName() {
        return this.imageName;
    }

    public final boolean getShowProgress() {
        return this.showProgress;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showProgress) + c$$ExternalSyntheticOutline0.m(this.badgeId.hashCode() * 31, 31, this.imageName);
    }

    public final void setBadgeId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.badgeId = str;
    }

    public final void setImageName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imageName = str;
    }

    public final void setShowProgress(boolean z2) {
        this.showProgress = z2;
    }

    public String toString() {
        String str = this.badgeId;
        String str2 = this.imageName;
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("BadgeFromJson(badgeId=", str, ", imageName=", str2, ", showProgress="), this.showProgress, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
