package com.amazon.nav.triprequest;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.rabbit.android.ees.gateway.EesSyncManager$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompositeGraphLocation.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003J1\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0001J\u0006\u0010\u0011\u001a\u00020\u0012J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR%\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/amazon/nav/triprequest/CompositeGraphLocation;", "Landroid/os/Parcelable;", "referenceLocation", "Lcom/amazon/location/model/geofence/LatLng;", "graphLocations", "Ljava/util/ArrayList;", "Lcom/amazon/nav/triprequest/GraphLocation;", "Lkotlin/collections/ArrayList;", "<init>", "(Lcom/amazon/location/model/geofence/LatLng;Ljava/util/ArrayList;)V", "getReferenceLocation", "()Lcom/amazon/location/model/geofence/LatLng;", "getGraphLocations", "()Ljava/util/ArrayList;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CompositeGraphLocation implements Parcelable {
    public static final Parcelable.Creator<CompositeGraphLocation> CREATOR = new Creator();
    private final ArrayList<GraphLocation> graphLocations;
    private final LatLng referenceLocation;

    /* JADX INFO: compiled from: CompositeGraphLocation.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CompositeGraphLocation> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CompositeGraphLocation createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            LatLng latLng = (LatLng) parcel.readParcelable(CompositeGraphLocation.class.getClassLoader());
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                int iM = 0;
                while (iM != i2) {
                    iM = EesSyncManager$$ExternalSyntheticLambda0.m(GraphLocation.CREATOR, parcel, arrayList2, iM, 1);
                }
                arrayList = arrayList2;
            }
            return new CompositeGraphLocation(latLng, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CompositeGraphLocation[] newArray(int i2) {
            return new CompositeGraphLocation[i2];
        }
    }

    public CompositeGraphLocation(LatLng referenceLocation, ArrayList<GraphLocation> arrayList) {
        Intrinsics.checkNotNullParameter(referenceLocation, "referenceLocation");
        this.referenceLocation = referenceLocation;
        this.graphLocations = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CompositeGraphLocation copy$default(CompositeGraphLocation compositeGraphLocation, LatLng latLng, ArrayList arrayList, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            latLng = compositeGraphLocation.referenceLocation;
        }
        if ((i2 & 2) != 0) {
            arrayList = compositeGraphLocation.graphLocations;
        }
        return compositeGraphLocation.copy(latLng, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LatLng getReferenceLocation() {
        return this.referenceLocation;
    }

    public final ArrayList<GraphLocation> component2() {
        return this.graphLocations;
    }

    public final CompositeGraphLocation copy(LatLng referenceLocation, ArrayList<GraphLocation> graphLocations) {
        Intrinsics.checkNotNullParameter(referenceLocation, "referenceLocation");
        return new CompositeGraphLocation(referenceLocation, graphLocations);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompositeGraphLocation)) {
            return false;
        }
        CompositeGraphLocation compositeGraphLocation = (CompositeGraphLocation) other;
        return Intrinsics.areEqual(this.referenceLocation, compositeGraphLocation.referenceLocation) && Intrinsics.areEqual(this.graphLocations, compositeGraphLocation.graphLocations);
    }

    public final ArrayList<GraphLocation> getGraphLocations() {
        return this.graphLocations;
    }

    public final LatLng getReferenceLocation() {
        return this.referenceLocation;
    }

    public int hashCode() {
        int iHashCode = this.referenceLocation.hashCode() * 31;
        ArrayList<GraphLocation> arrayList = this.graphLocations;
        return iHashCode + (arrayList == null ? 0 : arrayList.hashCode());
    }

    public String toString() {
        return "CompositeGraphLocation(referenceLocation=" + this.referenceLocation + ", graphLocations=" + this.graphLocations + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.referenceLocation, flags);
        ArrayList<GraphLocation> arrayList = this.graphLocations;
        if (arrayList == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(arrayList.size());
        Iterator<GraphLocation> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }
}
