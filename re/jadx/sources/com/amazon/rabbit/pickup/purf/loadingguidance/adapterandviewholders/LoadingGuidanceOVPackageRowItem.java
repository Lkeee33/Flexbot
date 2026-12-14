package com.amazon.rabbit.pickup.purf.loadingguidance.adapterandviewholders;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.pickup.purf.loadingguidance.LoadingGuidanceOVPackage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingGuidanceAdapterData.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/pickup/purf/loadingguidance/adapterandviewholders/LoadingGuidanceOVPackageRowItem;", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/adapterandviewholders/LoadingGuidanceRowItem;", "item", "Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceOVPackage;", "<init>", "(Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceOVPackage;)V", "getItem$RabbitPickup_Kotlin_release", "()Lcom/amazon/rabbit/pickup/purf/loadingguidance/LoadingGuidanceOVPackage;", "getStopValue", "", "component1", "component1$RabbitPickup_Kotlin_release", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LoadingGuidanceOVPackageRowItem extends LoadingGuidanceRowItem {
    private final LoadingGuidanceOVPackage item;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingGuidanceOVPackageRowItem(LoadingGuidanceOVPackage item) {
        super(null);
        Intrinsics.checkNotNullParameter(item, "item");
        this.item = item;
    }

    public static /* synthetic */ LoadingGuidanceOVPackageRowItem copy$default(LoadingGuidanceOVPackageRowItem loadingGuidanceOVPackageRowItem, LoadingGuidanceOVPackage loadingGuidanceOVPackage, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            loadingGuidanceOVPackage = loadingGuidanceOVPackageRowItem.item;
        }
        return loadingGuidanceOVPackageRowItem.copy(loadingGuidanceOVPackage);
    }

    /* JADX INFO: renamed from: component1$RabbitPickup_Kotlin_release, reason: from getter */
    public final LoadingGuidanceOVPackage getItem() {
        return this.item;
    }

    public final LoadingGuidanceOVPackageRowItem copy(LoadingGuidanceOVPackage item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return new LoadingGuidanceOVPackageRowItem(item);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LoadingGuidanceOVPackageRowItem) && Intrinsics.areEqual(this.item, ((LoadingGuidanceOVPackageRowItem) other).item);
    }

    public final LoadingGuidanceOVPackage getItem$RabbitPickup_Kotlin_release() {
        return this.item;
    }

    public final int getStopValue() {
        LoadingGuidanceOVPackage loadingGuidanceOVPackage = this.item;
        if (loadingGuidanceOVPackage != null) {
            return loadingGuidanceOVPackage.getStopValue$RabbitPickup_Kotlin_release();
        }
        return 0;
    }

    public int hashCode() {
        return this.item.hashCode();
    }

    public String toString() {
        return "LoadingGuidanceOVPackageRowItem(item=" + this.item + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
