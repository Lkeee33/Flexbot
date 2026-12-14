package com.amazon.flex.scheduling.instantoffers.ui.reach;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InstantOfferReachCopy.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/flex/scheduling/instantoffers/ui/reach/InstantOfferReachCopy;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "ringLabel", "", "radiusMinutes", "", "stationPolygonLabel", "getStationPolygonLabel", "()Ljava/lang/String;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InstantOfferReachCopy {
    public static final int $stable = 8;
    private final Context context;

    public InstantOfferReachCopy(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final String getStationPolygonLabel() {
        String string = this.context.getString(R.string.instant_offers_reach_station_polygon_label);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String ringLabel(int radiusMinutes) {
        String quantityString = this.context.getResources().getQuantityString(R.plurals.instant_offers_reach_ring_label, radiusMinutes, Integer.valueOf(radiusMinutes));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }
}
