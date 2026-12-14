package com.amazon.rabbit.activityhub.rewards.model;

import a.G$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.cvenrollment.LicensePlateEnrollmentMetrics;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsDetails.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0000J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jx\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010'J\u0014\u0010(\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020*HÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010¨\u0006,"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/BenefitProvider;", "", "benefitProvider", "", "image", "bannerStringId", "accessStringId", "enrollmentStringId", LicensePlateEnrollmentMetrics.DESCRIPTION_ENROLLED, "", "externalId", "actionURI", "actionType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBenefitProvider", "()Ljava/lang/String;", "getImage", "getBannerStringId", "getAccessStringId", "getEnrollmentStringId", "getEnrolled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getExternalId", "getActionURI", "getActionType", "merge", "other", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/rabbit/activityhub/rewards/model/BenefitProvider;", "equals", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BenefitProvider {
    public static final int $stable = 0;
    private final String accessStringId;
    private final String actionType;
    private final String actionURI;
    private final String bannerStringId;
    private final String benefitProvider;
    private final Boolean enrolled;
    private final String enrollmentStringId;
    private final String externalId;
    private final String image;

    public BenefitProvider(String benefitProvider, String str, String str2, String str3, String str4, Boolean bool, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(benefitProvider, "benefitProvider");
        this.benefitProvider = benefitProvider;
        this.image = str;
        this.bannerStringId = str2;
        this.accessStringId = str3;
        this.enrollmentStringId = str4;
        this.enrolled = bool;
        this.externalId = str5;
        this.actionURI = str6;
        this.actionType = str7;
    }

    public /* synthetic */ BenefitProvider(String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, String str8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : bool, (i2 & 64) != 0 ? null : str6, (i2 & 128) != 0 ? null : str7, (i2 & 256) != 0 ? null : str8);
    }

    public static /* synthetic */ BenefitProvider copy$default(BenefitProvider benefitProvider, String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, String str8, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = benefitProvider.benefitProvider;
        }
        if ((i2 & 2) != 0) {
            str2 = benefitProvider.image;
        }
        if ((i2 & 4) != 0) {
            str3 = benefitProvider.bannerStringId;
        }
        if ((i2 & 8) != 0) {
            str4 = benefitProvider.accessStringId;
        }
        if ((i2 & 16) != 0) {
            str5 = benefitProvider.enrollmentStringId;
        }
        if ((i2 & 32) != 0) {
            bool = benefitProvider.enrolled;
        }
        if ((i2 & 64) != 0) {
            str6 = benefitProvider.externalId;
        }
        if ((i2 & 128) != 0) {
            str7 = benefitProvider.actionURI;
        }
        if ((i2 & 256) != 0) {
            str8 = benefitProvider.actionType;
        }
        String str9 = str7;
        String str10 = str8;
        Boolean bool2 = bool;
        String str11 = str6;
        String str12 = str5;
        String str13 = str3;
        return benefitProvider.copy(str, str2, str13, str4, str12, bool2, str11, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBenefitProvider() {
        return this.benefitProvider;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBannerStringId() {
        return this.bannerStringId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccessStringId() {
        return this.accessStringId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEnrollmentStringId() {
        return this.enrollmentStringId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getEnrolled() {
        return this.enrolled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getExternalId() {
        return this.externalId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getActionURI() {
        return this.actionURI;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getActionType() {
        return this.actionType;
    }

    public final BenefitProvider copy(String benefitProvider, String image, String bannerStringId, String accessStringId, String enrollmentStringId, Boolean enrolled, String externalId, String actionURI, String actionType) {
        Intrinsics.checkNotNullParameter(benefitProvider, "benefitProvider");
        return new BenefitProvider(benefitProvider, image, bannerStringId, accessStringId, enrollmentStringId, enrolled, externalId, actionURI, actionType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BenefitProvider)) {
            return false;
        }
        BenefitProvider benefitProvider = (BenefitProvider) other;
        return Intrinsics.areEqual(this.benefitProvider, benefitProvider.benefitProvider) && Intrinsics.areEqual(this.image, benefitProvider.image) && Intrinsics.areEqual(this.bannerStringId, benefitProvider.bannerStringId) && Intrinsics.areEqual(this.accessStringId, benefitProvider.accessStringId) && Intrinsics.areEqual(this.enrollmentStringId, benefitProvider.enrollmentStringId) && Intrinsics.areEqual(this.enrolled, benefitProvider.enrolled) && Intrinsics.areEqual(this.externalId, benefitProvider.externalId) && Intrinsics.areEqual(this.actionURI, benefitProvider.actionURI) && Intrinsics.areEqual(this.actionType, benefitProvider.actionType);
    }

    public final String getAccessStringId() {
        return this.accessStringId;
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getActionURI() {
        return this.actionURI;
    }

    public final String getBannerStringId() {
        return this.bannerStringId;
    }

    public final String getBenefitProvider() {
        return this.benefitProvider;
    }

    public final Boolean getEnrolled() {
        return this.enrolled;
    }

    public final String getEnrollmentStringId() {
        return this.enrollmentStringId;
    }

    public final String getExternalId() {
        return this.externalId;
    }

    public final String getImage() {
        return this.image;
    }

    public int hashCode() {
        int iHashCode = this.benefitProvider.hashCode() * 31;
        String str = this.image;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bannerStringId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accessStringId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.enrollmentStringId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.enrolled;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.externalId;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.actionURI;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.actionType;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    public final BenefitProvider merge(BenefitProvider other) {
        Intrinsics.checkNotNullParameter(other, "other");
        String str = this.benefitProvider;
        String str2 = this.image;
        if (str2 == null) {
            str2 = other.image;
        }
        String str3 = str2;
        String str4 = this.bannerStringId;
        if (str4 == null) {
            str4 = other.bannerStringId;
        }
        String str5 = str4;
        String str6 = this.accessStringId;
        if (str6 == null) {
            str6 = other.accessStringId;
        }
        String str7 = str6;
        String str8 = this.enrollmentStringId;
        if (str8 == null) {
            str8 = other.enrollmentStringId;
        }
        String str9 = str8;
        Boolean bool = this.enrolled;
        if (bool == null) {
            bool = other.enrolled;
        }
        Boolean bool2 = bool;
        String str10 = this.externalId;
        if (str10 == null) {
            str10 = other.externalId;
        }
        String str11 = str10;
        String str12 = this.actionURI;
        if (str12 == null) {
            str12 = other.actionURI;
        }
        String str13 = str12;
        String str14 = this.actionType;
        if (str14 == null) {
            str14 = other.actionType;
        }
        return new BenefitProvider(str, str3, str5, str7, str9, bool2, str11, str13, str14);
    }

    public String toString() {
        String str = this.benefitProvider;
        String str2 = this.image;
        String str3 = this.bannerStringId;
        String str4 = this.accessStringId;
        String str5 = this.enrollmentStringId;
        Boolean bool = this.enrolled;
        String str6 = this.externalId;
        String str7 = this.actionURI;
        String str8 = this.actionType;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("BenefitProvider(benefitProvider=", str, ", image=", str2, ", bannerStringId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", accessStringId=", str4, ", enrollmentStringId=");
        DoubleList$$ExternalSyntheticOutline0.m(bool, str5, ", enrolled=", ", externalId=", sbM);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str6, ", actionURI=", str7, ", actionType=");
        return G$$ExternalSyntheticOutline0.m(sbM, str8, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
