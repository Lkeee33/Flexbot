package com.amazon.flex.scheduling.unified.endofroute;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.vegas.presentation.models.VegasRow;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EndOfRouteModel.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/unified/endofroute/EndOfRouteModel;", "", "readyForMoreRow", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow$SimpleHeaderRowModel;", "stationBoxModel", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow$BoxModel;", "<init>", "(Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow$SimpleHeaderRowModel;Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow$BoxModel;)V", "getReadyForMoreRow", "()Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow$SimpleHeaderRowModel;", "getStationBoxModel", "()Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow$BoxModel;", "setStationBoxModel", "(Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow$BoxModel;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EndOfRouteModel {
    public static final int $stable = 8;
    private final VegasRow.SimpleHeaderRowModel readyForMoreRow;
    private VegasRow.BoxModel stationBoxModel;

    public EndOfRouteModel(VegasRow.SimpleHeaderRowModel readyForMoreRow, VegasRow.BoxModel stationBoxModel) {
        Intrinsics.checkNotNullParameter(readyForMoreRow, "readyForMoreRow");
        Intrinsics.checkNotNullParameter(stationBoxModel, "stationBoxModel");
        this.readyForMoreRow = readyForMoreRow;
        this.stationBoxModel = stationBoxModel;
    }

    public static /* synthetic */ EndOfRouteModel copy$default(EndOfRouteModel endOfRouteModel, VegasRow.SimpleHeaderRowModel simpleHeaderRowModel, VegasRow.BoxModel boxModel, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            simpleHeaderRowModel = endOfRouteModel.readyForMoreRow;
        }
        if ((i2 & 2) != 0) {
            boxModel = endOfRouteModel.stationBoxModel;
        }
        return endOfRouteModel.copy(simpleHeaderRowModel, boxModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VegasRow.SimpleHeaderRowModel getReadyForMoreRow() {
        return this.readyForMoreRow;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VegasRow.BoxModel getStationBoxModel() {
        return this.stationBoxModel;
    }

    public final EndOfRouteModel copy(VegasRow.SimpleHeaderRowModel readyForMoreRow, VegasRow.BoxModel stationBoxModel) {
        Intrinsics.checkNotNullParameter(readyForMoreRow, "readyForMoreRow");
        Intrinsics.checkNotNullParameter(stationBoxModel, "stationBoxModel");
        return new EndOfRouteModel(readyForMoreRow, stationBoxModel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EndOfRouteModel)) {
            return false;
        }
        EndOfRouteModel endOfRouteModel = (EndOfRouteModel) other;
        return Intrinsics.areEqual(this.readyForMoreRow, endOfRouteModel.readyForMoreRow) && Intrinsics.areEqual(this.stationBoxModel, endOfRouteModel.stationBoxModel);
    }

    public final VegasRow.SimpleHeaderRowModel getReadyForMoreRow() {
        return this.readyForMoreRow;
    }

    public final VegasRow.BoxModel getStationBoxModel() {
        return this.stationBoxModel;
    }

    public int hashCode() {
        return this.stationBoxModel.hashCode() + (this.readyForMoreRow.hashCode() * 31);
    }

    public final void setStationBoxModel(VegasRow.BoxModel boxModel) {
        Intrinsics.checkNotNullParameter(boxModel, "<set-?>");
        this.stationBoxModel = boxModel;
    }

    public String toString() {
        return "EndOfRouteModel(readyForMoreRow=" + this.readyForMoreRow + ", stationBoxModel=" + this.stationBoxModel + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
