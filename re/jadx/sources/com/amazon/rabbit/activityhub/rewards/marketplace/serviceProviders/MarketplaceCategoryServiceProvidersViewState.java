package com.amazon.rabbit.activityhub.rewards.marketplace.serviceProviders;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MarketplaceCategoryServiceProviderViewState.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/marketplace/serviceProviders/MarketplaceCategoryServiceProvidersViewState;", "", "nameId", "", "serviceProvidersViewState", "", "Lcom/amazon/rabbit/activityhub/rewards/marketplace/serviceProviders/MarketplaceCategoryServiceProviderViewState;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getNameId", "()Ljava/lang/String;", "getServiceProvidersViewState", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MarketplaceCategoryServiceProvidersViewState {
    public static final int $stable = 8;
    private final String nameId;
    private final List<MarketplaceCategoryServiceProviderViewState> serviceProvidersViewState;

    public MarketplaceCategoryServiceProvidersViewState(String nameId, List<MarketplaceCategoryServiceProviderViewState> serviceProvidersViewState) {
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        Intrinsics.checkNotNullParameter(serviceProvidersViewState, "serviceProvidersViewState");
        this.nameId = nameId;
        this.serviceProvidersViewState = serviceProvidersViewState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MarketplaceCategoryServiceProvidersViewState copy$default(MarketplaceCategoryServiceProvidersViewState marketplaceCategoryServiceProvidersViewState, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = marketplaceCategoryServiceProvidersViewState.nameId;
        }
        if ((i2 & 2) != 0) {
            list = marketplaceCategoryServiceProvidersViewState.serviceProvidersViewState;
        }
        return marketplaceCategoryServiceProvidersViewState.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNameId() {
        return this.nameId;
    }

    public final List<MarketplaceCategoryServiceProviderViewState> component2() {
        return this.serviceProvidersViewState;
    }

    public final MarketplaceCategoryServiceProvidersViewState copy(String nameId, List<MarketplaceCategoryServiceProviderViewState> serviceProvidersViewState) {
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        Intrinsics.checkNotNullParameter(serviceProvidersViewState, "serviceProvidersViewState");
        return new MarketplaceCategoryServiceProvidersViewState(nameId, serviceProvidersViewState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarketplaceCategoryServiceProvidersViewState)) {
            return false;
        }
        MarketplaceCategoryServiceProvidersViewState marketplaceCategoryServiceProvidersViewState = (MarketplaceCategoryServiceProvidersViewState) other;
        return Intrinsics.areEqual(this.nameId, marketplaceCategoryServiceProvidersViewState.nameId) && Intrinsics.areEqual(this.serviceProvidersViewState, marketplaceCategoryServiceProvidersViewState.serviceProvidersViewState);
    }

    public final String getNameId() {
        return this.nameId;
    }

    public final List<MarketplaceCategoryServiceProviderViewState> getServiceProvidersViewState() {
        return this.serviceProvidersViewState;
    }

    public int hashCode() {
        return this.serviceProvidersViewState.hashCode() + (this.nameId.hashCode() * 31);
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("MarketplaceCategoryServiceProvidersViewState(nameId=", this.nameId, ", serviceProvidersViewState=", CrashDetailKeys.CLOSED_PARENTHESIS, this.serviceProvidersViewState);
    }
}
