package com.amazon.rabbit.android.displaysummary;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayRejectedItemsInteractor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsViewState;", "", "<init>", "()V", "Initial", "DisplayRejectedItemsList", "Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsViewState$DisplayRejectedItemsList;", "Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsViewState$Initial;", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DisplayRejectedItemsViewState {

    /* JADX INFO: compiled from: DisplayRejectedItemsInteractor.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsViewState$DisplayRejectedItemsList;", "Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsViewState;", "itemValueList", "", "Lcom/amazon/rabbit/android/displaysummary/ItemValueModel;", "itemResources", "Lcom/amazon/rabbit/android/displaysummary/TextDisplayResources;", "valueResources", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/android/displaysummary/TextDisplayResources;Lcom/amazon/rabbit/android/displaysummary/TextDisplayResources;)V", "getItemValueList", "()Ljava/util/List;", "getItemResources", "()Lcom/amazon/rabbit/android/displaysummary/TextDisplayResources;", "getValueResources", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayRejectedItemsList extends DisplayRejectedItemsViewState {
        private final TextDisplayResources itemResources;
        private final List<ItemValueModel> itemValueList;
        private final TextDisplayResources valueResources;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayRejectedItemsList(List<ItemValueModel> itemValueList, TextDisplayResources itemResources, TextDisplayResources valueResources) {
            super(null);
            Intrinsics.checkNotNullParameter(itemValueList, "itemValueList");
            Intrinsics.checkNotNullParameter(itemResources, "itemResources");
            Intrinsics.checkNotNullParameter(valueResources, "valueResources");
            this.itemValueList = itemValueList;
            this.itemResources = itemResources;
            this.valueResources = valueResources;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisplayRejectedItemsList copy$default(DisplayRejectedItemsList displayRejectedItemsList, List list, TextDisplayResources textDisplayResources, TextDisplayResources textDisplayResources2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = displayRejectedItemsList.itemValueList;
            }
            if ((i2 & 2) != 0) {
                textDisplayResources = displayRejectedItemsList.itemResources;
            }
            if ((i2 & 4) != 0) {
                textDisplayResources2 = displayRejectedItemsList.valueResources;
            }
            return displayRejectedItemsList.copy(list, textDisplayResources, textDisplayResources2);
        }

        public final List<ItemValueModel> component1() {
            return this.itemValueList;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextDisplayResources getItemResources() {
            return this.itemResources;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextDisplayResources getValueResources() {
            return this.valueResources;
        }

        public final DisplayRejectedItemsList copy(List<ItemValueModel> itemValueList, TextDisplayResources itemResources, TextDisplayResources valueResources) {
            Intrinsics.checkNotNullParameter(itemValueList, "itemValueList");
            Intrinsics.checkNotNullParameter(itemResources, "itemResources");
            Intrinsics.checkNotNullParameter(valueResources, "valueResources");
            return new DisplayRejectedItemsList(itemValueList, itemResources, valueResources);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayRejectedItemsList)) {
                return false;
            }
            DisplayRejectedItemsList displayRejectedItemsList = (DisplayRejectedItemsList) other;
            return Intrinsics.areEqual(this.itemValueList, displayRejectedItemsList.itemValueList) && Intrinsics.areEqual(this.itemResources, displayRejectedItemsList.itemResources) && Intrinsics.areEqual(this.valueResources, displayRejectedItemsList.valueResources);
        }

        public final TextDisplayResources getItemResources() {
            return this.itemResources;
        }

        public final List<ItemValueModel> getItemValueList() {
            return this.itemValueList;
        }

        public final TextDisplayResources getValueResources() {
            return this.valueResources;
        }

        public int hashCode() {
            return this.valueResources.hashCode() + ((this.itemResources.hashCode() + (this.itemValueList.hashCode() * 31)) * 31);
        }

        public String toString() {
            return "DisplayRejectedItemsList(itemValueList=" + this.itemValueList + ", itemResources=" + this.itemResources + ", valueResources=" + this.valueResources + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: DisplayRejectedItemsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsViewState$Initial;", "Lcom/amazon/rabbit/android/displaysummary/DisplayRejectedItemsViewState;", "<init>", "()V", "RabbitAndroidGenericMessages_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initial extends DisplayRejectedItemsViewState {
        public static final Initial INSTANCE = new Initial();

        private Initial() {
            super(null);
        }
    }

    private DisplayRejectedItemsViewState() {
    }

    public /* synthetic */ DisplayRejectedItemsViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
