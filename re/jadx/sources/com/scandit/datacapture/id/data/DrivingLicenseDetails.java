package com.scandit.datacapture.id.data;

import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.id.internal.module.data.NativeDrivingLicenseCategory;
import com.scandit.datacapture.id.internal.module.data.NativeDrivingLicenseDetails;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrivingLicenseDetails.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class DrivingLicenseDetails {
    public static final Companion Companion = new Companion(0);
    public final NativeDrivingLicenseDetails nativeImpl;

    /* JADX INFO: compiled from: DrivingLicenseDetails.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/id/data/DrivingLicenseDetails$Companion;", "", "<init>", "()V", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DrivingLicenseDetails(NativeDrivingLicenseDetails nativeDrivingLicenseDetails) {
        this.nativeImpl = nativeDrivingLicenseDetails;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrivingLicenseDetails)) {
            return false;
        }
        ArrayList drivingLicenseCategories = getDrivingLicenseCategories();
        DrivingLicenseDetails drivingLicenseDetails = (DrivingLicenseDetails) obj;
        NativeDrivingLicenseDetails nativeDrivingLicenseDetails = drivingLicenseDetails.nativeImpl;
        if (!Intrinsics.areEqual(drivingLicenseCategories, drivingLicenseDetails.getDrivingLicenseCategories())) {
            return false;
        }
        NativeDrivingLicenseDetails nativeDrivingLicenseDetails2 = this.nativeImpl;
        return Intrinsics.areEqual(nativeDrivingLicenseDetails2.getRestrictions(), nativeDrivingLicenseDetails.getRestrictions()) && Intrinsics.areEqual(nativeDrivingLicenseDetails2.getEndorsements(), nativeDrivingLicenseDetails.getEndorsements());
    }

    public final ArrayList getDrivingLicenseCategories() {
        ArrayList<NativeDrivingLicenseCategory> drivingLicenseCategories = this.nativeImpl.getDrivingLicenseCategories();
        Intrinsics.checkNotNullExpressionValue(drivingLicenseCategories, "getDrivingLicenseCategories(...)");
        DrivingLicenseCategory.Companion companion = DrivingLicenseCategory.Companion;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(drivingLicenseCategories, 10));
        for (NativeDrivingLicenseCategory nativeImpl : drivingLicenseCategories) {
            companion.getClass();
            Intrinsics.checkNotNullParameter(nativeImpl, "nativeImpl");
            arrayList.add(new DrivingLicenseCategory(nativeImpl));
        }
        return arrayList;
    }

    public final int hashCode() {
        int iHashCode = (getDrivingLicenseCategories().hashCode() + ErrorCode.SYNC_EES) * 31;
        NativeDrivingLicenseDetails nativeDrivingLicenseDetails = this.nativeImpl;
        String restrictions = nativeDrivingLicenseDetails.getRestrictions();
        int iHashCode2 = (iHashCode + (restrictions != null ? restrictions.hashCode() : 0)) * 31;
        String endorsements = nativeDrivingLicenseDetails.getEndorsements();
        return iHashCode2 + (endorsements != null ? endorsements.hashCode() : 0);
    }
}
