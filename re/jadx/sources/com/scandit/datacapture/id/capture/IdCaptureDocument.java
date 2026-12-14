package com.scandit.datacapture.id.capture;

import com.scandit.datacapture.id.data.IdCaptureRegion;

/* JADX INFO: compiled from: IdCaptureDocument.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface IdCaptureDocument {

    /* JADX INFO: compiled from: IdCaptureDocument.kt */
    public static final class DefaultImpls {
        public static boolean isDriverLicense(IdCaptureDocument idCaptureDocument) {
            return idCaptureDocument instanceof DriverLicense;
        }

        public static boolean isHealthInsuranceCard(IdCaptureDocument idCaptureDocument) {
            return idCaptureDocument instanceof HealthInsuranceCard;
        }

        public static boolean isIdCard(IdCaptureDocument idCaptureDocument) {
            return idCaptureDocument instanceof IdCard;
        }

        public static boolean isPassport(IdCaptureDocument idCaptureDocument) {
            return idCaptureDocument instanceof Passport;
        }

        public static boolean isRegionSpecific(IdCaptureDocument idCaptureDocument) {
            return idCaptureDocument instanceof RegionSpecific;
        }

        public static boolean isResidencePermit(IdCaptureDocument idCaptureDocument) {
            return idCaptureDocument instanceof ResidencePermit;
        }

        public static boolean isVisaIcao(IdCaptureDocument idCaptureDocument) {
            return idCaptureDocument instanceof VisaIcao;
        }
    }

    IdCaptureRegion getRegion();

    boolean isDriverLicense();

    boolean isIdCard();

    boolean isPassport();
}
