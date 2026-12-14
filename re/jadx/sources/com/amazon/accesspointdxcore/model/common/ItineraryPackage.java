package com.amazon.accesspointdxcore.model.common;

import com.amazon.accesspointdxcore.model.common.enums.AttemptStatus;
import com.amazon.accesspointdxcore.model.common.enums.PackagePurpose;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public class ItineraryPackage {
    private AttemptStatus attemptStatus;
    private Dimension dimension;
    private PackagePurpose purpose;
    private String scannableId;

    public ItineraryPackage(String str, AttemptStatus attemptStatus, PackagePurpose packagePurpose, Dimension dimension) {
        if (str == null) {
            throw new NullPointerException("scannableId is marked non-null but is null");
        }
        if (attemptStatus == null) {
            throw new NullPointerException("attemptStatus is marked non-null but is null");
        }
        if (packagePurpose == null) {
            throw new NullPointerException("purpose is marked non-null but is null");
        }
        if (dimension == null) {
            throw new NullPointerException("dimension is marked non-null but is null");
        }
        this.scannableId = str;
        this.attemptStatus = attemptStatus;
        this.purpose = packagePurpose;
        this.dimension = dimension;
    }

    public boolean canEqual(Object obj) {
        return obj instanceof ItineraryPackage;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItineraryPackage)) {
            return false;
        }
        ItineraryPackage itineraryPackage = (ItineraryPackage) obj;
        if (!itineraryPackage.canEqual(this)) {
            return false;
        }
        String scannableId = getScannableId();
        String scannableId2 = itineraryPackage.getScannableId();
        if (scannableId != null ? !scannableId.equals(scannableId2) : scannableId2 != null) {
            return false;
        }
        AttemptStatus attemptStatus = getAttemptStatus();
        AttemptStatus attemptStatus2 = itineraryPackage.getAttemptStatus();
        if (attemptStatus != null ? !attemptStatus.equals(attemptStatus2) : attemptStatus2 != null) {
            return false;
        }
        PackagePurpose purpose = getPurpose();
        PackagePurpose purpose2 = itineraryPackage.getPurpose();
        if (purpose != null ? !purpose.equals(purpose2) : purpose2 != null) {
            return false;
        }
        Dimension dimension = getDimension();
        Dimension dimension2 = itineraryPackage.getDimension();
        return dimension != null ? dimension.equals(dimension2) : dimension2 == null;
    }

    public AttemptStatus getAttemptStatus() {
        return this.attemptStatus;
    }

    public Dimension getDimension() {
        return this.dimension;
    }

    public PackagePurpose getPurpose() {
        return this.purpose;
    }

    public String getScannableId() {
        return this.scannableId;
    }

    public int hashCode() {
        String scannableId = getScannableId();
        int iHashCode = scannableId == null ? 43 : scannableId.hashCode();
        AttemptStatus attemptStatus = getAttemptStatus();
        int iHashCode2 = ((iHashCode + 59) * 59) + (attemptStatus == null ? 43 : attemptStatus.hashCode());
        PackagePurpose purpose = getPurpose();
        int i2 = iHashCode2 * 59;
        int iHashCode3 = purpose == null ? 43 : purpose.hashCode();
        Dimension dimension = getDimension();
        return ((i2 + iHashCode3) * 59) + (dimension != null ? dimension.hashCode() : 43);
    }

    public String toString() {
        return "ItineraryPackage(scannableId=" + getScannableId() + ", attemptStatus=" + getAttemptStatus() + ", purpose=" + getPurpose() + ", dimension=" + getDimension() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
