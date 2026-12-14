package com.amazonaws.mobileconnectors.iot;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazonaws.AmazonClientException;

/* JADX INFO: loaded from: classes18.dex */
public class OfflineBufferTimeoutException extends AmazonClientException {
    public OfflineBufferTimeoutException(int i2) {
        super(Transition$$ExternalSyntheticLambda2.m(i2, "Timed out after ", " seconds"));
    }
}
