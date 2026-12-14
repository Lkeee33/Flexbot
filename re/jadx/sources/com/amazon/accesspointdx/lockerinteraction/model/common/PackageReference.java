package com.amazon.accesspointdx.lockerinteraction.model.common;

import com.amazon.rabbit.android.amxl.onroad.util.weight.WeightUnit;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes22.dex */
public class PackageReference {

    @SerializedName(WeightUnit.TONS)
    private PackageReferenceType referenceType;

    @SerializedName("v")
    private String value;

    public PackageReference(PackageReferenceType packageReferenceType, String str) {
        if (packageReferenceType == null) {
            throw new NullPointerException("referenceType is marked non-null but is null");
        }
        if (str == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        this.referenceType = packageReferenceType;
        this.value = str;
    }

    public boolean canEqual(Object obj) {
        return obj instanceof PackageReference;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PackageReference)) {
            return false;
        }
        PackageReference packageReference = (PackageReference) obj;
        if (!packageReference.canEqual(this)) {
            return false;
        }
        PackageReferenceType referenceType = getReferenceType();
        PackageReferenceType referenceType2 = packageReference.getReferenceType();
        if (referenceType != null ? !referenceType.equals(referenceType2) : referenceType2 != null) {
            return false;
        }
        String value = getValue();
        String value2 = packageReference.getValue();
        return value != null ? value.equals(value2) : value2 == null;
    }

    public PackageReferenceType getReferenceType() {
        return this.referenceType;
    }

    public String getValue() {
        return this.value;
    }

    public int hashCode() {
        PackageReferenceType referenceType = getReferenceType();
        int iHashCode = referenceType == null ? 43 : referenceType.hashCode();
        String value = getValue();
        return ((iHashCode + 59) * 59) + (value != null ? value.hashCode() : 43);
    }

    public String toString() {
        return "PackageReference(referenceType=" + getReferenceType() + ", value=" + getValue() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
