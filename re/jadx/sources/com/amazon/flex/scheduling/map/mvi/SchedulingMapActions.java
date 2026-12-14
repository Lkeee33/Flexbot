package com.amazon.flex.scheduling.map.mvi;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.map.models.SchedulingMapAnnotation;
import com.amazon.flex.scheduling.map.models.SchedulingMapCameraMode;
import com.amazon.flex.scheduling.map.models.SchedulingMapCoverage;
import com.amazon.flex.scheduling.map.models.SchedulingMapReachRing;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingMapActions.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapActions;", "", "AddMapMarkers", "SetPolygon", "ClearPolygon", "ClearMap", "SetReachRing", "SetCameraMode", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SchedulingMapActions {

    /* JADX INFO: compiled from: SchedulingMapActions.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapActions$AddMapMarkers;", "Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapActions;", "schedulingMapAnnotations", "", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapAnnotation;", "<init>", "(Ljava/util/List;)V", "getSchedulingMapAnnotations", "()Ljava/util/List;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AddMapMarkers implements SchedulingMapActions {
        public static final int $stable = 8;
        private final List<SchedulingMapAnnotation> schedulingMapAnnotations;

        public AddMapMarkers(List<SchedulingMapAnnotation> schedulingMapAnnotations) {
            Intrinsics.checkNotNullParameter(schedulingMapAnnotations, "schedulingMapAnnotations");
            this.schedulingMapAnnotations = schedulingMapAnnotations;
        }

        public final List<SchedulingMapAnnotation> getSchedulingMapAnnotations() {
            return this.schedulingMapAnnotations;
        }
    }

    /* JADX INFO: compiled from: SchedulingMapActions.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapActions$ClearMap;", "Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapActions;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ClearMap implements SchedulingMapActions {
        public static final int $stable = 0;
        public static final ClearMap INSTANCE = new ClearMap();

        private ClearMap() {
        }
    }

    /* JADX INFO: compiled from: SchedulingMapActions.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapActions$ClearPolygon;", "Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapActions;", "<init>", "()V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ClearPolygon implements SchedulingMapActions {
        public static final int $stable = 0;
        public static final ClearPolygon INSTANCE = new ClearPolygon();

        private ClearPolygon() {
        }
    }

    /* JADX INFO: compiled from: SchedulingMapActions.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapActions$SetCameraMode;", "Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapActions;", "cameraMode", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapCameraMode;", "<init>", "(Lcom/amazon/flex/scheduling/map/models/SchedulingMapCameraMode;)V", "getCameraMode", "()Lcom/amazon/flex/scheduling/map/models/SchedulingMapCameraMode;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SetCameraMode implements SchedulingMapActions {
        public static final int $stable = 8;
        private final SchedulingMapCameraMode cameraMode;

        public SetCameraMode(SchedulingMapCameraMode cameraMode) {
            Intrinsics.checkNotNullParameter(cameraMode, "cameraMode");
            this.cameraMode = cameraMode;
        }

        public final SchedulingMapCameraMode getCameraMode() {
            return this.cameraMode;
        }
    }

    /* JADX INFO: compiled from: SchedulingMapActions.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapActions$SetPolygon;", "Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapActions;", "schedulingMapCoverage", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapCoverage;", "labelText", "", "<init>", "(Lcom/amazon/flex/scheduling/map/models/SchedulingMapCoverage;Ljava/lang/String;)V", "getSchedulingMapCoverage", "()Lcom/amazon/flex/scheduling/map/models/SchedulingMapCoverage;", "getLabelText", "()Ljava/lang/String;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SetPolygon implements SchedulingMapActions {
        public static final int $stable = 8;
        private final String labelText;
        private final SchedulingMapCoverage schedulingMapCoverage;

        public SetPolygon(SchedulingMapCoverage schedulingMapCoverage, String str) {
            Intrinsics.checkNotNullParameter(schedulingMapCoverage, "schedulingMapCoverage");
            this.schedulingMapCoverage = schedulingMapCoverage;
            this.labelText = str;
        }

        public /* synthetic */ SetPolygon(SchedulingMapCoverage schedulingMapCoverage, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(schedulingMapCoverage, (i2 & 2) != 0 ? null : str);
        }

        public final String getLabelText() {
            return this.labelText;
        }

        public final SchedulingMapCoverage getSchedulingMapCoverage() {
            return this.schedulingMapCoverage;
        }
    }

    /* JADX INFO: compiled from: SchedulingMapActions.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapActions$SetReachRing;", "Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapActions;", "reachRing", "Lcom/amazon/flex/scheduling/map/models/SchedulingMapReachRing;", "<init>", "(Lcom/amazon/flex/scheduling/map/models/SchedulingMapReachRing;)V", "getReachRing", "()Lcom/amazon/flex/scheduling/map/models/SchedulingMapReachRing;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SetReachRing implements SchedulingMapActions {
        public static final int $stable = 8;
        private final SchedulingMapReachRing reachRing;

        public SetReachRing(SchedulingMapReachRing schedulingMapReachRing) {
            this.reachRing = schedulingMapReachRing;
        }

        public final SchedulingMapReachRing getReachRing() {
            return this.reachRing;
        }
    }
}
