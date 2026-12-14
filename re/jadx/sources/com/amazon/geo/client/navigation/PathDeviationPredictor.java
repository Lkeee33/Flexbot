package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class PathDeviationPredictor {

    public static final class CppProxy extends PathDeviationPredictor {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private CppProxy(long j2) {
            if (j2 == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j2;
            NativeObjectManager.register(this, j2);
        }

        public static native void nativeDestroy(long j2);

        private native long native_getMaximumSequenceLength(long j2);

        private native String native_getModelName(long j2);

        private native PathDeviationPredictionOutput native_predict(long j2, PathDeviationPredictionInput pathDeviationPredictionInput);

        @Override // com.amazon.geo.client.navigation.PathDeviationPredictor
        public long getMaximumSequenceLength() {
            return native_getMaximumSequenceLength(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.PathDeviationPredictor
        public String getModelName() {
            return native_getModelName(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.PathDeviationPredictor
        public PathDeviationPredictionOutput predict(PathDeviationPredictionInput pathDeviationPredictionInput) {
            return native_predict(this.nativeRef, pathDeviationPredictionInput);
        }
    }

    public abstract long getMaximumSequenceLength();

    public abstract String getModelName();

    public abstract PathDeviationPredictionOutput predict(PathDeviationPredictionInput pathDeviationPredictionInput);
}
