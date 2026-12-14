package com.amazon.rabbit.activityhub.presentation.view.milestoneprogress;

import androidx.annotation.DimenRes;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.standingsV3.model.DisplayOrientation;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MilestonesProgressBarViewState.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/activityhub/presentation/view/milestoneprogress/MilestonesProgressBarViewState;", "", "segmentViewStates", "", "Lcom/amazon/rabbit/activityhub/presentation/view/milestoneprogress/MilestonesProgressBarSegmentViewState;", "displayMode", "Lcom/amazon/rabbit/activityhub/presentation/view/milestoneprogress/MilestonesProgressBarDisplayMode;", "orientation", "Lcom/amazon/rabbit/activityhub/standingsV3/model/DisplayOrientation;", "barThickness", "", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/activityhub/presentation/view/milestoneprogress/MilestonesProgressBarDisplayMode;Lcom/amazon/rabbit/activityhub/standingsV3/model/DisplayOrientation;I)V", "getSegmentViewStates", "()Ljava/util/List;", "getDisplayMode", "()Lcom/amazon/rabbit/activityhub/presentation/view/milestoneprogress/MilestonesProgressBarDisplayMode;", "getOrientation", "()Lcom/amazon/rabbit/activityhub/standingsV3/model/DisplayOrientation;", "getBarThickness", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MilestonesProgressBarViewState {
    public static final int $stable = 8;
    private final int barThickness;
    private final MilestonesProgressBarDisplayMode displayMode;
    private final DisplayOrientation orientation;
    private final List<MilestonesProgressBarSegmentViewState> segmentViewStates;

    public MilestonesProgressBarViewState(List<MilestonesProgressBarSegmentViewState> segmentViewStates, MilestonesProgressBarDisplayMode displayMode, DisplayOrientation orientation, @DimenRes int i2) {
        Intrinsics.checkNotNullParameter(segmentViewStates, "segmentViewStates");
        Intrinsics.checkNotNullParameter(displayMode, "displayMode");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        this.segmentViewStates = segmentViewStates;
        this.displayMode = displayMode;
        this.orientation = orientation;
        this.barThickness = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MilestonesProgressBarViewState copy$default(MilestonesProgressBarViewState milestonesProgressBarViewState, List list, MilestonesProgressBarDisplayMode milestonesProgressBarDisplayMode, DisplayOrientation displayOrientation, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = milestonesProgressBarViewState.segmentViewStates;
        }
        if ((i3 & 2) != 0) {
            milestonesProgressBarDisplayMode = milestonesProgressBarViewState.displayMode;
        }
        if ((i3 & 4) != 0) {
            displayOrientation = milestonesProgressBarViewState.orientation;
        }
        if ((i3 & 8) != 0) {
            i2 = milestonesProgressBarViewState.barThickness;
        }
        return milestonesProgressBarViewState.copy(list, milestonesProgressBarDisplayMode, displayOrientation, i2);
    }

    public final List<MilestonesProgressBarSegmentViewState> component1() {
        return this.segmentViewStates;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MilestonesProgressBarDisplayMode getDisplayMode() {
        return this.displayMode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DisplayOrientation getOrientation() {
        return this.orientation;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getBarThickness() {
        return this.barThickness;
    }

    public final MilestonesProgressBarViewState copy(List<MilestonesProgressBarSegmentViewState> segmentViewStates, MilestonesProgressBarDisplayMode displayMode, DisplayOrientation orientation, @DimenRes int barThickness) {
        Intrinsics.checkNotNullParameter(segmentViewStates, "segmentViewStates");
        Intrinsics.checkNotNullParameter(displayMode, "displayMode");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        return new MilestonesProgressBarViewState(segmentViewStates, displayMode, orientation, barThickness);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MilestonesProgressBarViewState)) {
            return false;
        }
        MilestonesProgressBarViewState milestonesProgressBarViewState = (MilestonesProgressBarViewState) other;
        return Intrinsics.areEqual(this.segmentViewStates, milestonesProgressBarViewState.segmentViewStates) && this.displayMode == milestonesProgressBarViewState.displayMode && this.orientation == milestonesProgressBarViewState.orientation && this.barThickness == milestonesProgressBarViewState.barThickness;
    }

    public final int getBarThickness() {
        return this.barThickness;
    }

    public final MilestonesProgressBarDisplayMode getDisplayMode() {
        return this.displayMode;
    }

    public final DisplayOrientation getOrientation() {
        return this.orientation;
    }

    public final List<MilestonesProgressBarSegmentViewState> getSegmentViewStates() {
        return this.segmentViewStates;
    }

    public int hashCode() {
        return Integer.hashCode(this.barThickness) + ((this.orientation.hashCode() + ((this.displayMode.hashCode() + (this.segmentViewStates.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "MilestonesProgressBarViewState(segmentViewStates=" + this.segmentViewStates + ", displayMode=" + this.displayMode + ", orientation=" + this.orientation + ", barThickness=" + this.barThickness + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
