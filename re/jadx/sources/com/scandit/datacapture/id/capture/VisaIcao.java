package com.scandit.datacapture.id.capture;

import com.scandit.datacapture.id.data.IdCaptureDocumentType;
import com.scandit.datacapture.id.data.IdCaptureRegion;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdCaptureDocument.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class VisaIcao implements IdCaptureDocument {
    public final IdCaptureRegion region;

    public VisaIcao(IdCaptureRegion region) {
        Intrinsics.checkNotNullParameter(region, "region");
        this.region = region;
        IdCaptureDocumentType idCaptureDocumentType = IdCaptureDocumentType.ID_CARD;
    }

    public static VisaIcao copy$default(VisaIcao visaIcao, IdCaptureRegion region, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            region = visaIcao.region;
        }
        visaIcao.getClass();
        Intrinsics.checkNotNullParameter(region, "region");
        return new VisaIcao(region);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VisaIcao) && this.region == ((VisaIcao) obj).region;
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
        return "VisaIcao(region=" + this.region + ')';
    }
}
