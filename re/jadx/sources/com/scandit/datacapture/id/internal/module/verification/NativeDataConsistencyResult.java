package com.scandit.datacapture.id.internal.module.verification;

import com.scandit.datacapture.id.verification.DataConsistencyCheck;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeDataConsistencyResult {

    @DjinniGenerated
    public static final class CppProxy extends NativeDataConsistencyResult {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final long nativeRef;

        private CppProxy(long j2) {
            new AtomicBoolean(false);
            if (j2 == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j2;
            NativeObjectManager.register(this, j2);
        }

        public static native void nativeDestroy(long j2);

        private native boolean native_allChecksPassed(long j2);

        private native HashSet<DataConsistencyCheck> native_getFailedChecks(long j2);

        private native byte[] native_getFrontReviewImage(long j2);

        private native HashSet<DataConsistencyCheck> native_getPassedChecks(long j2);

        private native HashSet<DataConsistencyCheck> native_getSkippedChecks(long j2);

        private native String native_toJson(long j2);

        @Override // com.scandit.datacapture.id.internal.module.verification.NativeDataConsistencyResult
        public boolean allChecksPassed() {
            return native_allChecksPassed(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.verification.NativeDataConsistencyResult
        public HashSet<DataConsistencyCheck> getFailedChecks() {
            return native_getFailedChecks(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.verification.NativeDataConsistencyResult
        public byte[] getFrontReviewImage() {
            return native_getFrontReviewImage(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.verification.NativeDataConsistencyResult
        public HashSet<DataConsistencyCheck> getPassedChecks() {
            return native_getPassedChecks(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.verification.NativeDataConsistencyResult
        public HashSet<DataConsistencyCheck> getSkippedChecks() {
            return native_getSkippedChecks(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.verification.NativeDataConsistencyResult
        public String toJson() {
            return native_toJson(this.nativeRef);
        }
    }

    public abstract boolean allChecksPassed();

    public abstract HashSet<DataConsistencyCheck> getFailedChecks();

    public abstract byte[] getFrontReviewImage();

    public abstract HashSet<DataConsistencyCheck> getPassedChecks();

    public abstract HashSet<DataConsistencyCheck> getSkippedChecks();

    public abstract String toJson();
}
