package com.withpersona.sdk2.inquiry.internal.network;

import com.withpersona.sdk2.inquiry.internal.Environment;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CreateInquiryRequest.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class CreateInquiryRequestKt {

    /* JADX INFO: compiled from: CreateInquiryRequest.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Environment.values().length];
            try {
                iArr[Environment.PRODUCTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Environment.SANDBOX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String toServerKey(Environment environment) {
        Intrinsics.checkNotNullParameter(environment, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[environment.ordinal()];
        if (i2 == 1) {
            return "production";
        }
        if (i2 == 2) {
            return "sandbox";
        }
        throw new NoWhenBranchMatchedException();
    }
}
