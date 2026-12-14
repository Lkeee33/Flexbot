package com.scandit.datacapture.core.internal.sdk.source.api2;

import android.util.Rational;
import com.scandit.datacapture.core.internal.module.source.api2.L;

/* JADX INFO: loaded from: classes19.dex */
public interface CameraApi2Info {
    L getCharacteristics();

    Rational getCompensationStep();

    int getFacing();

    int getFocusCalibration();

    String getId();

    boolean isTimestampRealtime();
}
