package com.scandit.datacapture.id.data;

import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.core.internal.module.common.date.NativeDate;
import com.scandit.datacapture.id.internal.module.DateExtensionsKt;
import com.scandit.datacapture.id.internal.module.data.NativeProfessionalDrivingPermit;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfessionalDrivingPermit.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ProfessionalDrivingPermit {
    public static final Companion Companion = new Companion(0);
    public final NativeProfessionalDrivingPermit nativeImpl;

    /* JADX INFO: compiled from: ProfessionalDrivingPermit.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/id/data/ProfessionalDrivingPermit$Companion;", "", "<init>", "()V", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ProfessionalDrivingPermit(NativeProfessionalDrivingPermit nativeProfessionalDrivingPermit) {
        this.nativeImpl = nativeProfessionalDrivingPermit;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfessionalDrivingPermit)) {
            return false;
        }
        NativeProfessionalDrivingPermit nativeProfessionalDrivingPermit = this.nativeImpl;
        NativeDate dateOfExpiry = nativeProfessionalDrivingPermit.getDateOfExpiry();
        Intrinsics.checkNotNullExpressionValue(dateOfExpiry, "getDateOfExpiry(...)");
        DateResult dateResult = DateExtensionsKt.toDateResult(dateOfExpiry);
        NativeProfessionalDrivingPermit nativeProfessionalDrivingPermit2 = ((ProfessionalDrivingPermit) obj).nativeImpl;
        NativeDate dateOfExpiry2 = nativeProfessionalDrivingPermit2.getDateOfExpiry();
        Intrinsics.checkNotNullExpressionValue(dateOfExpiry2, "getDateOfExpiry(...)");
        if (!Intrinsics.areEqual(dateResult, DateExtensionsKt.toDateResult(dateOfExpiry2))) {
            return false;
        }
        ArrayList<String> codes = nativeProfessionalDrivingPermit.getCodes();
        Intrinsics.checkNotNullExpressionValue(codes, "getCodes(...)");
        ArrayList<String> codes2 = nativeProfessionalDrivingPermit2.getCodes();
        Intrinsics.checkNotNullExpressionValue(codes2, "getCodes(...)");
        return Intrinsics.areEqual(codes, codes2);
    }

    public final int hashCode() {
        NativeProfessionalDrivingPermit nativeProfessionalDrivingPermit = this.nativeImpl;
        NativeDate dateOfExpiry = nativeProfessionalDrivingPermit.getDateOfExpiry();
        Intrinsics.checkNotNullExpressionValue(dateOfExpiry, "getDateOfExpiry(...)");
        int iHashCode = (DateExtensionsKt.toDateResult(dateOfExpiry).hashCode() + ErrorCode.SYNC_EES) * 31;
        ArrayList<String> codes = nativeProfessionalDrivingPermit.getCodes();
        Intrinsics.checkNotNullExpressionValue(codes, "getCodes(...)");
        return codes.hashCode() + iHashCode;
    }
}
