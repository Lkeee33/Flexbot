package com.scandit.datacapture.id.capture;

import com.scandit.datacapture.id.data.IdCaptureDocumentType;
import com.scandit.datacapture.id.data.IdCaptureRegion;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdCaptureDocument.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class HealthInsuranceCard implements IdCaptureDocument {
    public final IdCaptureRegion region;

    public HealthInsuranceCard(IdCaptureRegion region) {
        Intrinsics.checkNotNullParameter(region, "region");
        this.region = region;
        IdCaptureDocumentType idCaptureDocumentType = IdCaptureDocumentType.ID_CARD;
    }

    public static HealthInsuranceCard copy$default(HealthInsuranceCard healthInsuranceCard, IdCaptureRegion region, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            region = healthInsuranceCard.region;
        }
        healthInsuranceCard.getClass();
        Intrinsics.checkNotNullParameter(region, "region");
        return new HealthInsuranceCard(region);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HealthInsuranceCard) && this.region == ((HealthInsuranceCard) obj).region;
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
        return "HealthInsuranceCard(region=" + this.region + ')';
    }
}
