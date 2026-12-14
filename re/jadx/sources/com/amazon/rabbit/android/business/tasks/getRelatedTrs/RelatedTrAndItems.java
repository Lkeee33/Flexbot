package com.amazon.rabbit.android.business.tasks.getRelatedTrs;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.ptrs.model.TRandItems;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RelatedTrAndItems.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/business/tasks/getRelatedTrs/RelatedTrAndItems;", "", "scannedTrs", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TRandItems;", "groupTrs", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getScannedTrs", "()Ljava/util/List;", "getGroupTrs", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RelatedTrAndItems {
    private final List<TRandItems> groupTrs;
    private final List<TRandItems> scannedTrs;
    public static final int $stable = 8;
    public static final RelatedTrAndItems EMPTY = new RelatedTrAndItems(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());

    /* JADX WARN: Multi-variable type inference failed */
    public RelatedTrAndItems(List<? extends TRandItems> scannedTrs, List<? extends TRandItems> groupTrs) {
        Intrinsics.checkNotNullParameter(scannedTrs, "scannedTrs");
        Intrinsics.checkNotNullParameter(groupTrs, "groupTrs");
        this.scannedTrs = scannedTrs;
        this.groupTrs = groupTrs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RelatedTrAndItems copy$default(RelatedTrAndItems relatedTrAndItems, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = relatedTrAndItems.scannedTrs;
        }
        if ((i2 & 2) != 0) {
            list2 = relatedTrAndItems.groupTrs;
        }
        return relatedTrAndItems.copy(list, list2);
    }

    public final List<TRandItems> component1() {
        return this.scannedTrs;
    }

    public final List<TRandItems> component2() {
        return this.groupTrs;
    }

    public final RelatedTrAndItems copy(List<? extends TRandItems> scannedTrs, List<? extends TRandItems> groupTrs) {
        Intrinsics.checkNotNullParameter(scannedTrs, "scannedTrs");
        Intrinsics.checkNotNullParameter(groupTrs, "groupTrs");
        return new RelatedTrAndItems(scannedTrs, groupTrs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RelatedTrAndItems)) {
            return false;
        }
        RelatedTrAndItems relatedTrAndItems = (RelatedTrAndItems) other;
        return Intrinsics.areEqual(this.scannedTrs, relatedTrAndItems.scannedTrs) && Intrinsics.areEqual(this.groupTrs, relatedTrAndItems.groupTrs);
    }

    public final List<TRandItems> getGroupTrs() {
        return this.groupTrs;
    }

    public final List<TRandItems> getScannedTrs() {
        return this.scannedTrs;
    }

    public int hashCode() {
        return this.groupTrs.hashCode() + (this.scannedTrs.hashCode() * 31);
    }

    public String toString() {
        return CascadingMenuPopup$$ExternalSyntheticOutline0.m("RelatedTrAndItems(scannedTrs=", ", groupTrs=", CrashDetailKeys.CLOSED_PARENTHESIS, this.scannedTrs, this.groupTrs);
    }
}
