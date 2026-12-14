package com.amazon.rabbit.android.map.brics;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.map.LatLng;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapRouter.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/map/brics/MarkerClickEvent;", "", "<init>", "()V", "CustomMarkerClicked", "CustomMapCircleClicked", "Lcom/amazon/rabbit/android/map/brics/MarkerClickEvent$CustomMapCircleClicked;", "Lcom/amazon/rabbit/android/map/brics/MarkerClickEvent$CustomMarkerClicked;", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MarkerClickEvent {

    /* JADX INFO: compiled from: MapRouter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/map/brics/MarkerClickEvent$CustomMapCircleClicked;", "Lcom/amazon/rabbit/android/map/brics/MarkerClickEvent;", "centerPosition", "Lcom/amazon/rabbit/android/map/LatLng;", "<init>", "(Lcom/amazon/rabbit/android/map/LatLng;)V", "getCenterPosition", "()Lcom/amazon/rabbit/android/map/LatLng;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CustomMapCircleClicked extends MarkerClickEvent {
        private final LatLng centerPosition;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomMapCircleClicked(LatLng centerPosition) {
            super(null);
            Intrinsics.checkNotNullParameter(centerPosition, "centerPosition");
            this.centerPosition = centerPosition;
        }

        public static /* synthetic */ CustomMapCircleClicked copy$default(CustomMapCircleClicked customMapCircleClicked, LatLng latLng, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                latLng = customMapCircleClicked.centerPosition;
            }
            return customMapCircleClicked.copy(latLng);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LatLng getCenterPosition() {
            return this.centerPosition;
        }

        public final CustomMapCircleClicked copy(LatLng centerPosition) {
            Intrinsics.checkNotNullParameter(centerPosition, "centerPosition");
            return new CustomMapCircleClicked(centerPosition);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CustomMapCircleClicked) && Intrinsics.areEqual(this.centerPosition, ((CustomMapCircleClicked) other).centerPosition);
        }

        public final LatLng getCenterPosition() {
            return this.centerPosition;
        }

        public int hashCode() {
            return this.centerPosition.hashCode();
        }

        public String toString() {
            return "CustomMapCircleClicked(centerPosition=" + this.centerPosition + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: MapRouter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/map/brics/MarkerClickEvent$CustomMarkerClicked;", "Lcom/amazon/rabbit/android/map/brics/MarkerClickEvent;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CustomMarkerClicked extends MarkerClickEvent {
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomMarkerClicked(String id) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public static /* synthetic */ CustomMarkerClicked copy$default(CustomMarkerClicked customMarkerClicked, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = customMarkerClicked.id;
            }
            return customMarkerClicked.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final CustomMarkerClicked copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new CustomMarkerClicked(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CustomMarkerClicked) && Intrinsics.areEqual(this.id, ((CustomMarkerClicked) other).id);
        }

        public final String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("CustomMarkerClicked(id=", this.id, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private MarkerClickEvent() {
    }

    public /* synthetic */ MarkerClickEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
