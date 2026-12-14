package com.amazon.rabbit.android.presentation.dialog.carousel;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.dialog.CarouselItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewCarouselInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0003\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dialog/carousel/ViewCarouselState;", "", "<init>", "()V", "items", "", "Lcom/amazon/rabbit/android/presentation/dialog/CarouselItem;", "getItems", "()Ljava/util/List;", "Idle", "DisplayingCarousel", "UpdatingCurrentItem", "Lcom/amazon/rabbit/android/presentation/dialog/carousel/ViewCarouselState$DisplayingCarousel;", "Lcom/amazon/rabbit/android/presentation/dialog/carousel/ViewCarouselState$Idle;", "Lcom/amazon/rabbit/android/presentation/dialog/carousel/ViewCarouselState$UpdatingCurrentItem;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ViewCarouselState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ViewCarouselInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dialog/carousel/ViewCarouselState$DisplayingCarousel;", "Lcom/amazon/rabbit/android/presentation/dialog/carousel/ViewCarouselState;", "items", "", "Lcom/amazon/rabbit/android/presentation/dialog/CarouselItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayingCarousel extends ViewCarouselState {
        public static final int $stable = 8;
        private final List<CarouselItem> items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayingCarousel(List<CarouselItem> items) {
            super(null);
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisplayingCarousel copy$default(DisplayingCarousel displayingCarousel, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = displayingCarousel.items;
            }
            return displayingCarousel.copy(list);
        }

        public final List<CarouselItem> component1() {
            return this.items;
        }

        public final DisplayingCarousel copy(List<CarouselItem> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new DisplayingCarousel(items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayingCarousel) && Intrinsics.areEqual(this.items, ((DisplayingCarousel) other).items);
        }

        @Override // com.amazon.rabbit.android.presentation.dialog.carousel.ViewCarouselState
        public List<CarouselItem> getItems() {
            return this.items;
        }

        public int hashCode() {
            return this.items.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("DisplayingCarousel(items=", CrashDetailKeys.CLOSED_PARENTHESIS, this.items);
        }
    }

    /* JADX INFO: compiled from: ViewCarouselInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dialog/carousel/ViewCarouselState$Idle;", "Lcom/amazon/rabbit/android/presentation/dialog/carousel/ViewCarouselState;", "items", "", "Lcom/amazon/rabbit/android/presentation/dialog/CarouselItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Idle extends ViewCarouselState {
        public static final int $stable = 8;
        private final List<CarouselItem> items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Idle(List<CarouselItem> items) {
            super(null);
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Idle copy$default(Idle idle, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = idle.items;
            }
            return idle.copy(list);
        }

        public final List<CarouselItem> component1() {
            return this.items;
        }

        public final Idle copy(List<CarouselItem> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new Idle(items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Idle) && Intrinsics.areEqual(this.items, ((Idle) other).items);
        }

        @Override // com.amazon.rabbit.android.presentation.dialog.carousel.ViewCarouselState
        public List<CarouselItem> getItems() {
            return this.items;
        }

        public int hashCode() {
            return this.items.hashCode();
        }

        public String toString() {
            return j$a$$ExternalSyntheticOutline1.m("Idle(items=", CrashDetailKeys.CLOSED_PARENTHESIS, this.items);
        }
    }

    /* JADX INFO: compiled from: ViewCarouselInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dialog/carousel/ViewCarouselState$UpdatingCurrentItem;", "Lcom/amazon/rabbit/android/presentation/dialog/carousel/ViewCarouselState;", "items", "", "Lcom/amazon/rabbit/android/presentation/dialog/CarouselItem;", "index", "", "<init>", "(Ljava/util/List;I)V", "getItems", "()Ljava/util/List;", "getIndex", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdatingCurrentItem extends ViewCarouselState {
        public static final int $stable = 8;
        private final int index;
        private final List<CarouselItem> items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdatingCurrentItem(List<CarouselItem> items, int i2) {
            super(null);
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
            this.index = i2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UpdatingCurrentItem copy$default(UpdatingCurrentItem updatingCurrentItem, List list, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                list = updatingCurrentItem.items;
            }
            if ((i3 & 2) != 0) {
                i2 = updatingCurrentItem.index;
            }
            return updatingCurrentItem.copy(list, i2);
        }

        public final List<CarouselItem> component1() {
            return this.items;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public final UpdatingCurrentItem copy(List<CarouselItem> items, int index) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new UpdatingCurrentItem(items, index);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdatingCurrentItem)) {
                return false;
            }
            UpdatingCurrentItem updatingCurrentItem = (UpdatingCurrentItem) other;
            return Intrinsics.areEqual(this.items, updatingCurrentItem.items) && this.index == updatingCurrentItem.index;
        }

        public final int getIndex() {
            return this.index;
        }

        @Override // com.amazon.rabbit.android.presentation.dialog.carousel.ViewCarouselState
        public List<CarouselItem> getItems() {
            return this.items;
        }

        public int hashCode() {
            return Integer.hashCode(this.index) + (this.items.hashCode() * 31);
        }

        public String toString() {
            return "UpdatingCurrentItem(items=" + this.items + ", index=" + this.index + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ViewCarouselState() {
    }

    public /* synthetic */ ViewCarouselState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract List<CarouselItem> getItems();
}
