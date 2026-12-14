package com.scandit.datacapture.id.data;

import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.core.internal.module.common.date.NativeDate;
import com.scandit.datacapture.id.internal.module.DateExtensionsKt;
import com.scandit.datacapture.id.internal.module.data.NativeDrivingLicenseCategory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrivingLicenseCategory.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class DrivingLicenseCategory {
    public static final Companion Companion = new Companion(0);
    public final NativeDrivingLicenseCategory nativeImpl;

    /* JADX INFO: compiled from: DrivingLicenseCategory.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/id/data/DrivingLicenseCategory$Companion;", "", "<init>", "()V", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DrivingLicenseCategory(NativeDrivingLicenseCategory nativeDrivingLicenseCategory) {
        this.nativeImpl = nativeDrivingLicenseCategory;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrivingLicenseCategory)) {
            return false;
        }
        NativeDrivingLicenseCategory nativeDrivingLicenseCategory = this.nativeImpl;
        String code = nativeDrivingLicenseCategory.getCode();
        Intrinsics.checkNotNullExpressionValue(code, "getCode(...)");
        NativeDrivingLicenseCategory nativeDrivingLicenseCategory2 = ((DrivingLicenseCategory) obj).nativeImpl;
        String code2 = nativeDrivingLicenseCategory2.getCode();
        Intrinsics.checkNotNullExpressionValue(code2, "getCode(...)");
        if (!Intrinsics.areEqual(code, code2)) {
            return false;
        }
        NativeDate dateOfIssue = nativeDrivingLicenseCategory.getDateOfIssue();
        DateResult dateResult = dateOfIssue != null ? DateExtensionsKt.toDateResult(dateOfIssue) : null;
        NativeDate dateOfIssue2 = nativeDrivingLicenseCategory2.getDateOfIssue();
        if (!Intrinsics.areEqual(dateResult, dateOfIssue2 != null ? DateExtensionsKt.toDateResult(dateOfIssue2) : null)) {
            return false;
        }
        NativeDate dateOfExpiry = nativeDrivingLicenseCategory.getDateOfExpiry();
        DateResult dateResult2 = dateOfExpiry != null ? DateExtensionsKt.toDateResult(dateOfExpiry) : null;
        NativeDate dateOfExpiry2 = nativeDrivingLicenseCategory2.getDateOfExpiry();
        return Intrinsics.areEqual(dateResult2, dateOfExpiry2 != null ? DateExtensionsKt.toDateResult(dateOfExpiry2) : null);
    }

    public final int hashCode() {
        NativeDrivingLicenseCategory nativeDrivingLicenseCategory = this.nativeImpl;
        String code = nativeDrivingLicenseCategory.getCode();
        Intrinsics.checkNotNullExpressionValue(code, "getCode(...)");
        int iHashCode = (code.hashCode() + ErrorCode.SYNC_EES) * 31;
        NativeDate dateOfIssue = nativeDrivingLicenseCategory.getDateOfIssue();
        DateResult dateResult = dateOfIssue != null ? DateExtensionsKt.toDateResult(dateOfIssue) : null;
        int iHashCode2 = (iHashCode + (dateResult != null ? dateResult.hashCode() : 0)) * 31;
        NativeDate dateOfExpiry = nativeDrivingLicenseCategory.getDateOfExpiry();
        DateResult dateResult2 = dateOfExpiry != null ? DateExtensionsKt.toDateResult(dateOfExpiry) : null;
        return iHashCode2 + (dateResult2 != null ? dateResult2.hashCode() : 0);
    }
}
