package com.amazon.rabbit.activityhub.rewards.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsDetails.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/model/BenefitProvidersMessage;", "", "benefitProviders", "", "Lcom/amazon/rabbit/activityhub/rewards/model/BenefitProvider;", "<init>", "(Ljava/util/List;)V", "getBenefitProviders", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BenefitProvidersMessage {
    public static final int $stable = 8;
    private final List<BenefitProvider> benefitProviders;

    public BenefitProvidersMessage(List<BenefitProvider> benefitProviders) {
        Intrinsics.checkNotNullParameter(benefitProviders, "benefitProviders");
        this.benefitProviders = benefitProviders;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BenefitProvidersMessage copy$default(BenefitProvidersMessage benefitProvidersMessage, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = benefitProvidersMessage.benefitProviders;
        }
        return benefitProvidersMessage.copy(list);
    }

    public final List<BenefitProvider> component1() {
        return this.benefitProviders;
    }

    public final BenefitProvidersMessage copy(List<BenefitProvider> benefitProviders) {
        Intrinsics.checkNotNullParameter(benefitProviders, "benefitProviders");
        return new BenefitProvidersMessage(benefitProviders);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BenefitProvidersMessage) && Intrinsics.areEqual(this.benefitProviders, ((BenefitProvidersMessage) other).benefitProviders);
    }

    public final List<BenefitProvider> getBenefitProviders() {
        return this.benefitProviders;
    }

    public int hashCode() {
        return this.benefitProviders.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("BenefitProvidersMessage(benefitProviders=", CrashDetailKeys.CLOSED_PARENTHESIS, this.benefitProviders);
    }
}
