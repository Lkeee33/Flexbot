package com.scandit.datacapture.id.capture;

import com.scandit.datacapture.id.data.IdCaptureDocumentType;
import com.scandit.datacapture.id.data.IdCaptureRegion;
import com.scandit.datacapture.id.data.RegionSpecificSubtype;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdCaptureDocument.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class RegionSpecific implements IdCaptureDocument {
    public final IdCaptureRegion region;
    public final RegionSpecificSubtype subtype;

    public RegionSpecific(RegionSpecificSubtype subtype) {
        Intrinsics.checkNotNullParameter(subtype, "subtype");
        this.subtype = subtype;
        this.region = IdCaptureRegion.ANY;
        IdCaptureDocumentType idCaptureDocumentType = IdCaptureDocumentType.ID_CARD;
    }

    public static RegionSpecific copy$default(RegionSpecific regionSpecific, RegionSpecificSubtype subtype, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            subtype = regionSpecific.subtype;
        }
        regionSpecific.getClass();
        Intrinsics.checkNotNullParameter(subtype, "subtype");
        return new RegionSpecific(subtype);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RegionSpecific) && this.subtype == ((RegionSpecific) obj).subtype;
    }

    @Override // com.scandit.datacapture.id.capture.IdCaptureDocument
    public final IdCaptureRegion getRegion() {
        return this.region;
    }

    public final int hashCode() {
        return this.subtype.hashCode();
    }

    @Override // com.scandit.datacapture.id.capture.IdCaptureDocument
    public final boolean isDriverLicense() {
        return IdCaptureDocument.DefaultImpls.isDriverLicense(this);
    }

    @Override // com.scandit.datacapture.id.capture.IdCaptureDocument
    public final boolean isIdCard() {
        return IdCaptureDocument.DefaultImpls.isIdCard(this);
    }

    @Override // com.scandit.datacapture.id.capture.IdCaptureDocument
    public final boolean isPassport() {
        return IdCaptureDocument.DefaultImpls.isPassport(this);
    }

    public final String toString() {
        return "RegionSpecific(subtype=" + this.subtype + ')';
    }
}
