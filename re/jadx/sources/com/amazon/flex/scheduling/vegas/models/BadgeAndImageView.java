package com.amazon.flex.scheduling.vegas.models;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VegasModels.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/models/BadgeAndImageView;", "Lcom/amazon/flex/scheduling/vegas/models/ContainerView;", "badgeName", "", "image", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getBadgeName", "()Ljava/lang/String;", "setBadgeName", "(Ljava/lang/String;)V", "getImage", "setImage", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BadgeAndImageView implements ContainerView {
    public static final int $stable = 8;
    private String badgeName;
    private String image;

    /* JADX WARN: Multi-variable type inference failed */
    public BadgeAndImageView() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public BadgeAndImageView(String str, String str2) {
        this.badgeName = str;
        this.image = str2;
    }

    public /* synthetic */ BadgeAndImageView(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ BadgeAndImageView copy$default(BadgeAndImageView badgeAndImageView, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = badgeAndImageView.badgeName;
        }
        if ((i2 & 2) != 0) {
            str2 = badgeAndImageView.image;
        }
        return badgeAndImageView.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBadgeName() {
        return this.badgeName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    public final BadgeAndImageView copy(String badgeName, String image) {
        return new BadgeAndImageView(badgeName, image);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BadgeAndImageView)) {
            return false;
        }
        BadgeAndImageView badgeAndImageView = (BadgeAndImageView) other;
        return Intrinsics.areEqual(this.badgeName, badgeAndImageView.badgeName) && Intrinsics.areEqual(this.image, badgeAndImageView.image);
    }

    public final String getBadgeName() {
        return this.badgeName;
    }

    public final String getImage() {
        return this.image;
    }

    public int hashCode() {
        String str = this.badgeName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.image;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setBadgeName(String str) {
        this.badgeName = str;
    }

    public final void setImage(String str) {
        this.image = str;
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("BadgeAndImageView(badgeName=", this.badgeName, ", image=", this.image, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
