package com.scandit.datacapture.id.verification;

import com.scandit.datacapture.id.internal.module.verification.NativeDataConsistencyResult;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataConsistencyResult.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class DataConsistencyResult {
    public static final Companion Companion = new Companion(0);
    public final NativeDataConsistencyResult nativeImpl;

    /* JADX INFO: compiled from: DataConsistencyResult.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/scandit/datacapture/id/verification/DataConsistencyResult$Companion;", "", "<init>", "()V", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public DataConsistencyResult(NativeDataConsistencyResult nativeDataConsistencyResult) {
        this.nativeImpl = nativeDataConsistencyResult;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(DataConsistencyResult.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.scandit.datacapture.id.verification.DataConsistencyResult");
        DataConsistencyResult dataConsistencyResult = (DataConsistencyResult) obj;
        NativeDataConsistencyResult nativeDataConsistencyResult = this.nativeImpl;
        boolean zAllChecksPassed = nativeDataConsistencyResult.allChecksPassed();
        NativeDataConsistencyResult nativeDataConsistencyResult2 = dataConsistencyResult.nativeImpl;
        NativeDataConsistencyResult nativeDataConsistencyResult3 = dataConsistencyResult.nativeImpl;
        if (zAllChecksPassed != nativeDataConsistencyResult2.allChecksPassed()) {
            return false;
        }
        HashSet<DataConsistencyCheck> passedChecks = nativeDataConsistencyResult.getPassedChecks();
        Intrinsics.checkNotNullExpressionValue(passedChecks, "getPassedChecks(...)");
        HashSet<DataConsistencyCheck> passedChecks2 = nativeDataConsistencyResult3.getPassedChecks();
        Intrinsics.checkNotNullExpressionValue(passedChecks2, "getPassedChecks(...)");
        if (!Intrinsics.areEqual(passedChecks, passedChecks2)) {
            return false;
        }
        HashSet<DataConsistencyCheck> skippedChecks = nativeDataConsistencyResult.getSkippedChecks();
        Intrinsics.checkNotNullExpressionValue(skippedChecks, "getSkippedChecks(...)");
        HashSet<DataConsistencyCheck> skippedChecks2 = nativeDataConsistencyResult3.getSkippedChecks();
        Intrinsics.checkNotNullExpressionValue(skippedChecks2, "getSkippedChecks(...)");
        if (!Intrinsics.areEqual(skippedChecks, skippedChecks2)) {
            return false;
        }
        HashSet<DataConsistencyCheck> failedChecks = nativeDataConsistencyResult.getFailedChecks();
        Intrinsics.checkNotNullExpressionValue(failedChecks, "getFailedChecks(...)");
        HashSet<DataConsistencyCheck> failedChecks2 = nativeDataConsistencyResult3.getFailedChecks();
        Intrinsics.checkNotNullExpressionValue(failedChecks2, "getFailedChecks(...)");
        return Intrinsics.areEqual(failedChecks, failedChecks2);
    }

    public final int hashCode() {
        NativeDataConsistencyResult nativeDataConsistencyResult = this.nativeImpl;
        int iHashCode = Boolean.hashCode(nativeDataConsistencyResult.allChecksPassed()) * 31;
        HashSet<DataConsistencyCheck> passedChecks = nativeDataConsistencyResult.getPassedChecks();
        Intrinsics.checkNotNullExpressionValue(passedChecks, "getPassedChecks(...)");
        int iHashCode2 = (passedChecks.hashCode() + iHashCode) * 31;
        HashSet<DataConsistencyCheck> skippedChecks = nativeDataConsistencyResult.getSkippedChecks();
        Intrinsics.checkNotNullExpressionValue(skippedChecks, "getSkippedChecks(...)");
        int iHashCode3 = (skippedChecks.hashCode() + iHashCode2) * 31;
        HashSet<DataConsistencyCheck> failedChecks = nativeDataConsistencyResult.getFailedChecks();
        Intrinsics.checkNotNullExpressionValue(failedChecks, "getFailedChecks(...)");
        return failedChecks.hashCode() + iHashCode3;
    }
}
