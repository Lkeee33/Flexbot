package com.amazon.rabbit.android.stopdetail.uitree;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.gallery.main.HorizontalImageGalleryBric.ThumbnailPhotoModel;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lasthundredyards.models.Floor;
import com.amazon.rabbit.lasthundredyards.models.Parcel;
import com.amazon.rabbit.lasthundredyards.models.Place;
import com.amazon.rabbit.lasthundredyards.models.Substop;
import com.amazon.rabbit.lasthundredyards.models.SubstopState;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopHierarchyComponent.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent;", "", "<init>", "()V", "SubstopItem", "ParcelItem", "BuildingItem", "FloorItem", "SubstopHeaderItem", "SubstopStatusHeaderItem", "SubstopFooterItem", "Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent$BuildingItem;", "Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent$FloorItem;", "Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent$ParcelItem;", "Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent$SubstopFooterItem;", "Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent$SubstopHeaderItem;", "Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent$SubstopItem;", "Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent$SubstopStatusHeaderItem;", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class StopHierarchyComponent {

    /* JADX INFO: compiled from: StopHierarchyComponent.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent$BuildingItem;", "Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent;", "place", "Lcom/amazon/rabbit/lasthundredyards/models/Place;", "thumbnailPhotos", "", "Lcom/amazon/rabbit/android/gallery/main/HorizontalImageGalleryBric/ThumbnailPhotoModel;", "children", "state", "Lcom/amazon/rabbit/lasthundredyards/models/SubstopState;", "<init>", "(Lcom/amazon/rabbit/lasthundredyards/models/Place;Ljava/util/List;Ljava/util/List;Lcom/amazon/rabbit/lasthundredyards/models/SubstopState;)V", "getPlace", "()Lcom/amazon/rabbit/lasthundredyards/models/Place;", "getThumbnailPhotos", "()Ljava/util/List;", "getChildren", "getState", "()Lcom/amazon/rabbit/lasthundredyards/models/SubstopState;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BuildingItem extends StopHierarchyComponent {
        private final List<StopHierarchyComponent> children;
        private final Place place;
        private final SubstopState state;
        private final List<ThumbnailPhotoModel> thumbnailPhotos;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public BuildingItem(Place place, List<ThumbnailPhotoModel> thumbnailPhotos, List<? extends StopHierarchyComponent> children, SubstopState state) {
            super(null);
            Intrinsics.checkNotNullParameter(place, "place");
            Intrinsics.checkNotNullParameter(thumbnailPhotos, "thumbnailPhotos");
            Intrinsics.checkNotNullParameter(children, "children");
            Intrinsics.checkNotNullParameter(state, "state");
            this.place = place;
            this.thumbnailPhotos = thumbnailPhotos;
            this.children = children;
            this.state = state;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BuildingItem copy$default(BuildingItem buildingItem, Place place, List list, List list2, SubstopState substopState, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                place = buildingItem.place;
            }
            if ((i2 & 2) != 0) {
                list = buildingItem.thumbnailPhotos;
            }
            if ((i2 & 4) != 0) {
                list2 = buildingItem.children;
            }
            if ((i2 & 8) != 0) {
                substopState = buildingItem.state;
            }
            return buildingItem.copy(place, list, list2, substopState);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Place getPlace() {
            return this.place;
        }

        public final List<ThumbnailPhotoModel> component2() {
            return this.thumbnailPhotos;
        }

        public final List<StopHierarchyComponent> component3() {
            return this.children;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final SubstopState getState() {
            return this.state;
        }

        public final BuildingItem copy(Place place, List<ThumbnailPhotoModel> thumbnailPhotos, List<? extends StopHierarchyComponent> children, SubstopState state) {
            Intrinsics.checkNotNullParameter(place, "place");
            Intrinsics.checkNotNullParameter(thumbnailPhotos, "thumbnailPhotos");
            Intrinsics.checkNotNullParameter(children, "children");
            Intrinsics.checkNotNullParameter(state, "state");
            return new BuildingItem(place, thumbnailPhotos, children, state);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BuildingItem)) {
                return false;
            }
            BuildingItem buildingItem = (BuildingItem) other;
            return Intrinsics.areEqual(this.place, buildingItem.place) && Intrinsics.areEqual(this.thumbnailPhotos, buildingItem.thumbnailPhotos) && Intrinsics.areEqual(this.children, buildingItem.children) && this.state == buildingItem.state;
        }

        public final List<StopHierarchyComponent> getChildren() {
            return this.children;
        }

        public final Place getPlace() {
            return this.place;
        }

        public final SubstopState getState() {
            return this.state;
        }

        public final List<ThumbnailPhotoModel> getThumbnailPhotos() {
            return this.thumbnailPhotos;
        }

        public int hashCode() {
            return this.state.hashCode() + B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(this.place.hashCode() * 31, 31, this.thumbnailPhotos), 31, this.children);
        }

        public String toString() {
            return "BuildingItem(place=" + this.place + ", thumbnailPhotos=" + this.thumbnailPhotos + ", children=" + this.children + ", state=" + this.state + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StopHierarchyComponent.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent$FloorItem;", "Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent;", "floor", "Lcom/amazon/rabbit/lasthundredyards/models/Floor;", "children", "", "<init>", "(Lcom/amazon/rabbit/lasthundredyards/models/Floor;Ljava/util/List;)V", "getFloor", "()Lcom/amazon/rabbit/lasthundredyards/models/Floor;", "getChildren", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FloorItem extends StopHierarchyComponent {
        private final List<StopHierarchyComponent> children;
        private final Floor floor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public FloorItem(Floor floor, List<? extends StopHierarchyComponent> children) {
            super(null);
            Intrinsics.checkNotNullParameter(floor, "floor");
            Intrinsics.checkNotNullParameter(children, "children");
            this.floor = floor;
            this.children = children;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FloorItem copy$default(FloorItem floorItem, Floor floor, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                floor = floorItem.floor;
            }
            if ((i2 & 2) != 0) {
                list = floorItem.children;
            }
            return floorItem.copy(floor, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Floor getFloor() {
            return this.floor;
        }

        public final List<StopHierarchyComponent> component2() {
            return this.children;
        }

        public final FloorItem copy(Floor floor, List<? extends StopHierarchyComponent> children) {
            Intrinsics.checkNotNullParameter(floor, "floor");
            Intrinsics.checkNotNullParameter(children, "children");
            return new FloorItem(floor, children);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FloorItem)) {
                return false;
            }
            FloorItem floorItem = (FloorItem) other;
            return Intrinsics.areEqual(this.floor, floorItem.floor) && Intrinsics.areEqual(this.children, floorItem.children);
        }

        public final List<StopHierarchyComponent> getChildren() {
            return this.children;
        }

        public final Floor getFloor() {
            return this.floor;
        }

        public int hashCode() {
            return this.children.hashCode() + (this.floor.hashCode() * 31);
        }

        public String toString() {
            return "FloorItem(floor=" + this.floor + ", children=" + this.children + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StopHierarchyComponent.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent$ParcelItem;", "Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent;", "substop", "Lcom/amazon/rabbit/lasthundredyards/models/Substop;", "parcel", "Lcom/amazon/rabbit/lasthundredyards/models/Parcel;", "<init>", "(Lcom/amazon/rabbit/lasthundredyards/models/Substop;Lcom/amazon/rabbit/lasthundredyards/models/Parcel;)V", "getSubstop", "()Lcom/amazon/rabbit/lasthundredyards/models/Substop;", "getParcel", "()Lcom/amazon/rabbit/lasthundredyards/models/Parcel;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ParcelItem extends StopHierarchyComponent {
        private final Parcel parcel;
        private final Substop substop;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ParcelItem(Substop substop, Parcel parcel) {
            super(null);
            Intrinsics.checkNotNullParameter(substop, "substop");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            this.substop = substop;
            this.parcel = parcel;
        }

        public static /* synthetic */ ParcelItem copy$default(ParcelItem parcelItem, Substop substop, Parcel parcel, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                substop = parcelItem.substop;
            }
            if ((i2 & 2) != 0) {
                parcel = parcelItem.parcel;
            }
            return parcelItem.copy(substop, parcel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Substop getSubstop() {
            return this.substop;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Parcel getParcel() {
            return this.parcel;
        }

        public final ParcelItem copy(Substop substop, Parcel parcel) {
            Intrinsics.checkNotNullParameter(substop, "substop");
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ParcelItem(substop, parcel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParcelItem)) {
                return false;
            }
            ParcelItem parcelItem = (ParcelItem) other;
            return Intrinsics.areEqual(this.substop, parcelItem.substop) && Intrinsics.areEqual(this.parcel, parcelItem.parcel);
        }

        public final Parcel getParcel() {
            return this.parcel;
        }

        public final Substop getSubstop() {
            return this.substop;
        }

        public int hashCode() {
            return this.parcel.hashCode() + (this.substop.hashCode() * 31);
        }

        public String toString() {
            return "ParcelItem(substop=" + this.substop + ", parcel=" + this.parcel + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StopHierarchyComponent.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent$SubstopFooterItem;", "Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent;", "substopFooterData", "Lcom/amazon/rabbit/android/stopdetail/uitree/SubstopFooterData;", "children", "", "<init>", "(Lcom/amazon/rabbit/android/stopdetail/uitree/SubstopFooterData;Ljava/util/List;)V", "getSubstopFooterData", "()Lcom/amazon/rabbit/android/stopdetail/uitree/SubstopFooterData;", "getChildren", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SubstopFooterItem extends StopHierarchyComponent {
        private final List<StopHierarchyComponent> children;
        private final SubstopFooterData substopFooterData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SubstopFooterItem(SubstopFooterData substopFooterData, List<? extends StopHierarchyComponent> children) {
            super(null);
            Intrinsics.checkNotNullParameter(substopFooterData, "substopFooterData");
            Intrinsics.checkNotNullParameter(children, "children");
            this.substopFooterData = substopFooterData;
            this.children = children;
        }

        public /* synthetic */ SubstopFooterItem(SubstopFooterData substopFooterData, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(substopFooterData, (i2 & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SubstopFooterItem copy$default(SubstopFooterItem substopFooterItem, SubstopFooterData substopFooterData, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                substopFooterData = substopFooterItem.substopFooterData;
            }
            if ((i2 & 2) != 0) {
                list = substopFooterItem.children;
            }
            return substopFooterItem.copy(substopFooterData, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SubstopFooterData getSubstopFooterData() {
            return this.substopFooterData;
        }

        public final List<StopHierarchyComponent> component2() {
            return this.children;
        }

        public final SubstopFooterItem copy(SubstopFooterData substopFooterData, List<? extends StopHierarchyComponent> children) {
            Intrinsics.checkNotNullParameter(substopFooterData, "substopFooterData");
            Intrinsics.checkNotNullParameter(children, "children");
            return new SubstopFooterItem(substopFooterData, children);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubstopFooterItem)) {
                return false;
            }
            SubstopFooterItem substopFooterItem = (SubstopFooterItem) other;
            return Intrinsics.areEqual(this.substopFooterData, substopFooterItem.substopFooterData) && Intrinsics.areEqual(this.children, substopFooterItem.children);
        }

        public final List<StopHierarchyComponent> getChildren() {
            return this.children;
        }

        public final SubstopFooterData getSubstopFooterData() {
            return this.substopFooterData;
        }

        public int hashCode() {
            return this.children.hashCode() + (this.substopFooterData.hashCode() * 31);
        }

        public String toString() {
            return "SubstopFooterItem(substopFooterData=" + this.substopFooterData + ", children=" + this.children + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StopHierarchyComponent.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent$SubstopHeaderItem;", "Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent;", "substopHeaderData", "Lcom/amazon/rabbit/android/stopdetail/uitree/SubstopHeaderData;", "children", "", "<init>", "(Lcom/amazon/rabbit/android/stopdetail/uitree/SubstopHeaderData;Ljava/util/List;)V", "getSubstopHeaderData", "()Lcom/amazon/rabbit/android/stopdetail/uitree/SubstopHeaderData;", "getChildren", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SubstopHeaderItem extends StopHierarchyComponent {
        private final List<StopHierarchyComponent> children;
        private final SubstopHeaderData substopHeaderData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SubstopHeaderItem(SubstopHeaderData substopHeaderData, List<? extends StopHierarchyComponent> children) {
            super(null);
            Intrinsics.checkNotNullParameter(substopHeaderData, "substopHeaderData");
            Intrinsics.checkNotNullParameter(children, "children");
            this.substopHeaderData = substopHeaderData;
            this.children = children;
        }

        public /* synthetic */ SubstopHeaderItem(SubstopHeaderData substopHeaderData, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(substopHeaderData, (i2 & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SubstopHeaderItem copy$default(SubstopHeaderItem substopHeaderItem, SubstopHeaderData substopHeaderData, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                substopHeaderData = substopHeaderItem.substopHeaderData;
            }
            if ((i2 & 2) != 0) {
                list = substopHeaderItem.children;
            }
            return substopHeaderItem.copy(substopHeaderData, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SubstopHeaderData getSubstopHeaderData() {
            return this.substopHeaderData;
        }

        public final List<StopHierarchyComponent> component2() {
            return this.children;
        }

        public final SubstopHeaderItem copy(SubstopHeaderData substopHeaderData, List<? extends StopHierarchyComponent> children) {
            Intrinsics.checkNotNullParameter(substopHeaderData, "substopHeaderData");
            Intrinsics.checkNotNullParameter(children, "children");
            return new SubstopHeaderItem(substopHeaderData, children);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubstopHeaderItem)) {
                return false;
            }
            SubstopHeaderItem substopHeaderItem = (SubstopHeaderItem) other;
            return Intrinsics.areEqual(this.substopHeaderData, substopHeaderItem.substopHeaderData) && Intrinsics.areEqual(this.children, substopHeaderItem.children);
        }

        public final List<StopHierarchyComponent> getChildren() {
            return this.children;
        }

        public final SubstopHeaderData getSubstopHeaderData() {
            return this.substopHeaderData;
        }

        public int hashCode() {
            return this.children.hashCode() + (this.substopHeaderData.hashCode() * 31);
        }

        public String toString() {
            return "SubstopHeaderItem(substopHeaderData=" + this.substopHeaderData + ", children=" + this.children + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StopHierarchyComponent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent$SubstopItem;", "Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent;", "substop", "Lcom/amazon/rabbit/lasthundredyards/models/Substop;", "<init>", "(Lcom/amazon/rabbit/lasthundredyards/models/Substop;)V", "getSubstop", "()Lcom/amazon/rabbit/lasthundredyards/models/Substop;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SubstopItem extends StopHierarchyComponent {
        private final Substop substop;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SubstopItem(Substop substop) {
            super(null);
            Intrinsics.checkNotNullParameter(substop, "substop");
            this.substop = substop;
        }

        public static /* synthetic */ SubstopItem copy$default(SubstopItem substopItem, Substop substop, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                substop = substopItem.substop;
            }
            return substopItem.copy(substop);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Substop getSubstop() {
            return this.substop;
        }

        public final SubstopItem copy(Substop substop) {
            Intrinsics.checkNotNullParameter(substop, "substop");
            return new SubstopItem(substop);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SubstopItem) && Intrinsics.areEqual(this.substop, ((SubstopItem) other).substop);
        }

        public final Substop getSubstop() {
            return this.substop;
        }

        public int hashCode() {
            return this.substop.hashCode();
        }

        public String toString() {
            return "SubstopItem(substop=" + this.substop + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: StopHierarchyComponent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent$SubstopStatusHeaderItem;", "Lcom/amazon/rabbit/android/stopdetail/uitree/StopHierarchyComponent;", "count", "", "isReattemptable", "", "children", "", "<init>", "(IZLjava/util/List;)V", "getCount", "()I", "()Z", "getChildren", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SubstopStatusHeaderItem extends StopHierarchyComponent {
        private final List<StopHierarchyComponent> children;
        private final int count;
        private final boolean isReattemptable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SubstopStatusHeaderItem(int i2, boolean z2, List<? extends StopHierarchyComponent> children) {
            super(null);
            Intrinsics.checkNotNullParameter(children, "children");
            this.count = i2;
            this.isReattemptable = z2;
            this.children = children;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SubstopStatusHeaderItem copy$default(SubstopStatusHeaderItem substopStatusHeaderItem, int i2, boolean z2, List list, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = substopStatusHeaderItem.count;
            }
            if ((i3 & 2) != 0) {
                z2 = substopStatusHeaderItem.isReattemptable;
            }
            if ((i3 & 4) != 0) {
                list = substopStatusHeaderItem.children;
            }
            return substopStatusHeaderItem.copy(i2, z2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsReattemptable() {
            return this.isReattemptable;
        }

        public final List<StopHierarchyComponent> component3() {
            return this.children;
        }

        public final SubstopStatusHeaderItem copy(int count, boolean isReattemptable, List<? extends StopHierarchyComponent> children) {
            Intrinsics.checkNotNullParameter(children, "children");
            return new SubstopStatusHeaderItem(count, isReattemptable, children);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubstopStatusHeaderItem)) {
                return false;
            }
            SubstopStatusHeaderItem substopStatusHeaderItem = (SubstopStatusHeaderItem) other;
            return this.count == substopStatusHeaderItem.count && this.isReattemptable == substopStatusHeaderItem.isReattemptable && Intrinsics.areEqual(this.children, substopStatusHeaderItem.children);
        }

        public final List<StopHierarchyComponent> getChildren() {
            return this.children;
        }

        public final int getCount() {
            return this.count;
        }

        public int hashCode() {
            return this.children.hashCode() + J$$ExternalSyntheticOutline0.m(Integer.hashCode(this.count) * 31, 31, this.isReattemptable);
        }

        public final boolean isReattemptable() {
            return this.isReattemptable;
        }

        public String toString() {
            int i2 = this.count;
            boolean z2 = this.isReattemptable;
            List<StopHierarchyComponent> list = this.children;
            StringBuilder sb = new StringBuilder("SubstopStatusHeaderItem(count=");
            sb.append(i2);
            sb.append(", isReattemptable=");
            sb.append(z2);
            sb.append(", children=");
            return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private StopHierarchyComponent() {
    }

    public /* synthetic */ StopHierarchyComponent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
