package com.amazon.rabbit.geostudio.models;

import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitGeoStudioStopSelection.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioStopSelection;", "", MagicStopsDaoConstants.TABLE_STOPS, "", "Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioStop;", "currentStopId", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getStops", "()Ljava/util/List;", "getCurrentStopId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitGeoStudioIntegrationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RabbitGeoStudioStopSelection {
    private final String currentStopId;
    private final List<RabbitGeoStudioStop> stops;

    /* JADX WARN: Multi-variable type inference failed */
    public RabbitGeoStudioStopSelection() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public RabbitGeoStudioStopSelection(List<RabbitGeoStudioStop> stops, String str) {
        Intrinsics.checkNotNullParameter(stops, "stops");
        this.stops = stops;
        this.currentStopId = str;
    }

    public /* synthetic */ RabbitGeoStudioStopSelection(List list, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i2 & 2) != 0 ? null : str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RabbitGeoStudioStopSelection copy$default(RabbitGeoStudioStopSelection rabbitGeoStudioStopSelection, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = rabbitGeoStudioStopSelection.stops;
        }
        if ((i2 & 2) != 0) {
            str = rabbitGeoStudioStopSelection.currentStopId;
        }
        return rabbitGeoStudioStopSelection.copy(list, str);
    }

    public final List<RabbitGeoStudioStop> component1() {
        return this.stops;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCurrentStopId() {
        return this.currentStopId;
    }

    public final RabbitGeoStudioStopSelection copy(List<RabbitGeoStudioStop> stops, String currentStopId) {
        Intrinsics.checkNotNullParameter(stops, "stops");
        return new RabbitGeoStudioStopSelection(stops, currentStopId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RabbitGeoStudioStopSelection)) {
            return false;
        }
        RabbitGeoStudioStopSelection rabbitGeoStudioStopSelection = (RabbitGeoStudioStopSelection) other;
        return Intrinsics.areEqual(this.stops, rabbitGeoStudioStopSelection.stops) && Intrinsics.areEqual(this.currentStopId, rabbitGeoStudioStopSelection.currentStopId);
    }

    public final String getCurrentStopId() {
        return this.currentStopId;
    }

    public final List<RabbitGeoStudioStop> getStops() {
        return this.stops;
    }

    public int hashCode() {
        int iHashCode = this.stops.hashCode() * 31;
        String str = this.currentStopId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return Fragment$$ExternalSyntheticOutline0.m("RabbitGeoStudioStopSelection(stops=", ", currentStopId=", this.currentStopId, CrashDetailKeys.CLOSED_PARENTHESIS, this.stops);
    }
}
