package com.amazon.rabbit.android.presentation.pickup.loadingguidance;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.itinerarycontract.tr.ExternalContainerType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingGuidanceContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0013J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceUnstagedCartItem;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceRowItem;", "numberOfItems", "", "type", "Lcom/amazon/rabbit/itinerarycontract/tr/ExternalContainerType;", "<init>", "(ILcom/amazon/rabbit/itinerarycontract/tr/ExternalContainerType;)V", "getNumberOfItems$app_StandaloneDefaultPermProdRelease", "()I", "setNumberOfItems$app_StandaloneDefaultPermProdRelease", "(I)V", "getType$app_StandaloneDefaultPermProdRelease", "()Lcom/amazon/rabbit/itinerarycontract/tr/ExternalContainerType;", "setType$app_StandaloneDefaultPermProdRelease", "(Lcom/amazon/rabbit/itinerarycontract/tr/ExternalContainerType;)V", "component1", "component1$app_StandaloneDefaultPermProdRelease", "component2", "component2$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LoadingGuidanceUnstagedCartItem extends LoadingGuidanceRowItem {
    public static final int $stable = 8;
    private int numberOfItems;
    private ExternalContainerType type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingGuidanceUnstagedCartItem(int i2, ExternalContainerType type) {
        super(null);
        Intrinsics.checkNotNullParameter(type, "type");
        this.numberOfItems = i2;
        this.type = type;
    }

    public static /* synthetic */ LoadingGuidanceUnstagedCartItem copy$default(LoadingGuidanceUnstagedCartItem loadingGuidanceUnstagedCartItem, int i2, ExternalContainerType externalContainerType, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = loadingGuidanceUnstagedCartItem.numberOfItems;
        }
        if ((i3 & 2) != 0) {
            externalContainerType = loadingGuidanceUnstagedCartItem.type;
        }
        return loadingGuidanceUnstagedCartItem.copy(i2, externalContainerType);
    }

    /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final int getNumberOfItems() {
        return this.numberOfItems;
    }

    /* JADX INFO: renamed from: component2$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final ExternalContainerType getType() {
        return this.type;
    }

    public final LoadingGuidanceUnstagedCartItem copy(int numberOfItems, ExternalContainerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new LoadingGuidanceUnstagedCartItem(numberOfItems, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadingGuidanceUnstagedCartItem)) {
            return false;
        }
        LoadingGuidanceUnstagedCartItem loadingGuidanceUnstagedCartItem = (LoadingGuidanceUnstagedCartItem) other;
        return this.numberOfItems == loadingGuidanceUnstagedCartItem.numberOfItems && this.type == loadingGuidanceUnstagedCartItem.type;
    }

    public final int getNumberOfItems$app_StandaloneDefaultPermProdRelease() {
        return this.numberOfItems;
    }

    public final ExternalContainerType getType$app_StandaloneDefaultPermProdRelease() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode() + (Integer.hashCode(this.numberOfItems) * 31);
    }

    public final void setNumberOfItems$app_StandaloneDefaultPermProdRelease(int i2) {
        this.numberOfItems = i2;
    }

    public final void setType$app_StandaloneDefaultPermProdRelease(ExternalContainerType externalContainerType) {
        Intrinsics.checkNotNullParameter(externalContainerType, "<set-?>");
        this.type = externalContainerType;
    }

    public String toString() {
        return "LoadingGuidanceUnstagedCartItem(numberOfItems=" + this.numberOfItems + ", type=" + this.type + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
