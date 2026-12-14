package com.withpersona.sdk2.inquiry.internal;

import com.withpersona.sdk2.inquiry.network.dto.CheckInquiryResponse;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PollingMode.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class PollingModeKt {

    /* JADX INFO: compiled from: PollingMode.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CheckInquiryResponse.PollingMode.values().length];
            try {
                iArr[CheckInquiryResponse.PollingMode.Blocking.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CheckInquiryResponse.PollingMode.Background.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CheckInquiryResponse.PollingMode.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final PollingMode to(CheckInquiryResponse.PollingMode pollingMode) {
        Intrinsics.checkNotNullParameter(pollingMode, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[pollingMode.ordinal()];
        if (i2 == 1) {
            return PollingMode.Blocking;
        }
        if (i2 == 2) {
            return PollingMode.Background;
        }
        if (i2 == 3) {
            return PollingMode.Blocking;
        }
        throw new NoWhenBranchMatchedException();
    }
}
