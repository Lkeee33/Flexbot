package com.amazon.geostudio.sdk.gateway;

import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: StopSelectionSnapshot.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B!\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/geostudio/sdk/gateway/StopSelectionSnapshot;", "", MagicStopsDaoConstants.TABLE_STOPS, "", "Lcom/amazon/geostudio/sdk/gateway/StopSelectionStop;", "currentStopId", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getStops", "()Ljava/util/List;", "getCurrentStopId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StopSelectionSnapshot {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String currentStopId;
    private final List<StopSelectionStop> stops;

    /* JADX INFO: compiled from: StopSelectionSnapshot.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudio/sdk/gateway/StopSelectionSnapshot$Companion;", "", "<init>", "()V", "of", "Lcom/amazon/geostudio/sdk/gateway/StopSelectionSnapshot;", MagicStopsDaoConstants.TABLE_STOPS, "", "Lcom/amazon/geostudio/sdk/gateway/StopSelectionStop;", "currentStopId", "", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ StopSelectionSnapshot of$default(Companion companion, List list, String str, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                str = null;
            }
            return companion.of(list, str);
        }

        public final StopSelectionSnapshot of(List<StopSelectionStop> stops, String currentStopId) {
            String string;
            Intrinsics.checkNotNullParameter(stops, "stops");
            String str = null;
            if (currentStopId == null || (string = StringsKt__StringsKt.trim((CharSequence) currentStopId).toString()) == null || string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                List<StopSelectionStop> list = stops;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((StopSelectionStop) it.next()).getStopId(), string)) {
                            str = string;
                            break;
                        }
                    }
                }
            }
            return new StopSelectionSnapshot(stops, str);
        }
    }

    public StopSelectionSnapshot(List<StopSelectionStop> stops, String str) {
        Intrinsics.checkNotNullParameter(stops, "stops");
        this.stops = stops;
        this.currentStopId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StopSelectionSnapshot copy$default(StopSelectionSnapshot stopSelectionSnapshot, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = stopSelectionSnapshot.stops;
        }
        if ((i2 & 2) != 0) {
            str = stopSelectionSnapshot.currentStopId;
        }
        return stopSelectionSnapshot.copy(list, str);
    }

    public final List<StopSelectionStop> component1() {
        return this.stops;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCurrentStopId() {
        return this.currentStopId;
    }

    public final StopSelectionSnapshot copy(List<StopSelectionStop> stops, String currentStopId) {
        Intrinsics.checkNotNullParameter(stops, "stops");
        return new StopSelectionSnapshot(stops, currentStopId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StopSelectionSnapshot)) {
            return false;
        }
        StopSelectionSnapshot stopSelectionSnapshot = (StopSelectionSnapshot) other;
        return Intrinsics.areEqual(this.stops, stopSelectionSnapshot.stops) && Intrinsics.areEqual(this.currentStopId, stopSelectionSnapshot.currentStopId);
    }

    public final String getCurrentStopId() {
        return this.currentStopId;
    }

    public final List<StopSelectionStop> getStops() {
        return this.stops;
    }

    public int hashCode() {
        int iHashCode = this.stops.hashCode() * 31;
        String str = this.currentStopId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return Fragment$$ExternalSyntheticOutline0.m("StopSelectionSnapshot(stops=", ", currentStopId=", this.currentStopId, CrashDetailKeys.CLOSED_PARENTHESIS, this.stops);
    }
}
