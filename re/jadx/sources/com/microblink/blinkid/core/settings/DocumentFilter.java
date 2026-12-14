package com.microblink.blinkid.core.settings;

import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkid.core.result.classinfo.Country;
import com.microblink.blinkid.core.result.classinfo.Region;
import com.microblink.blinkid.core.result.classinfo.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/microblink/blinkid/core/settings/DocumentFilter;", "Landroid/os/Parcelable;", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class DocumentFilter implements Parcelable {
    public static final Parcelable.Creator<DocumentFilter> CREATOR = new Creator();
    public final Country country;
    public final Region region;
    public final Type type;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DocumentFilter> {
        @Override // android.os.Parcelable.Creator
        public final DocumentFilter createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DocumentFilter(parcel.readInt() == 0 ? null : Country.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : Region.valueOf(parcel.readString()), parcel.readInt() != 0 ? Type.valueOf(parcel.readString()) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final DocumentFilter[] newArray(int i2) {
            return new DocumentFilter[i2];
        }
    }

    public DocumentFilter() {
        this(null, null, null);
    }

    public DocumentFilter(Country country, Region region, Type type) {
        this.country = country;
        this.region = region;
        this.type = type;
    }

    public static DocumentFilter copy$default(DocumentFilter documentFilter, Country country, Region region, Type type, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            country = documentFilter.country;
        }
        if ((i2 & 2) != 0) {
            region = documentFilter.region;
        }
        if ((i2 & 4) != 0) {
            type = documentFilter.type;
        }
        documentFilter.getClass();
        return new DocumentFilter(country, region, type);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DocumentFilter)) {
            return false;
        }
        DocumentFilter documentFilter = (DocumentFilter) obj;
        return this.country == documentFilter.country && this.region == documentFilter.region && this.type == documentFilter.type;
    }

    public final int hashCode() {
        Country country = this.country;
        int iHashCode = (country == null ? 0 : country.hashCode()) * 31;
        Region region = this.region;
        int iHashCode2 = (iHashCode + (region == null ? 0 : region.hashCode())) * 31;
        Type type = this.type;
        return iHashCode2 + (type != null ? type.hashCode() : 0);
    }

    public final String toString() {
        return "DocumentFilter(country=" + this.country + ", region=" + this.region + ", type=" + this.type + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i2) {
        Intrinsics.checkNotNullParameter(out, "out");
        Country country = this.country;
        if (country == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeString(country.name());
        }
        Region region = this.region;
        if (region == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeString(region.name());
        }
        Type type = this.type;
        if (type == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeString(type.name());
        }
    }
}
