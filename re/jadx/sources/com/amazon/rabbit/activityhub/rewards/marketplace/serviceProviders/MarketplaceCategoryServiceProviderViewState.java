package com.amazon.rabbit.activityhub.rewards.marketplace.serviceProviders;

import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.rewards.model.marketplace.RewardsBenefitProvider;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MarketplaceCategoryServiceProviderViewState.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003Jy\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0001J\u0014\u0010/\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00101\u001a\u000202HÖ\u0081\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b#\u0010\u001b¨\u00064"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/marketplace/serviceProviders/MarketplaceCategoryServiceProviderViewState;", "", "serviceProviderId", "", "nameId", "image", "descriptionId", "benefitProvider", "Lcom/amazon/rabbit/activityhub/rewards/model/marketplace/RewardsBenefitProvider;", "isActive", "", "showBanner", "showDivider", "bannerViewState", "Lcom/amazon/rabbit/activityhub/rewards/marketplace/serviceProviders/MarketplaceCategoryServiceProviderBannerViewState;", "benefitsViewStates", "", "Lcom/amazon/rabbit/activityhub/rewards/marketplace/serviceProviders/BenefitsViewModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/activityhub/rewards/model/marketplace/RewardsBenefitProvider;ZZZLcom/amazon/rabbit/activityhub/rewards/marketplace/serviceProviders/MarketplaceCategoryServiceProviderBannerViewState;Ljava/util/List;)V", "getServiceProviderId", "()Ljava/lang/String;", "getNameId", "getImage", "getDescriptionId", "getBenefitProvider", "()Lcom/amazon/rabbit/activityhub/rewards/model/marketplace/RewardsBenefitProvider;", "()Z", "getShowBanner", "getShowDivider", "getBannerViewState", "()Lcom/amazon/rabbit/activityhub/rewards/marketplace/serviceProviders/MarketplaceCategoryServiceProviderBannerViewState;", "getBenefitsViewStates", "()Ljava/util/List;", "ctaButtonVisible", "getCtaButtonVisible", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MarketplaceCategoryServiceProviderViewState {
    public static final int $stable = 8;
    private final MarketplaceCategoryServiceProviderBannerViewState bannerViewState;
    private final RewardsBenefitProvider benefitProvider;
    private final List<BenefitsViewModel> benefitsViewStates;
    private final String descriptionId;
    private final String image;
    private final boolean isActive;
    private final String nameId;
    private final String serviceProviderId;
    private final boolean showBanner;
    private final boolean showDivider;

    public MarketplaceCategoryServiceProviderViewState(String serviceProviderId, String nameId, String str, String descriptionId, RewardsBenefitProvider benefitProvider, boolean z2, boolean z3, boolean z4, MarketplaceCategoryServiceProviderBannerViewState marketplaceCategoryServiceProviderBannerViewState, List<BenefitsViewModel> list) {
        Intrinsics.checkNotNullParameter(serviceProviderId, "serviceProviderId");
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        Intrinsics.checkNotNullParameter(descriptionId, "descriptionId");
        Intrinsics.checkNotNullParameter(benefitProvider, "benefitProvider");
        this.serviceProviderId = serviceProviderId;
        this.nameId = nameId;
        this.image = str;
        this.descriptionId = descriptionId;
        this.benefitProvider = benefitProvider;
        this.isActive = z2;
        this.showBanner = z3;
        this.showDivider = z4;
        this.bannerViewState = marketplaceCategoryServiceProviderBannerViewState;
        this.benefitsViewStates = list;
    }

    public /* synthetic */ MarketplaceCategoryServiceProviderViewState(String str, String str2, String str3, String str4, RewardsBenefitProvider rewardsBenefitProvider, boolean z2, boolean z3, boolean z4, MarketplaceCategoryServiceProviderBannerViewState marketplaceCategoryServiceProviderBannerViewState, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, rewardsBenefitProvider, z2, (i2 & 64) != 0 ? false : z3, (i2 & 128) != 0 ? false : z4, (i2 & 256) != 0 ? null : marketplaceCategoryServiceProviderBannerViewState, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MarketplaceCategoryServiceProviderViewState copy$default(MarketplaceCategoryServiceProviderViewState marketplaceCategoryServiceProviderViewState, String str, String str2, String str3, String str4, RewardsBenefitProvider rewardsBenefitProvider, boolean z2, boolean z3, boolean z4, MarketplaceCategoryServiceProviderBannerViewState marketplaceCategoryServiceProviderBannerViewState, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = marketplaceCategoryServiceProviderViewState.serviceProviderId;
        }
        if ((i2 & 2) != 0) {
            str2 = marketplaceCategoryServiceProviderViewState.nameId;
        }
        if ((i2 & 4) != 0) {
            str3 = marketplaceCategoryServiceProviderViewState.image;
        }
        if ((i2 & 8) != 0) {
            str4 = marketplaceCategoryServiceProviderViewState.descriptionId;
        }
        if ((i2 & 16) != 0) {
            rewardsBenefitProvider = marketplaceCategoryServiceProviderViewState.benefitProvider;
        }
        if ((i2 & 32) != 0) {
            z2 = marketplaceCategoryServiceProviderViewState.isActive;
        }
        if ((i2 & 64) != 0) {
            z3 = marketplaceCategoryServiceProviderViewState.showBanner;
        }
        if ((i2 & 128) != 0) {
            z4 = marketplaceCategoryServiceProviderViewState.showDivider;
        }
        if ((i2 & 256) != 0) {
            marketplaceCategoryServiceProviderBannerViewState = marketplaceCategoryServiceProviderViewState.bannerViewState;
        }
        if ((i2 & 512) != 0) {
            list = marketplaceCategoryServiceProviderViewState.benefitsViewStates;
        }
        MarketplaceCategoryServiceProviderBannerViewState marketplaceCategoryServiceProviderBannerViewState2 = marketplaceCategoryServiceProviderBannerViewState;
        List list2 = list;
        boolean z5 = z3;
        boolean z6 = z4;
        RewardsBenefitProvider rewardsBenefitProvider2 = rewardsBenefitProvider;
        boolean z7 = z2;
        return marketplaceCategoryServiceProviderViewState.copy(str, str2, str3, str4, rewardsBenefitProvider2, z7, z5, z6, marketplaceCategoryServiceProviderBannerViewState2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getServiceProviderId() {
        return this.serviceProviderId;
    }

    public final List<BenefitsViewModel> component10() {
        return this.benefitsViewStates;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNameId() {
        return this.nameId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescriptionId() {
        return this.descriptionId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RewardsBenefitProvider getBenefitProvider() {
        return this.benefitProvider;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getShowBanner() {
        return this.showBanner;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getShowDivider() {
        return this.showDivider;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final MarketplaceCategoryServiceProviderBannerViewState getBannerViewState() {
        return this.bannerViewState;
    }

    public final MarketplaceCategoryServiceProviderViewState copy(String serviceProviderId, String nameId, String image, String descriptionId, RewardsBenefitProvider benefitProvider, boolean isActive, boolean showBanner, boolean showDivider, MarketplaceCategoryServiceProviderBannerViewState bannerViewState, List<BenefitsViewModel> benefitsViewStates) {
        Intrinsics.checkNotNullParameter(serviceProviderId, "serviceProviderId");
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        Intrinsics.checkNotNullParameter(descriptionId, "descriptionId");
        Intrinsics.checkNotNullParameter(benefitProvider, "benefitProvider");
        return new MarketplaceCategoryServiceProviderViewState(serviceProviderId, nameId, image, descriptionId, benefitProvider, isActive, showBanner, showDivider, bannerViewState, benefitsViewStates);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarketplaceCategoryServiceProviderViewState)) {
            return false;
        }
        MarketplaceCategoryServiceProviderViewState marketplaceCategoryServiceProviderViewState = (MarketplaceCategoryServiceProviderViewState) other;
        return Intrinsics.areEqual(this.serviceProviderId, marketplaceCategoryServiceProviderViewState.serviceProviderId) && Intrinsics.areEqual(this.nameId, marketplaceCategoryServiceProviderViewState.nameId) && Intrinsics.areEqual(this.image, marketplaceCategoryServiceProviderViewState.image) && Intrinsics.areEqual(this.descriptionId, marketplaceCategoryServiceProviderViewState.descriptionId) && Intrinsics.areEqual(this.benefitProvider, marketplaceCategoryServiceProviderViewState.benefitProvider) && this.isActive == marketplaceCategoryServiceProviderViewState.isActive && this.showBanner == marketplaceCategoryServiceProviderViewState.showBanner && this.showDivider == marketplaceCategoryServiceProviderViewState.showDivider && Intrinsics.areEqual(this.bannerViewState, marketplaceCategoryServiceProviderViewState.bannerViewState) && Intrinsics.areEqual(this.benefitsViewStates, marketplaceCategoryServiceProviderViewState.benefitsViewStates);
    }

    public final MarketplaceCategoryServiceProviderBannerViewState getBannerViewState() {
        return this.bannerViewState;
    }

    public final RewardsBenefitProvider getBenefitProvider() {
        return this.benefitProvider;
    }

    public final List<BenefitsViewModel> getBenefitsViewStates() {
        return this.benefitsViewStates;
    }

    public final boolean getCtaButtonVisible() {
        return this.benefitProvider.getActionURI() != null;
    }

    public final String getDescriptionId() {
        return this.descriptionId;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getNameId() {
        return this.nameId;
    }

    public final String getServiceProviderId() {
        return this.serviceProviderId;
    }

    public final boolean getShowBanner() {
        return this.showBanner;
    }

    public final boolean getShowDivider() {
        return this.showDivider;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.serviceProviderId.hashCode() * 31, 31, this.nameId);
        String str = this.image;
        int iM2 = J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m((this.benefitProvider.hashCode() + c$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.descriptionId)) * 31, 31, this.isActive), 31, this.showBanner), 31, this.showDivider);
        MarketplaceCategoryServiceProviderBannerViewState marketplaceCategoryServiceProviderBannerViewState = this.bannerViewState;
        int iHashCode = (iM2 + (marketplaceCategoryServiceProviderBannerViewState == null ? 0 : marketplaceCategoryServiceProviderBannerViewState.hashCode())) * 31;
        List<BenefitsViewModel> list = this.benefitsViewStates;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public String toString() {
        String str = this.serviceProviderId;
        String str2 = this.nameId;
        String str3 = this.image;
        String str4 = this.descriptionId;
        RewardsBenefitProvider rewardsBenefitProvider = this.benefitProvider;
        boolean z2 = this.isActive;
        boolean z3 = this.showBanner;
        boolean z4 = this.showDivider;
        MarketplaceCategoryServiceProviderBannerViewState marketplaceCategoryServiceProviderBannerViewState = this.bannerViewState;
        List<BenefitsViewModel> list = this.benefitsViewStates;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("MarketplaceCategoryServiceProviderViewState(serviceProviderId=", str, ", nameId=", str2, ", image=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", descriptionId=", str4, ", benefitProvider=");
        sbM.append(rewardsBenefitProvider);
        sbM.append(", isActive=");
        sbM.append(z2);
        sbM.append(", showBanner=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z3, ", showDivider=", z4, ", bannerViewState=");
        sbM.append(marketplaceCategoryServiceProviderBannerViewState);
        sbM.append(", benefitsViewStates=");
        sbM.append(list);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
