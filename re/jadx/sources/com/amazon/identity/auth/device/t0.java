package com.amazon.identity.auth.device;

import android.os.Bundle;
import com.amazon.identity.auth.device.api.Callback;
import com.amazon.identity.auth.device.api.MAPAgeClassificationManager;
import com.amazon.identity.auth.device.api.MAPFuture;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class t0 implements u0 {
    @Override // com.amazon.identity.auth.device.u0
    public final MAPAgeClassificationManager.AgeClassification a(Bundle bundle) {
        throw new UnsupportedOperationException("getAge is not supported on FireOS");
    }

    @Override // com.amazon.identity.auth.device.u0
    public final MAPFuture<Bundle> a(Integer num, Integer num2, Bundle bundle, Callback callback) {
        throw new UnsupportedOperationException("updateAge is not supported on FireOS");
    }

    @Override // com.amazon.identity.auth.device.u0
    public final void a() {
        throw new UnsupportedOperationException("unregisterAgeClassificationListener is not supported on FireOS");
    }

    @Override // com.amazon.identity.auth.device.u0
    public final void a(MAPAgeClassificationManager.AgeClassificationListener ageClassificationListener) {
        throw new UnsupportedOperationException("registerAgeClassificationListener is not supported on FireOS");
    }

    @Override // com.amazon.identity.auth.device.u0
    public final MAPAgeClassificationManager.AgeSignalCategory b() {
        throw new UnsupportedOperationException("getAgeSignalCategory is not supported on FireOS");
    }
}
