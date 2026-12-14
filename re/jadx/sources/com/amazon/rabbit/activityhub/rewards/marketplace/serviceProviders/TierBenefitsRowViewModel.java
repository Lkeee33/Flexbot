package com.amazon.rabbit.activityhub.rewards.marketplace.serviceProviders;

import a.C0742g$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MarketplaceCategoryServiceProviderViewState.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/marketplace/serviceProviders/TierBenefitsRowViewModel;", "", "isActive", "", "isActualTier", "valueId", "", "descriptionId", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;)V", "()Z", "getValueId", "()Ljava/lang/String;", "getDescriptionId", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TierBenefitsRowViewModel {
    public static final int $stable = 0;
    private final String descriptionId;
    private final boolean isActive;
    private final boolean isActualTier;
    private final String valueId;

    public TierBenefitsRowViewModel(boolean z2, boolean z3, String valueId, String descriptionId) {
        Intrinsics.checkNotNullParameter(valueId, "valueId");
        Intrinsics.checkNotNullParameter(descriptionId, "descriptionId");
        this.isActive = z2;
        this.isActualTier = z3;
        this.valueId = valueId;
        this.descriptionId = descriptionId;
    }

    public static /* synthetic */ TierBenefitsRowViewModel copy$default(TierBenefitsRowViewModel tierBenefitsRowViewModel, boolean z2, boolean z3, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = tierBenefitsRowViewModel.isActive;
        }
        if ((i2 & 2) != 0) {
            z3 = tierBenefitsRowViewModel.isActualTier;
        }
        if ((i2 & 4) != 0) {
            str = tierBenefitsRowViewModel.valueId;
        }
        if ((i2 & 8) != 0) {
            str2 = tierBenefitsRowViewModel.descriptionId;
        }
        return tierBenefitsRowViewModel.copy(z2, z3, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsActualTier() {
        return this.isActualTier;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getValueId() {
        return this.valueId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescriptionId() {
        return this.descriptionId;
    }

    public final TierBenefitsRowViewModel copy(boolean isActive, boolean isActualTier, String valueId, String descriptionId) {
        Intrinsics.checkNotNullParameter(valueId, "valueId");
        Intrinsics.checkNotNullParameter(descriptionId, "descriptionId");
        return new TierBenefitsRowViewModel(isActive, isActualTier, valueId, descriptionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TierBenefitsRowViewModel)) {
            return false;
        }
        TierBenefitsRowViewModel tierBenefitsRowViewModel = (TierBenefitsRowViewModel) other;
        return this.isActive == tierBenefitsRowViewModel.isActive && this.isActualTier == tierBenefitsRowViewModel.isActualTier && Intrinsics.areEqual(this.valueId, tierBenefitsRowViewModel.valueId) && Intrinsics.areEqual(this.descriptionId, tierBenefitsRowViewModel.descriptionId);
    }

    public final String getDescriptionId() {
        return this.descriptionId;
    }

    public final String getValueId() {
        return this.valueId;
    }

    public int hashCode() {
        return this.descriptionId.hashCode() + c$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isActive) * 31, 31, this.isActualTier), 31, this.valueId);
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public final boolean isActualTier() {
        return this.isActualTier;
    }

    public String toString() {
        boolean z2 = this.isActive;
        boolean z3 = this.isActualTier;
        return C0742g$$ExternalSyntheticOutline0.m(SavedStateReader$$ExternalSyntheticOutline0.m("TierBenefitsRowViewModel(isActive=", ", isActualTier=", ", valueId=", z2, z3), this.valueId, ", descriptionId=", this.descriptionId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
