package com.amazon.rabbit.android.payments.sdk.util;

import com.amazon.rabbit.android.payments.mposprovider.mpos.MposOperationStatusCode;

/* JADX INFO: loaded from: classes9.dex */
public enum PaymentsOperationStatusCode {
    MPOS_NOT_CANCELLED(MposOperationStatusCode.MPOS_NOT_CANCELLED),
    MPOS_CANCELLED(MposOperationStatusCode.MPOS_CANCELLED),
    MPOS_CANCELLED_DONT_ASK_AGAIN(MposOperationStatusCode.MPOS_CANCELLED_DONT_ASK_AGAIN);

    public final MposOperationStatusCode statusCode;

    /* JADX INFO: renamed from: com.amazon.rabbit.android.payments.sdk.util.PaymentsOperationStatusCode$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$rabbit$android$payments$mposprovider$mpos$MposOperationStatusCode;

        static {
            int[] iArr = new int[MposOperationStatusCode.values().length];
            $SwitchMap$com$amazon$rabbit$android$payments$mposprovider$mpos$MposOperationStatusCode = iArr;
            try {
                iArr[MposOperationStatusCode.MPOS_CANCELLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$payments$mposprovider$mpos$MposOperationStatusCode[MposOperationStatusCode.MPOS_CANCELLED_DONT_ASK_AGAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$payments$mposprovider$mpos$MposOperationStatusCode[MposOperationStatusCode.MPOS_NOT_CANCELLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    PaymentsOperationStatusCode(MposOperationStatusCode mposOperationStatusCode) {
        this.statusCode = mposOperationStatusCode;
    }

    public static PaymentsOperationStatusCode mposOperationStatusCodeFromEzeTap(MposOperationStatusCode mposOperationStatusCode) {
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$rabbit$android$payments$mposprovider$mpos$MposOperationStatusCode[mposOperationStatusCode.ordinal()];
        if (i2 == 1) {
            return MPOS_CANCELLED;
        }
        if (i2 == 2) {
            return MPOS_CANCELLED_DONT_ASK_AGAIN;
        }
        if (i2 == 3) {
            return MPOS_NOT_CANCELLED;
        }
        throw new IllegalArgumentException();
    }
}
