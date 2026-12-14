package org.maplibre.android.geometry;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProjectedMeters.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0019\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lorg/maplibre/android/geometry/ProjectedMeters;", "Landroid/os/Parcelable;", "", "northing", "easting", "<init>", "(DD)V", "Companion", "MapLibreAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProjectedMeters implements Parcelable {
    public double easting;
    public double northing;
    public static final Parcelable.Creator<ProjectedMeters> CREATOR = new Parcelable.Creator<ProjectedMeters>() { // from class: org.maplibre.android.geometry.ProjectedMeters$Companion$CREATOR$1
        @Override // android.os.Parcelable.Creator
        public final ProjectedMeters createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ProjectedMeters projectedMeters = new ProjectedMeters();
            projectedMeters.northing = parcel.readDouble();
            projectedMeters.easting = parcel.readDouble();
            return projectedMeters;
        }

        @Override // android.os.Parcelable.Creator
        public final ProjectedMeters[] newArray(int i2) {
            return new ProjectedMeters[i2];
        }
    };

    @Keep
    public ProjectedMeters(double d2, double d3) {
        this.northing = d2;
        this.easting = d3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Intrinsics.areEqual(ProjectedMeters.class, obj.getClass())) {
            ProjectedMeters projectedMeters = (ProjectedMeters) obj;
            if (Double.compare(projectedMeters.easting, this.easting) == 0 && Double.compare(projectedMeters.northing, this.northing) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.easting);
        int i2 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.northing);
        return (i2 * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    public final String toString() {
        double d2 = this.northing;
        return zzbe$$ExternalSyntheticOutline0.m(BackStackRecord$$ExternalSyntheticOutline0.m(d2, "ProjectedMeters [northing=", ", easting="), this.easting, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i2) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeDouble(this.northing);
        out.writeDouble(this.easting);
    }
}
