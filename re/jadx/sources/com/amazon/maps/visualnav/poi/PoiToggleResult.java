package com.amazon.maps.visualnav.poi;

import com.amazon.geospatial.poi.PoiTravelData;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiToggleResult.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/maps/visualnav/poi/PoiToggleResult;", "", "<init>", "()V", "NoOp", "Deselected", "Selected", "Lcom/amazon/maps/visualnav/poi/PoiToggleResult$Deselected;", "Lcom/amazon/maps/visualnav/poi/PoiToggleResult$NoOp;", "Lcom/amazon/maps/visualnav/poi/PoiToggleResult$Selected;", "VisualNavigationAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PoiToggleResult {

    /* JADX INFO: compiled from: PoiToggleResult.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/maps/visualnav/poi/PoiToggleResult$Deselected;", "Lcom/amazon/maps/visualnav/poi/PoiToggleResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualNavigationAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Deselected extends PoiToggleResult {
        public static final Deselected INSTANCE = new Deselected();

        private Deselected() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Deselected);
        }

        public int hashCode() {
            return -1020082408;
        }

        public String toString() {
            return "Deselected";
        }
    }

    /* JADX INFO: compiled from: PoiToggleResult.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/maps/visualnav/poi/PoiToggleResult$NoOp;", "Lcom/amazon/maps/visualnav/poi/PoiToggleResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualNavigationAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NoOp extends PoiToggleResult {
        public static final NoOp INSTANCE = new NoOp();

        private NoOp() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NoOp);
        }

        public int hashCode() {
            return -2120879746;
        }

        public String toString() {
            return "NoOp";
        }
    }

    /* JADX INFO: compiled from: PoiToggleResult.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/maps/visualnav/poi/PoiToggleResult$Selected;", "Lcom/amazon/maps/visualnav/poi/PoiToggleResult;", "poi", "Lcom/amazon/geospatial/poi/PoiTravelData;", "<init>", "(Lcom/amazon/geospatial/poi/PoiTravelData;)V", "getPoi", "()Lcom/amazon/geospatial/poi/PoiTravelData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VisualNavigationAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Selected extends PoiToggleResult {
        private final PoiTravelData poi;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Selected(PoiTravelData poi) {
            super(null);
            Intrinsics.checkNotNullParameter(poi, "poi");
            this.poi = poi;
        }

        public static /* synthetic */ Selected copy$default(Selected selected, PoiTravelData poiTravelData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                poiTravelData = selected.poi;
            }
            return selected.copy(poiTravelData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PoiTravelData getPoi() {
            return this.poi;
        }

        public final Selected copy(PoiTravelData poi) {
            Intrinsics.checkNotNullParameter(poi, "poi");
            return new Selected(poi);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Selected) && Intrinsics.areEqual(this.poi, ((Selected) other).poi);
        }

        public final PoiTravelData getPoi() {
            return this.poi;
        }

        public int hashCode() {
            return this.poi.hashCode();
        }

        public String toString() {
            return "Selected(poi=" + this.poi + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private PoiToggleResult() {
    }

    public /* synthetic */ PoiToggleResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
