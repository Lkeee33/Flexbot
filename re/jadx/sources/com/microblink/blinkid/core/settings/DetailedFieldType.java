package com.microblink.blinkid.core.settings;

import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkid.core.result.AlphabetType;
import com.microblink.blinkid.core.result.FieldType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/microblink/blinkid/core/settings/DetailedFieldType;", "Landroid/os/Parcelable;", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class DetailedFieldType implements Parcelable {
    public static final Parcelable.Creator<DetailedFieldType> CREATOR = new Creator();
    public final AlphabetType alphabetType;
    public final FieldType fieldType;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DetailedFieldType> {
        @Override // android.os.Parcelable.Creator
        public final DetailedFieldType createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DetailedFieldType(FieldType.valueOf(parcel.readString()), AlphabetType.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final DetailedFieldType[] newArray(int i2) {
            return new DetailedFieldType[i2];
        }
    }

    public DetailedFieldType(FieldType fieldType, AlphabetType alphabetType) {
        Intrinsics.checkNotNullParameter(fieldType, "fieldType");
        Intrinsics.checkNotNullParameter(alphabetType, "alphabetType");
        this.fieldType = fieldType;
        this.alphabetType = alphabetType;
    }

    public static DetailedFieldType copy$default(DetailedFieldType detailedFieldType, FieldType fieldType, AlphabetType alphabetType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            fieldType = detailedFieldType.fieldType;
        }
        if ((i2 & 2) != 0) {
            alphabetType = detailedFieldType.alphabetType;
        }
        detailedFieldType.getClass();
        Intrinsics.checkNotNullParameter(fieldType, "fieldType");
        Intrinsics.checkNotNullParameter(alphabetType, "alphabetType");
        return new DetailedFieldType(fieldType, alphabetType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetailedFieldType)) {
            return false;
        }
        DetailedFieldType detailedFieldType = (DetailedFieldType) obj;
        return this.fieldType == detailedFieldType.fieldType && this.alphabetType == detailedFieldType.alphabetType;
    }

    public final int hashCode() {
        return this.alphabetType.hashCode() + (this.fieldType.hashCode() * 31);
    }

    public final String toString() {
        return "DetailedFieldType(fieldType=" + this.fieldType + ", alphabetType=" + this.alphabetType + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i2) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.fieldType.name());
        out.writeString(this.alphabetType.name());
    }
}
