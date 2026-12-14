package com.scandit.datacapture.id.verification;

import com.scandit.datacapture.id.internal.module.verification.NativeAamvaBarcodeVerifierResult;
import com.scandit.datacapture.id.internal.module.verification.NativeDataConsistencyResult;
import com.scandit.datacapture.id.internal.module.verification.NativeVerificationResult;
import com.scandit.datacapture.id.verification.aamvabarcode.AamvaBarcodeVerificationResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VerificationResult.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class VerificationResult {
    public static final Companion Companion = new Companion(0);
    public final NativeVerificationResult nativeImpl;

    /* JADX INFO: compiled from: VerificationResult.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/id/verification/VerificationResult$Companion;", "", "<init>", "()V", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public VerificationResult(NativeVerificationResult nativeVerificationResult) {
        this.nativeImpl = nativeVerificationResult;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(VerificationResult.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.scandit.datacapture.id.verification.VerificationResult");
        VerificationResult verificationResult = (VerificationResult) obj;
        return Intrinsics.areEqual(getDataConsistency(), verificationResult.getDataConsistency()) && Intrinsics.areEqual(getAamvaBarcodeVerification(), verificationResult.getAamvaBarcodeVerification());
    }

    public final AamvaBarcodeVerificationResult getAamvaBarcodeVerification() {
        NativeAamvaBarcodeVerifierResult nativeImpl = this.nativeImpl.getAamvaBarcodeVerification();
        if (nativeImpl == null) {
            return null;
        }
        AamvaBarcodeVerificationResult.Companion.getClass();
        Intrinsics.checkNotNullParameter(nativeImpl, "nativeImpl");
        return new AamvaBarcodeVerificationResult();
    }

    public final DataConsistencyResult getDataConsistency() {
        NativeDataConsistencyResult nativeImpl = this.nativeImpl.getDataConsistencyResult();
        if (nativeImpl == null) {
            return null;
        }
        DataConsistencyResult.Companion.getClass();
        Intrinsics.checkNotNullParameter(nativeImpl, "nativeImpl");
        return new DataConsistencyResult(nativeImpl);
    }

    public final int hashCode() {
        DataConsistencyResult dataConsistency = getDataConsistency();
        int iHashCode = (dataConsistency != null ? dataConsistency.hashCode() : 0) * 31;
        AamvaBarcodeVerificationResult aamvaBarcodeVerification = getAamvaBarcodeVerification();
        return iHashCode + (aamvaBarcodeVerification != null ? aamvaBarcodeVerification.hashCode() : 0);
    }
}
