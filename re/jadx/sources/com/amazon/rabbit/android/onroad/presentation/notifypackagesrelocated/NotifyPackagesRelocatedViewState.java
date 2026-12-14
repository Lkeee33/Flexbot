package com.amazon.rabbit.android.onroad.presentation.notifypackagesrelocated;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rds.list.RDSListItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotifyPackagesRelocatedInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/notifypackagesrelocated/NotifyPackagesRelocatedViewState;", "", "<init>", "()V", "Idle", "ListingPackages", "Lcom/amazon/rabbit/android/onroad/presentation/notifypackagesrelocated/NotifyPackagesRelocatedViewState$Idle;", "Lcom/amazon/rabbit/android/onroad/presentation/notifypackagesrelocated/NotifyPackagesRelocatedViewState$ListingPackages;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NotifyPackagesRelocatedViewState {

    /* JADX INFO: compiled from: NotifyPackagesRelocatedInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/notifypackagesrelocated/NotifyPackagesRelocatedViewState$Idle;", "Lcom/amazon/rabbit/android/onroad/presentation/notifypackagesrelocated/NotifyPackagesRelocatedViewState;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Idle extends NotifyPackagesRelocatedViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NotifyPackagesRelocatedInteractor.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ)\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0006HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/notifypackagesrelocated/NotifyPackagesRelocatedViewState$ListingPackages;", "Lcom/amazon/rabbit/android/onroad/presentation/notifypackagesrelocated/NotifyPackagesRelocatedViewState;", "listItems", "", "Lcom/amazon/rds/list/RDSListItem;", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getListItems$RabbitAndroidOnRoad_release", "()Ljava/util/List;", "getScannableIds$RabbitAndroidOnRoad_release", "component1", "component1$RabbitAndroidOnRoad_release", "component2", "component2$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ListingPackages extends NotifyPackagesRelocatedViewState {
        private final List<RDSListItem> listItems;
        private final List<String> scannableIds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ListingPackages(List<? extends RDSListItem> listItems, List<String> scannableIds) {
            super(null);
            Intrinsics.checkNotNullParameter(listItems, "listItems");
            Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
            this.listItems = listItems;
            this.scannableIds = scannableIds;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ListingPackages copy$default(ListingPackages listingPackages, List list, List list2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = listingPackages.listItems;
            }
            if ((i2 & 2) != 0) {
                list2 = listingPackages.scannableIds;
            }
            return listingPackages.copy(list, list2);
        }

        public final List<RDSListItem> component1$RabbitAndroidOnRoad_release() {
            return this.listItems;
        }

        public final List<String> component2$RabbitAndroidOnRoad_release() {
            return this.scannableIds;
        }

        public final ListingPackages copy(List<? extends RDSListItem> listItems, List<String> scannableIds) {
            Intrinsics.checkNotNullParameter(listItems, "listItems");
            Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
            return new ListingPackages(listItems, scannableIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ListingPackages)) {
                return false;
            }
            ListingPackages listingPackages = (ListingPackages) other;
            return Intrinsics.areEqual(this.listItems, listingPackages.listItems) && Intrinsics.areEqual(this.scannableIds, listingPackages.scannableIds);
        }

        public final List<RDSListItem> getListItems$RabbitAndroidOnRoad_release() {
            return this.listItems;
        }

        public final List<String> getScannableIds$RabbitAndroidOnRoad_release() {
            return this.scannableIds;
        }

        public int hashCode() {
            return this.scannableIds.hashCode() + (this.listItems.hashCode() * 31);
        }

        public String toString() {
            return CascadingMenuPopup$$ExternalSyntheticOutline0.m("ListingPackages(listItems=", ", scannableIds=", CrashDetailKeys.CLOSED_PARENTHESIS, this.listItems, this.scannableIds);
        }
    }

    private NotifyPackagesRelocatedViewState() {
    }

    public /* synthetic */ NotifyPackagesRelocatedViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
