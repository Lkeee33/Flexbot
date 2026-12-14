package com.amazon.identity.auth.device;

import android.os.Bundle;
import com.amazon.identity.auth.device.api.Callback;
import com.amazon.identity.auth.device.api.MAPAgeClassificationManager;
import com.amazon.identity.auth.device.api.MAPFuture;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public interface u0 {
    MAPAgeClassificationManager.AgeClassification a(Bundle bundle);

    MAPFuture<Bundle> a(Integer num, Integer num2, Bundle bundle, Callback callback);

    void a();

    void a(MAPAgeClassificationManager.AgeClassificationListener ageClassificationListener);

    MAPAgeClassificationManager.AgeSignalCategory b();
}
