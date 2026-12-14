package com.microblink.blinkid.core.settings;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/microblink/blinkid/core/settings/DocumentNumberAnonymizationSettings;", "Landroid/os/Parcelable;", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class DocumentNumberAnonymizationSettings implements Parcelable {
    public static final Parcelable.Creator<DocumentNumberAnonymizationSettings> CREATOR = new Creator();
    public final byte prefixDigitsVisible;
    public final byte suffixDigitsVisible;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DocumentNumberAnonymizationSettings> {
        @Override // android.os.Parcelable.Creator
        public final DocumentNumberAnonymizationSettings createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DocumentNumberAnonymizationSettings(parcel.readByte(), parcel.readByte());
        }

        @Override // android.os.Parcelable.Creator
        public final DocumentNumberAnonymizationSettings[] newArray(int i2) {
            return new DocumentNumberAnonymizationSettings[i2];
        }
    }

    public DocumentNumberAnonymizationSettings(byte b2, byte b3) {
        this.prefixDigitsVisible = b2;
        this.suffixDigitsVisible = b3;
    }

    /* JADX INFO: renamed from: copy-YVftJsw$default, reason: not valid java name */
    public static DocumentNumberAnonymizationSettings m20730copyYVftJsw$default(DocumentNumberAnonymizationSettings documentNumberAnonymizationSettings, byte b2, byte b3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            b2 = documentNumberAnonymizationSettings.prefixDigitsVisible;
        }
        if ((i2 & 2) != 0) {
            b3 = documentNumberAnonymizationSettings.suffixDigitsVisible;
        }
        documentNumberAnonymizationSettings.getClass();
        return new DocumentNumberAnonymizationSettings(b2, b3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DocumentNumberAnonymizationSettings)) {
            return false;
        }
        DocumentNumberAnonymizationSettings documentNumberAnonymizationSettings = (DocumentNumberAnonymizationSettings) obj;
        return this.prefixDigitsVisible == documentNumberAnonymizationSettings.prefixDigitsVisible && this.suffixDigitsVisible == documentNumberAnonymizationSettings.suffixDigitsVisible;
    }

    public final int hashCode() {
        return UByte.m21566hashCodeimpl(this.suffixDigitsVisible) + (UByte.m21566hashCodeimpl(this.prefixDigitsVisible) * 31);
    }

    public final String toString() {
        return "DocumentNumberAnonymizationSettings(prefixDigitsVisible=" + ((Object) UByte.m21598toStringimpl(this.prefixDigitsVisible)) + ", suffixDigitsVisible=" + ((Object) UByte.m21598toStringimpl(this.suffixDigitsVisible)) + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i2) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeByte(this.prefixDigitsVisible);
        out.writeByte(this.suffixDigitsVisible);
    }
}
