package com.withpersona.sdk2.inquiry.shared.inquiry_session;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GpsPrecisionAuthorization.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class GpsPrecisionAuthorizationKt {

    /* JADX INFO: compiled from: GpsPrecisionAuthorization.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GpsPrecisionAuthorization.values().length];
            try {
                iArr[GpsPrecisionAuthorization.ROUGH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GpsPrecisionAuthorization.PRECISE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String toServerRequestFormat(GpsPrecisionAuthorization gpsPrecisionAuthorization) {
        Intrinsics.checkNotNullParameter(gpsPrecisionAuthorization, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[gpsPrecisionAuthorization.ordinal()];
        if (i2 == 1) {
            return "rough";
        }
        if (i2 == 2) {
            return "precise";
        }
        throw new NoWhenBranchMatchedException();
    }
}
