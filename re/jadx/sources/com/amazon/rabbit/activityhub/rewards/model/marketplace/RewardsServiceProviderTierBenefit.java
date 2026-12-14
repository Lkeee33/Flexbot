package com.amazon.rabbit.activityhub.rewards.model.marketplace;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsServiceProviderTierBenefit.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/marketplace/RewardsServiceProviderTierBenefit;", "", "benefitId", "", "benefitDescriptionId", "benefitValueId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBenefitId", "()Ljava/lang/String;", "getBenefitDescriptionId", "getBenefitValueId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardsServiceProviderTierBenefit {
    public static final int $stable = 0;
    private final String benefitDescriptionId;
    private final String benefitId;
    private final String benefitValueId;

    public RewardsServiceProviderTierBenefit(String benefitId, String benefitDescriptionId, String str) {
        Intrinsics.checkNotNullParameter(benefitId, "benefitId");
        Intrinsics.checkNotNullParameter(benefitDescriptionId, "benefitDescriptionId");
        this.benefitId = benefitId;
        this.benefitDescriptionId = benefitDescriptionId;
        this.benefitValueId = str;
    }

    public static /* synthetic */ RewardsServiceProviderTierBenefit copy$default(RewardsServiceProviderTierBenefit rewardsServiceProviderTierBenefit, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = rewardsServiceProviderTierBenefit.benefitId;
        }
        if ((i2 & 2) != 0) {
            str2 = rewardsServiceProviderTierBenefit.benefitDescriptionId;
        }
        if ((i2 & 4) != 0) {
            str3 = rewardsServiceProviderTierBenefit.benefitValueId;
        }
        return rewardsServiceProviderTierBenefit.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBenefitId() {
        return this.benefitId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBenefitDescriptionId() {
        return this.benefitDescriptionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBenefitValueId() {
        return this.benefitValueId;
    }

    public final RewardsServiceProviderTierBenefit copy(String benefitId, String benefitDescriptionId, String benefitValueId) {
        Intrinsics.checkNotNullParameter(benefitId, "benefitId");
        Intrinsics.checkNotNullParameter(benefitDescriptionId, "benefitDescriptionId");
        return new RewardsServiceProviderTierBenefit(benefitId, benefitDescriptionId, benefitValueId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsServiceProviderTierBenefit)) {
            return false;
        }
        RewardsServiceProviderTierBenefit rewardsServiceProviderTierBenefit = (RewardsServiceProviderTierBenefit) other;
        return Intrinsics.areEqual(this.benefitId, rewardsServiceProviderTierBenefit.benefitId) && Intrinsics.areEqual(this.benefitDescriptionId, rewardsServiceProviderTierBenefit.benefitDescriptionId) && Intrinsics.areEqual(this.benefitValueId, rewardsServiceProviderTierBenefit.benefitValueId);
    }

    public final String getBenefitDescriptionId() {
        return this.benefitDescriptionId;
    }

    public final String getBenefitId() {
        return this.benefitId;
    }

    public final String getBenefitValueId() {
        return this.benefitValueId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.benefitId.hashCode() * 31, 31, this.benefitDescriptionId);
        String str = this.benefitValueId;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.benefitId;
        String str2 = this.benefitDescriptionId;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("RewardsServiceProviderTierBenefit(benefitId=", str, ", benefitDescriptionId=", str2, ", benefitValueId="), this.benefitValueId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
