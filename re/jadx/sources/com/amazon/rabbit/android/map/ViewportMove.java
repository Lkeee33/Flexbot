package com.amazon.rabbit.android.map;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.uimanager.ViewProps;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapModels.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/map/ViewportMove;", "", "<init>", "()V", "Companion", "CenterTargetWithCurrentZoom", "CenterOnTarget", "ShowAllTargets", "Lcom/amazon/rabbit/android/map/ViewportMove$CenterOnTarget;", "Lcom/amazon/rabbit/android/map/ViewportMove$CenterTargetWithCurrentZoom;", "Lcom/amazon/rabbit/android/map/ViewportMove$ShowAllTargets;", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ViewportMove {
    public static final int DEFAULT_PADDING = 250;
    private static final float DEFAULT_ZOOM_LEVEL = 10.0f;

    /* JADX INFO: compiled from: MapModels.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/map/ViewportMove$CenterOnTarget;", "Lcom/amazon/rabbit/android/map/ViewportMove;", TypedValues.AttributesType.S_TARGET, "Lcom/amazon/rabbit/android/map/LatLng;", "zoomLevel", "", "<init>", "(Lcom/amazon/rabbit/android/map/LatLng;F)V", "getTarget", "()Lcom/amazon/rabbit/android/map/LatLng;", "getZoomLevel", "()F", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CenterOnTarget extends ViewportMove {
        private final LatLng target;
        private final float zoomLevel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CenterOnTarget(LatLng target, float f2) {
            super(null);
            Intrinsics.checkNotNullParameter(target, "target");
            this.target = target;
            this.zoomLevel = f2;
        }

        public /* synthetic */ CenterOnTarget(LatLng latLng, float f2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(latLng, (i2 & 2) != 0 ? 10.0f : f2);
        }

        public static /* synthetic */ CenterOnTarget copy$default(CenterOnTarget centerOnTarget, LatLng latLng, float f2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                latLng = centerOnTarget.target;
            }
            if ((i2 & 2) != 0) {
                f2 = centerOnTarget.zoomLevel;
            }
            return centerOnTarget.copy(latLng, f2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LatLng getTarget() {
            return this.target;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getZoomLevel() {
            return this.zoomLevel;
        }

        public final CenterOnTarget copy(LatLng target, float zoomLevel) {
            Intrinsics.checkNotNullParameter(target, "target");
            return new CenterOnTarget(target, zoomLevel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CenterOnTarget)) {
                return false;
            }
            CenterOnTarget centerOnTarget = (CenterOnTarget) other;
            return Intrinsics.areEqual(this.target, centerOnTarget.target) && Float.compare(this.zoomLevel, centerOnTarget.zoomLevel) == 0;
        }

        public final LatLng getTarget() {
            return this.target;
        }

        public final float getZoomLevel() {
            return this.zoomLevel;
        }

        public int hashCode() {
            return Float.hashCode(this.zoomLevel) + (this.target.hashCode() * 31);
        }

        public String toString() {
            return "CenterOnTarget(target=" + this.target + ", zoomLevel=" + this.zoomLevel + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: MapModels.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/map/ViewportMove$CenterTargetWithCurrentZoom;", "Lcom/amazon/rabbit/android/map/ViewportMove;", TypedValues.AttributesType.S_TARGET, "Lcom/amazon/rabbit/android/map/LatLng;", "<init>", "(Lcom/amazon/rabbit/android/map/LatLng;)V", "getTarget", "()Lcom/amazon/rabbit/android/map/LatLng;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CenterTargetWithCurrentZoom extends ViewportMove {
        private final LatLng target;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CenterTargetWithCurrentZoom(LatLng target) {
            super(null);
            Intrinsics.checkNotNullParameter(target, "target");
            this.target = target;
        }

        public static /* synthetic */ CenterTargetWithCurrentZoom copy$default(CenterTargetWithCurrentZoom centerTargetWithCurrentZoom, LatLng latLng, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                latLng = centerTargetWithCurrentZoom.target;
            }
            return centerTargetWithCurrentZoom.copy(latLng);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LatLng getTarget() {
            return this.target;
        }

        public final CenterTargetWithCurrentZoom copy(LatLng target) {
            Intrinsics.checkNotNullParameter(target, "target");
            return new CenterTargetWithCurrentZoom(target);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CenterTargetWithCurrentZoom) && Intrinsics.areEqual(this.target, ((CenterTargetWithCurrentZoom) other).target);
        }

        public final LatLng getTarget() {
            return this.target;
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        public String toString() {
            return "CenterTargetWithCurrentZoom(target=" + this.target + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: MapModels.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/map/ViewportMove$ShowAllTargets;", "Lcom/amazon/rabbit/android/map/ViewportMove;", "targets", "", "Lcom/amazon/rabbit/android/map/LatLng;", ViewProps.PADDING, "", "<init>", "(Ljava/util/Set;I)V", "getTargets", "()Ljava/util/Set;", "getPadding", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowAllTargets extends ViewportMove {
        private final int padding;
        private final Set<LatLng> targets;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowAllTargets(Set<LatLng> targets, int i2) {
            super(null);
            Intrinsics.checkNotNullParameter(targets, "targets");
            this.targets = targets;
            this.padding = i2;
        }

        public /* synthetic */ ShowAllTargets(Set set, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(set, (i3 & 2) != 0 ? 250 : i2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ShowAllTargets copy$default(ShowAllTargets showAllTargets, Set set, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                set = showAllTargets.targets;
            }
            if ((i3 & 2) != 0) {
                i2 = showAllTargets.padding;
            }
            return showAllTargets.copy(set, i2);
        }

        public final Set<LatLng> component1() {
            return this.targets;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPadding() {
            return this.padding;
        }

        public final ShowAllTargets copy(Set<LatLng> targets, int padding) {
            Intrinsics.checkNotNullParameter(targets, "targets");
            return new ShowAllTargets(targets, padding);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowAllTargets)) {
                return false;
            }
            ShowAllTargets showAllTargets = (ShowAllTargets) other;
            return Intrinsics.areEqual(this.targets, showAllTargets.targets) && this.padding == showAllTargets.padding;
        }

        public final int getPadding() {
            return this.padding;
        }

        public final Set<LatLng> getTargets() {
            return this.targets;
        }

        public int hashCode() {
            return Integer.hashCode(this.padding) + (this.targets.hashCode() * 31);
        }

        public String toString() {
            return "ShowAllTargets(targets=" + this.targets + ", padding=" + this.padding + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ViewportMove() {
    }

    public /* synthetic */ ViewportMove(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
