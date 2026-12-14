package com.amazon.rabbit.activityhub.rewards.model;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsDetails.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\u000f\u001a\u00020\u0010J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u000eHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/RewardsDetails;", "", "tierDetails", "", "Lcom/amazon/rabbit/activityhub/rewards/model/TierDetail;", "benefitProviders", "Lcom/amazon/rabbit/activityhub/rewards/model/BenefitProvider;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getTierDetails", "()Ljava/util/List;", "getBenefitProviders", "mergeMapWithBenefitProvidersMessage", "", "", "benefitProvidersMessage", "Lcom/amazon/rabbit/activityhub/rewards/model/BenefitProvidersMessage;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardsDetails {
    public static final int $stable = 8;
    private final List<BenefitProvider> benefitProviders;
    private final List<TierDetail> tierDetails;

    public RewardsDetails(List<TierDetail> tierDetails, List<BenefitProvider> benefitProviders) {
        Intrinsics.checkNotNullParameter(tierDetails, "tierDetails");
        Intrinsics.checkNotNullParameter(benefitProviders, "benefitProviders");
        this.tierDetails = tierDetails;
        this.benefitProviders = benefitProviders;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RewardsDetails copy$default(RewardsDetails rewardsDetails, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = rewardsDetails.tierDetails;
        }
        if ((i2 & 2) != 0) {
            list2 = rewardsDetails.benefitProviders;
        }
        return rewardsDetails.copy(list, list2);
    }

    public final List<TierDetail> component1() {
        return this.tierDetails;
    }

    public final List<BenefitProvider> component2() {
        return this.benefitProviders;
    }

    public final RewardsDetails copy(List<TierDetail> tierDetails, List<BenefitProvider> benefitProviders) {
        Intrinsics.checkNotNullParameter(tierDetails, "tierDetails");
        Intrinsics.checkNotNullParameter(benefitProviders, "benefitProviders");
        return new RewardsDetails(tierDetails, benefitProviders);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsDetails)) {
            return false;
        }
        RewardsDetails rewardsDetails = (RewardsDetails) other;
        return Intrinsics.areEqual(this.tierDetails, rewardsDetails.tierDetails) && Intrinsics.areEqual(this.benefitProviders, rewardsDetails.benefitProviders);
    }

    public final List<BenefitProvider> getBenefitProviders() {
        return this.benefitProviders;
    }

    public final List<TierDetail> getTierDetails() {
        return this.tierDetails;
    }

    public int hashCode() {
        return this.benefitProviders.hashCode() + (this.tierDetails.hashCode() * 31);
    }

    public final Map<String, BenefitProvider> mergeMapWithBenefitProvidersMessage(BenefitProvidersMessage benefitProvidersMessage) {
        BenefitProvider benefitProviderMerge;
        Intrinsics.checkNotNullParameter(benefitProvidersMessage, "benefitProvidersMessage");
        List<BenefitProvider> list = this.benefitProviders;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AesCmacKeyManager$$ExternalSyntheticLambda0.m(list, 10, 16));
        for (Object obj : list) {
            linkedHashMap.put(((BenefitProvider) obj).getBenefitProvider(), obj);
        }
        List<BenefitProvider> benefitProviders = benefitProvidersMessage.getBenefitProviders();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AesCmacKeyManager$$ExternalSyntheticLambda0.m(benefitProviders, 10, 16));
        for (Object obj2 : benefitProviders) {
            linkedHashMap2.put(((BenefitProvider) obj2).getBenefitProvider(), obj2);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            BenefitProvider benefitProvider = (BenefitProvider) linkedHashMap2.get(entry.getKey());
            if (benefitProvider == null || (benefitProviderMerge = benefitProvider.merge((BenefitProvider) entry.getValue())) == null) {
                benefitProviderMerge = (BenefitProvider) entry.getValue();
            }
            linkedHashMap3.put(key, benefitProviderMerge);
        }
        return linkedHashMap3;
    }

    public String toString() {
        return CascadingMenuPopup$$ExternalSyntheticOutline0.m("RewardsDetails(tierDetails=", ", benefitProviders=", CrashDetailKeys.CLOSED_PARENTHESIS, this.tierDetails, this.benefitProviders);
    }
}
