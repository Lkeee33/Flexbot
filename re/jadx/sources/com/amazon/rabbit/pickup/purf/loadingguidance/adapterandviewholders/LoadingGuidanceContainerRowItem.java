package com.amazon.rabbit.pickup.purf.loadingguidance.adapterandviewholders;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.pickup.purf.loadingguidance.LoadingGuidanceBag;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingGuidanceAdapterData.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\nJ\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/pickup/purf/loadingguidance/adapterandviewholders/LoadingGuidanceContainerRowItem;", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/adapterandviewholders/LoadingGuidanceRowItem;", "item", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceBag;", "<init>", "(Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceBag;)V", "getItem$RabbitPickup_Kotlin_release", "()Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceBag;", "setItem$RabbitPickup_Kotlin_release", "component1", "component1$RabbitPickup_Kotlin_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LoadingGuidanceContainerRowItem extends LoadingGuidanceRowItem {
    private LoadingGuidanceBag item;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingGuidanceContainerRowItem(LoadingGuidanceBag item) {
        super(null);
        Intrinsics.checkNotNullParameter(item, "item");
        this.item = item;
    }

    public static /* synthetic */ LoadingGuidanceContainerRowItem copy$default(LoadingGuidanceContainerRowItem loadingGuidanceContainerRowItem, LoadingGuidanceBag loadingGuidanceBag, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            loadingGuidanceBag = loadingGuidanceContainerRowItem.item;
        }
        return loadingGuidanceContainerRowItem.copy(loadingGuidanceBag);
    }

    /* JADX INFO: renamed from: component1$RabbitPickup_Kotlin_release, reason: from getter */
    public final LoadingGuidanceBag getItem() {
        return this.item;
    }

    public final LoadingGuidanceContainerRowItem copy(LoadingGuidanceBag item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return new LoadingGuidanceContainerRowItem(item);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LoadingGuidanceContainerRowItem) && Intrinsics.areEqual(this.item, ((LoadingGuidanceContainerRowItem) other).item);
    }

    public final LoadingGuidanceBag getItem$RabbitPickup_Kotlin_release() {
        return this.item;
    }

    public int hashCode() {
        return this.item.hashCode();
    }

    public final void setItem$RabbitPickup_Kotlin_release(LoadingGuidanceBag loadingGuidanceBag) {
        Intrinsics.checkNotNullParameter(loadingGuidanceBag, "<set-?>");
        this.item = loadingGuidanceBag;
    }

    public String toString() {
        return "LoadingGuidanceContainerRowItem(item=" + this.item + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
