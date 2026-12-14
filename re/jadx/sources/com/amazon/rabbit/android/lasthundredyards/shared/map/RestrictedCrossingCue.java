package com.amazon.rabbit.android.lasthundredyards.shared.map;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.driversafety.enforcement.models.EnforcementSummary$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.ees.gateway.EesSyncManager$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WayfindingMapData.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\fHÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/shared/map/RestrictedCrossingCue;", "Landroid/os/Parcelable;", "points", "", "Lcom/amazon/rabbit/android/lasthundredyards/shared/map/MapLatLng;", "<init>", "(Ljava/util/List;)V", "getPoints", "()Ljava/util/List;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "LastHundredYardsAndroid-Shared_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RestrictedCrossingCue implements Parcelable {
    public static final Parcelable.Creator<RestrictedCrossingCue> CREATOR = new Creator();
    private final List<MapLatLng> points;

    /* JADX INFO: compiled from: WayfindingMapData.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RestrictedCrossingCue> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RestrictedCrossingCue createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iM = 0;
            while (iM != i2) {
                iM = EesSyncManager$$ExternalSyntheticLambda0.m(MapLatLng.CREATOR, parcel, arrayList, iM, 1);
            }
            return new RestrictedCrossingCue(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RestrictedCrossingCue[] newArray(int i2) {
            return new RestrictedCrossingCue[i2];
        }
    }

    public RestrictedCrossingCue(List<MapLatLng> points) {
        Intrinsics.checkNotNullParameter(points, "points");
        this.points = points;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RestrictedCrossingCue copy$default(RestrictedCrossingCue restrictedCrossingCue, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = restrictedCrossingCue.points;
        }
        return restrictedCrossingCue.copy(list);
    }

    public final List<MapLatLng> component1() {
        return this.points;
    }

    public final RestrictedCrossingCue copy(List<MapLatLng> points) {
        Intrinsics.checkNotNullParameter(points, "points");
        return new RestrictedCrossingCue(points);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RestrictedCrossingCue) && Intrinsics.areEqual(this.points, ((RestrictedCrossingCue) other).points);
    }

    public final List<MapLatLng> getPoints() {
        return this.points;
    }

    public int hashCode() {
        return this.points.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("RestrictedCrossingCue(points=", CrashDetailKeys.CLOSED_PARENTHESIS, this.points);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Iterator itM = EnforcementSummary$$ExternalSyntheticOutline0.m(this.points, dest);
        while (itM.hasNext()) {
            ((MapLatLng) itM.next()).writeToParcel(dest, flags);
        }
    }
}
