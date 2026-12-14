package com.amazon.rabbit.android.payments.sdk.util;

import com.amazon.rabbit.android.payments.mposprovider.mpos.MposTransactionState;

/* JADX INFO: loaded from: classes9.dex */
public enum PaymentsMposTransactionState {
    NONE(MposTransactionState.NONE),
    IN_PROGRESS(MposTransactionState.IN_PROGRESS),
    SUCCESS(MposTransactionState.SUCCESS),
    FAILED(MposTransactionState.FAILED);

    public final MposTransactionState statusCode;

    /* JADX INFO: renamed from: com.amazon.rabbit.android.payments.sdk.util.PaymentsMposTransactionState$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$rabbit$android$payments$mposprovider$mpos$MposTransactionState;

        static {
            int[] iArr = new int[MposTransactionState.values().length];
            $SwitchMap$com$amazon$rabbit$android$payments$mposprovider$mpos$MposTransactionState = iArr;
            try {
                iArr[MposTransactionState.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$payments$mposprovider$mpos$MposTransactionState[MposTransactionState.IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$payments$mposprovider$mpos$MposTransactionState[MposTransactionState.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$payments$mposprovider$mpos$MposTransactionState[MposTransactionState.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    PaymentsMposTransactionState(MposTransactionState mposTransactionState) {
        this.statusCode = mposTransactionState;
    }

    public static PaymentsMposTransactionState paymentMposTransactionStateFromMposTransactionState(MposTransactionState mposTransactionState) {
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$rabbit$android$payments$mposprovider$mpos$MposTransactionState[mposTransactionState.ordinal()];
        if (i2 == 1) {
            return NONE;
        }
        if (i2 == 2) {
            return IN_PROGRESS;
        }
        if (i2 == 3) {
            return SUCCESS;
        }
        if (i2 == 4) {
            return FAILED;
        }
        throw new IllegalArgumentException();
    }
}
