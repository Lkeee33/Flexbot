package com.scandit.datacapture.id.capture;

import com.scandit.datacapture.id.data.IdCaptureDocumentType;
import com.scandit.datacapture.id.data.IdCaptureRegion;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdCaptureDocument.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class DriverLicense implements IdCaptureDocument {
    public final IdCaptureRegion region;

    public DriverLicense(IdCaptureRegion region) {
        Intrinsics.checkNotNullParameter(region, "region");
        this.region = region;
        IdCaptureDocumentType idCaptureDocumentType = IdCaptureDocumentType.ID_CARD;
    }

    public static DriverLicense copy$default(DriverLicense driverLicense, IdCaptureRegion region, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            region = driverLicense.region;
        }
        driverLicense.getClass();
        Intrinsics.checkNotNullParameter(region, "region");
        return new DriverLicense(region);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DriverLicense) && this.region == ((DriverLicense) obj).region;
    }

    @Override // com.scandit.datacapture.id.capture.IdCaptureDocument
    public final IdCaptureRegion getRegion() {
        return this.region;
    }

    public final int hashCode() {
        return this.region.hashCode();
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
        return "DriverLicense(region=" + this.region + ')';
    }
}
