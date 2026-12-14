package com.amazon.rabbit.activityhub.rewards.model.marketplace;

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

/* JADX INFO: compiled from: RewardsBenefitProvider.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J`\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0014\u0010 \u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/marketplace/RewardsBenefitProvider;", "", "benefitProvider", "", "image", "actionURI", LicensePlateEnrollmentMetrics.DESCRIPTION_ENROLLED, "", "externalId", "ctaButtonEnrolledId", "ctaButtonNotEnrolledId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBenefitProvider", "()Ljava/lang/String;", "getImage", "getActionURI", "getEnrolled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getExternalId", "getCtaButtonEnrolledId", "getCtaButtonNotEnrolledId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/rabbit/activityhub/rewards/model/marketplace/RewardsBenefitProvider;", "equals", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardsBenefitProvider {
    public static final int $stable = 0;
    private final String actionURI;
    private final String benefitProvider;
    private final String ctaButtonEnrolledId;
    private final String ctaButtonNotEnrolledId;
    private final Boolean enrolled;
    private final String externalId;
    private final String image;

    public RewardsBenefitProvider(String benefitProvider, String str, String str2, Boolean bool, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(benefitProvider, "benefitProvider");
        this.benefitProvider = benefitProvider;
        this.image = str;
        this.actionURI = str2;
        this.enrolled = bool;
        this.externalId = str3;
        this.ctaButtonEnrolledId = str4;
        this.ctaButtonNotEnrolledId = str5;
    }

    public /* synthetic */ RewardsBenefitProvider(String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : bool, (i2 & 16) != 0 ? null : str4, str5, str6);
    }

    public static /* synthetic */ RewardsBenefitProvider copy$default(RewardsBenefitProvider rewardsBenefitProvider, String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = rewardsBenefitProvider.benefitProvider;
        }
        if ((i2 & 2) != 0) {
            str2 = rewardsBenefitProvider.image;
        }
        if ((i2 & 4) != 0) {
            str3 = rewardsBenefitProvider.actionURI;
        }
        if ((i2 & 8) != 0) {
            bool = rewardsBenefitProvider.enrolled;
        }
        if ((i2 & 16) != 0) {
            str4 = rewardsBenefitProvider.externalId;
        }
        if ((i2 & 32) != 0) {
            str5 = rewardsBenefitProvider.ctaButtonEnrolledId;
        }
        if ((i2 & 64) != 0) {
            str6 = rewardsBenefitProvider.ctaButtonNotEnrolledId;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str3;
        return rewardsBenefitProvider.copy(str, str2, str10, bool, str9, str7, str8);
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
    public final String getActionURI() {
        return this.actionURI;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getEnrolled() {
        return this.enrolled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getExternalId() {
        return this.externalId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCtaButtonEnrolledId() {
        return this.ctaButtonEnrolledId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCtaButtonNotEnrolledId() {
        return this.ctaButtonNotEnrolledId;
    }

    public final RewardsBenefitProvider copy(String benefitProvider, String image, String actionURI, Boolean enrolled, String externalId, String ctaButtonEnrolledId, String ctaButtonNotEnrolledId) {
        Intrinsics.checkNotNullParameter(benefitProvider, "benefitProvider");
        return new RewardsBenefitProvider(benefitProvider, image, actionURI, enrolled, externalId, ctaButtonEnrolledId, ctaButtonNotEnrolledId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsBenefitProvider)) {
            return false;
        }
        RewardsBenefitProvider rewardsBenefitProvider = (RewardsBenefitProvider) other;
        return Intrinsics.areEqual(this.benefitProvider, rewardsBenefitProvider.benefitProvider) && Intrinsics.areEqual(this.image, rewardsBenefitProvider.image) && Intrinsics.areEqual(this.actionURI, rewardsBenefitProvider.actionURI) && Intrinsics.areEqual(this.enrolled, rewardsBenefitProvider.enrolled) && Intrinsics.areEqual(this.externalId, rewardsBenefitProvider.externalId) && Intrinsics.areEqual(this.ctaButtonEnrolledId, rewardsBenefitProvider.ctaButtonEnrolledId) && Intrinsics.areEqual(this.ctaButtonNotEnrolledId, rewardsBenefitProvider.ctaButtonNotEnrolledId);
    }

    public final String getActionURI() {
        return this.actionURI;
    }

    public final String getBenefitProvider() {
        return this.benefitProvider;
    }

    public final String getCtaButtonEnrolledId() {
        return this.ctaButtonEnrolledId;
    }

    public final String getCtaButtonNotEnrolledId() {
        return this.ctaButtonNotEnrolledId;
    }

    public final Boolean getEnrolled() {
        return this.enrolled;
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
        String str2 = this.actionURI;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.enrolled;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.externalId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ctaButtonEnrolledId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ctaButtonNotEnrolledId;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        String str = this.benefitProvider;
        String str2 = this.image;
        String str3 = this.actionURI;
        Boolean bool = this.enrolled;
        String str4 = this.externalId;
        String str5 = this.ctaButtonEnrolledId;
        String str6 = this.ctaButtonNotEnrolledId;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("RewardsBenefitProvider(benefitProvider=", str, ", image=", str2, ", actionURI=");
        DoubleList$$ExternalSyntheticOutline0.m(bool, str3, ", enrolled=", ", externalId=", sbM);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str4, ", ctaButtonEnrolledId=", str5, ", ctaButtonNotEnrolledId=");
        return G$$ExternalSyntheticOutline0.m(sbM, str6, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
