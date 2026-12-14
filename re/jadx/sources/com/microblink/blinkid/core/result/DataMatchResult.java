package com.microblink.blinkid.core.result;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class DataMatchResult {
    public static final Companion Companion = new Companion(0);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/microblink/blinkid/core/result/DataMatchResult$Companion;", "", "<init>", "()V", "", "nativePointer", "", "encodedValues", "", "nativeGetDataMatchResult", "(J[I)V", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        private final native void nativeGetDataMatchResult(long nativePointer, int[] encodedValues);

        public final DataMatchResult fromDataMatchResultPointer$blinkid_core_distribute(long j2) {
            if (j2 == 0) {
                return null;
            }
            int size = (DataMatchFieldType.getEntries().size() * 2) + 1;
            int[] iArr = new int[size];
            nativeGetDataMatchResult(j2, iArr);
            DataMatchState overallState = DataMatchState.getEntries().get(iArr[0]);
            int i2 = size / 2;
            DataMatchFieldState[] statePerField = new DataMatchFieldState[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = i3 * 2;
                statePerField[i3] = new DataMatchFieldState(DataMatchFieldType.getEntries().get(iArr[i4 + 1]), DataMatchState.getEntries().get(iArr[i4 + 2]));
            }
            Intrinsics.checkNotNullParameter(overallState, "overallState");
            Intrinsics.checkNotNullParameter(statePerField, "statePerField");
            return new DataMatchResult();
        }
    }
}
