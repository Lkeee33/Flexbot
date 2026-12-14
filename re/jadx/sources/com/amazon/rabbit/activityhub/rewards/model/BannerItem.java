package com.amazon.rabbit.activityhub.rewards.model;

import a.C0742g$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsDetails.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0082\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010*J\u0014\u0010+\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012¨\u0006/"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/BannerItem;", "", "benefitProvider", "", ExtendedNewsfeedRow.PRIORITY, "", "showEnrollment", "", "showAccess", "actionURI", "actionType", "image", "bannerStringId", "bannerString", "imageURI", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBenefitProvider", "()Ljava/lang/String;", "getPriority", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getShowEnrollment", "()Z", "getShowAccess", "getActionURI", "getActionType", "getImage", "getBannerStringId", "getBannerString", "getImageURI", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/Integer;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/rabbit/activityhub/rewards/model/BannerItem;", "equals", "other", "hashCode", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BannerItem {
    public static final int $stable = 0;
    private final String actionType;
    private final String actionURI;
    private final String bannerString;
    private final String bannerStringId;
    private final String benefitProvider;
    private final String image;
    private final String imageURI;
    private final Integer priority;
    private final boolean showAccess;
    private final boolean showEnrollment;

    public BannerItem() {
        this(null, null, false, false, null, null, null, null, null, null, 1023, null);
    }

    public BannerItem(String str, Integer num, boolean z2, boolean z3, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.benefitProvider = str;
        this.priority = num;
        this.showEnrollment = z2;
        this.showAccess = z3;
        this.actionURI = str2;
        this.actionType = str3;
        this.image = str4;
        this.bannerStringId = str5;
        this.bannerString = str6;
        this.imageURI = str7;
    }

    public /* synthetic */ BannerItem(String str, Integer num, boolean z2, boolean z3, String str2, String str3, String str4, String str5, String str6, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? true : z2, (i2 & 8) != 0 ? false : z3, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? null : str6, (i2 & 512) != 0 ? null : str7);
    }

    public static /* synthetic */ BannerItem copy$default(BannerItem bannerItem, String str, Integer num, boolean z2, boolean z3, String str2, String str3, String str4, String str5, String str6, String str7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = bannerItem.benefitProvider;
        }
        if ((i2 & 2) != 0) {
            num = bannerItem.priority;
        }
        if ((i2 & 4) != 0) {
            z2 = bannerItem.showEnrollment;
        }
        if ((i2 & 8) != 0) {
            z3 = bannerItem.showAccess;
        }
        if ((i2 & 16) != 0) {
            str2 = bannerItem.actionURI;
        }
        if ((i2 & 32) != 0) {
            str3 = bannerItem.actionType;
        }
        if ((i2 & 64) != 0) {
            str4 = bannerItem.image;
        }
        if ((i2 & 128) != 0) {
            str5 = bannerItem.bannerStringId;
        }
        if ((i2 & 256) != 0) {
            str6 = bannerItem.bannerString;
        }
        if ((i2 & 512) != 0) {
            str7 = bannerItem.imageURI;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        String str12 = str2;
        String str13 = str3;
        return bannerItem.copy(str, num, z2, z3, str12, str13, str10, str11, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBenefitProvider() {
        return this.benefitProvider;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getImageURI() {
        return this.imageURI;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShowEnrollment() {
        return this.showEnrollment;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowAccess() {
        return this.showAccess;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getActionURI() {
        return this.actionURI;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getActionType() {
        return this.actionType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBannerStringId() {
        return this.bannerStringId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBannerString() {
        return this.bannerString;
    }

    public final BannerItem copy(String benefitProvider, Integer priority, boolean showEnrollment, boolean showAccess, String actionURI, String actionType, String image, String bannerStringId, String bannerString, String imageURI) {
        return new BannerItem(benefitProvider, priority, showEnrollment, showAccess, actionURI, actionType, image, bannerStringId, bannerString, imageURI);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BannerItem)) {
            return false;
        }
        BannerItem bannerItem = (BannerItem) other;
        return Intrinsics.areEqual(this.benefitProvider, bannerItem.benefitProvider) && Intrinsics.areEqual(this.priority, bannerItem.priority) && this.showEnrollment == bannerItem.showEnrollment && this.showAccess == bannerItem.showAccess && Intrinsics.areEqual(this.actionURI, bannerItem.actionURI) && Intrinsics.areEqual(this.actionType, bannerItem.actionType) && Intrinsics.areEqual(this.image, bannerItem.image) && Intrinsics.areEqual(this.bannerStringId, bannerItem.bannerStringId) && Intrinsics.areEqual(this.bannerString, bannerItem.bannerString) && Intrinsics.areEqual(this.imageURI, bannerItem.imageURI);
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getActionURI() {
        return this.actionURI;
    }

    public final String getBannerString() {
        return this.bannerString;
    }

    public final String getBannerStringId() {
        return this.bannerStringId;
    }

    public final String getBenefitProvider() {
        return this.benefitProvider;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getImageURI() {
        return this.imageURI;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final boolean getShowAccess() {
        return this.showAccess;
    }

    public final boolean getShowEnrollment() {
        return this.showEnrollment;
    }

    public int hashCode() {
        String str = this.benefitProvider;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.priority;
        int iM = J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.showEnrollment), 31, this.showAccess);
        String str2 = this.actionURI;
        int iHashCode2 = (iM + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.actionType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.image;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bannerStringId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.bannerString;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.imageURI;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        String str = this.benefitProvider;
        Integer num = this.priority;
        boolean z2 = this.showEnrollment;
        boolean z3 = this.showAccess;
        String str2 = this.actionURI;
        String str3 = this.actionType;
        String str4 = this.image;
        String str5 = this.bannerStringId;
        String str6 = this.bannerString;
        String str7 = this.imageURI;
        StringBuilder sb = new StringBuilder("BannerItem(benefitProvider=");
        sb.append(str);
        sb.append(", priority=");
        sb.append(num);
        sb.append(", showEnrollment=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sb, z2, ", showAccess=", z3, ", actionURI=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", actionType=", str3, ", image=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str4, ", bannerStringId=", str5, ", bannerString=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str6, ", imageURI=", str7, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
