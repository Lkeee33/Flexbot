package com.amazonaws.mobileconnectors.iot;

import androidx.camera.video.Recorder$$ExternalSyntheticLambda17;
import com.amazonaws.AmazonClientException;

/* JADX INFO: loaded from: classes18.dex */
public class OfflineBufferSizeExceededException extends AmazonClientException {
    /* JADX WARN: Illegal instructions before constructor call */
    public OfflineBufferSizeExceededException(int i2, boolean z2) {
        StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "Size: ", ", keepOldest: ");
        sbM.append(z2 ? "true" : "false");
        super(sbM.toString());
    }
}
