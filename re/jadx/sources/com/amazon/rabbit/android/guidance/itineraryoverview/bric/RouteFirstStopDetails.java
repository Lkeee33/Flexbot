package com.amazon.rabbit.android.guidance.itineraryoverview.bric;

import a.D$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShowItineraryOverviewContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/RouteFirstStopDetails;", "", "displayString", "", "sequenceNumber", "", "types", "", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "getDisplayString", "()Ljava/lang/String;", "getSequenceNumber", "()I", "getTypes", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteFirstStopDetails {
    private final String displayString;
    private final int sequenceNumber;
    private final List<String> types;

    public RouteFirstStopDetails(String displayString, int i2, List<String> types) {
        Intrinsics.checkNotNullParameter(displayString, "displayString");
        Intrinsics.checkNotNullParameter(types, "types");
        this.displayString = displayString;
        this.sequenceNumber = i2;
        this.types = types;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RouteFirstStopDetails copy$default(RouteFirstStopDetails routeFirstStopDetails, String str, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = routeFirstStopDetails.displayString;
        }
        if ((i3 & 2) != 0) {
            i2 = routeFirstStopDetails.sequenceNumber;
        }
        if ((i3 & 4) != 0) {
            list = routeFirstStopDetails.types;
        }
        return routeFirstStopDetails.copy(str, i2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisplayString() {
        return this.displayString;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSequenceNumber() {
        return this.sequenceNumber;
    }

    public final List<String> component3() {
        return this.types;
    }

    public final RouteFirstStopDetails copy(String displayString, int sequenceNumber, List<String> types) {
        Intrinsics.checkNotNullParameter(displayString, "displayString");
        Intrinsics.checkNotNullParameter(types, "types");
        return new RouteFirstStopDetails(displayString, sequenceNumber, types);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteFirstStopDetails)) {
            return false;
        }
        RouteFirstStopDetails routeFirstStopDetails = (RouteFirstStopDetails) other;
        return Intrinsics.areEqual(this.displayString, routeFirstStopDetails.displayString) && this.sequenceNumber == routeFirstStopDetails.sequenceNumber && Intrinsics.areEqual(this.types, routeFirstStopDetails.types);
    }

    public final String getDisplayString() {
        return this.displayString;
    }

    public final int getSequenceNumber() {
        return this.sequenceNumber;
    }

    public final List<String> getTypes() {
        return this.types;
    }

    public int hashCode() {
        return this.types.hashCode() + F$$ExternalSyntheticOutline0.m(this.sequenceNumber, this.displayString.hashCode() * 31, 31);
    }

    public String toString() {
        String str = this.displayString;
        int i2 = this.sequenceNumber;
        return D$$ExternalSyntheticOutline0.m(AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "RouteFirstStopDetails(displayString=", str, ", sequenceNumber=", ", types="), this.types, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
