package com.amazon.rabbit.android.guidance.carousel.bric;

import a.F$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.CarouselGuidancePage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewGuidanceCarouselInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\f\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u000b\u0082\u0001\u0003\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselViewState;", "", "<init>", "()V", "items", "", "Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidancePage;", "getItems", "()Ljava/util/List;", "isFullScreen", "", "()Z", "Idle", "DisplayingCarousel", "UpdatingCurrentItem", "Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselViewState$DisplayingCarousel;", "Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselViewState$Idle;", "Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselViewState$UpdatingCurrentItem;", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ViewGuidanceCarouselViewState {

    /* JADX INFO: compiled from: ViewGuidanceCarouselInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselViewState$DisplayingCarousel;", "Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselViewState;", "items", "", "Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidancePage;", "isFullScreen", "", "<init>", "(Ljava/util/List;Z)V", "getItems", "()Ljava/util/List;", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayingCarousel extends ViewGuidanceCarouselViewState {
        private final boolean isFullScreen;
        private final List<CarouselGuidancePage> items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayingCarousel(List<CarouselGuidancePage> items, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
            this.isFullScreen = z2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisplayingCarousel copy$default(DisplayingCarousel displayingCarousel, List list, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = displayingCarousel.items;
            }
            if ((i2 & 2) != 0) {
                z2 = displayingCarousel.isFullScreen;
            }
            return displayingCarousel.copy(list, z2);
        }

        public final List<CarouselGuidancePage> component1() {
            return this.items;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsFullScreen() {
            return this.isFullScreen;
        }

        public final DisplayingCarousel copy(List<CarouselGuidancePage> items, boolean isFullScreen) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new DisplayingCarousel(items, isFullScreen);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayingCarousel)) {
                return false;
            }
            DisplayingCarousel displayingCarousel = (DisplayingCarousel) other;
            return Intrinsics.areEqual(this.items, displayingCarousel.items) && this.isFullScreen == displayingCarousel.isFullScreen;
        }

        @Override // com.amazon.rabbit.android.guidance.carousel.bric.ViewGuidanceCarouselViewState
        public List<CarouselGuidancePage> getItems() {
            return this.items;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isFullScreen) + (this.items.hashCode() * 31);
        }

        @Override // com.amazon.rabbit.android.guidance.carousel.bric.ViewGuidanceCarouselViewState
        public boolean isFullScreen() {
            return this.isFullScreen;
        }

        public String toString() {
            return "DisplayingCarousel(items=" + this.items + ", isFullScreen=" + this.isFullScreen + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ViewGuidanceCarouselInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselViewState$Idle;", "Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselViewState;", "items", "", "Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidancePage;", "isFullScreen", "", "<init>", "(Ljava/util/List;Z)V", "getItems", "()Ljava/util/List;", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Idle extends ViewGuidanceCarouselViewState {
        private final boolean isFullScreen;
        private final List<CarouselGuidancePage> items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Idle(List<CarouselGuidancePage> items, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
            this.isFullScreen = z2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Idle copy$default(Idle idle, List list, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = idle.items;
            }
            if ((i2 & 2) != 0) {
                z2 = idle.isFullScreen;
            }
            return idle.copy(list, z2);
        }

        public final List<CarouselGuidancePage> component1() {
            return this.items;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsFullScreen() {
            return this.isFullScreen;
        }

        public final Idle copy(List<CarouselGuidancePage> items, boolean isFullScreen) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new Idle(items, isFullScreen);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Idle)) {
                return false;
            }
            Idle idle = (Idle) other;
            return Intrinsics.areEqual(this.items, idle.items) && this.isFullScreen == idle.isFullScreen;
        }

        @Override // com.amazon.rabbit.android.guidance.carousel.bric.ViewGuidanceCarouselViewState
        public List<CarouselGuidancePage> getItems() {
            return this.items;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isFullScreen) + (this.items.hashCode() * 31);
        }

        @Override // com.amazon.rabbit.android.guidance.carousel.bric.ViewGuidanceCarouselViewState
        public boolean isFullScreen() {
            return this.isFullScreen;
        }

        public String toString() {
            return "Idle(items=" + this.items + ", isFullScreen=" + this.isFullScreen + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ViewGuidanceCarouselInteractor.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0014\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselViewState$UpdatingCurrentItem;", "Lcom/amazon/rabbit/android/guidance/carousel/bric/ViewGuidanceCarouselViewState;", "items", "", "Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidancePage;", "index", "", "isFullScreen", "", "<init>", "(Ljava/util/List;IZ)V", "getItems", "()Ljava/util/List;", "getIndex", "()I", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdatingCurrentItem extends ViewGuidanceCarouselViewState {
        private final int index;
        private final boolean isFullScreen;
        private final List<CarouselGuidancePage> items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdatingCurrentItem(List<CarouselGuidancePage> items, int i2, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
            this.index = i2;
            this.isFullScreen = z2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UpdatingCurrentItem copy$default(UpdatingCurrentItem updatingCurrentItem, List list, int i2, boolean z2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                list = updatingCurrentItem.items;
            }
            if ((i3 & 2) != 0) {
                i2 = updatingCurrentItem.index;
            }
            if ((i3 & 4) != 0) {
                z2 = updatingCurrentItem.isFullScreen;
            }
            return updatingCurrentItem.copy(list, i2, z2);
        }

        public final List<CarouselGuidancePage> component1() {
            return this.items;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsFullScreen() {
            return this.isFullScreen;
        }

        public final UpdatingCurrentItem copy(List<CarouselGuidancePage> items, int index, boolean isFullScreen) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new UpdatingCurrentItem(items, index, isFullScreen);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdatingCurrentItem)) {
                return false;
            }
            UpdatingCurrentItem updatingCurrentItem = (UpdatingCurrentItem) other;
            return Intrinsics.areEqual(this.items, updatingCurrentItem.items) && this.index == updatingCurrentItem.index && this.isFullScreen == updatingCurrentItem.isFullScreen;
        }

        public final int getIndex() {
            return this.index;
        }

        @Override // com.amazon.rabbit.android.guidance.carousel.bric.ViewGuidanceCarouselViewState
        public List<CarouselGuidancePage> getItems() {
            return this.items;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isFullScreen) + F$$ExternalSyntheticOutline0.m(this.index, this.items.hashCode() * 31, 31);
        }

        @Override // com.amazon.rabbit.android.guidance.carousel.bric.ViewGuidanceCarouselViewState
        public boolean isFullScreen() {
            return this.isFullScreen;
        }

        public String toString() {
            List<CarouselGuidancePage> list = this.items;
            int i2 = this.index;
            boolean z2 = this.isFullScreen;
            StringBuilder sb = new StringBuilder("UpdatingCurrentItem(items=");
            sb.append(list);
            sb.append(", index=");
            sb.append(i2);
            sb.append(", isFullScreen=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ViewGuidanceCarouselViewState() {
    }

    public /* synthetic */ ViewGuidanceCarouselViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract List<CarouselGuidancePage> getItems();

    public abstract boolean isFullScreen();
}
