package com.amazon.rabbit.android.dvic.business;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.models.PhotoError;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: compiled from: DvicDebugPreferencesImpl.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Singleton
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00058V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/DvicDebugPreferencesImpl;", "Lcom/amazon/rabbit/android/dvic/business/DvicDebugPreferences;", "<init>", "()V", "value", "Lcom/amazon/rabbit/android/dvic/models/PhotoError;", "simulatedPhotoError", "getSimulatedPhotoError", "()Lcom/amazon/rabbit/android/dvic/models/PhotoError;", "setSimulatedPhotoError", "(Lcom/amazon/rabbit/android/dvic/models/PhotoError;)V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DvicDebugPreferencesImpl implements DvicDebugPreferences {
    public static final int $stable = 0;

    @Inject
    public DvicDebugPreferencesImpl() {
    }

    @Override // com.amazon.rabbit.android.dvic.business.DvicDebugPreferences
    public PhotoError getSimulatedPhotoError() {
        return null;
    }

    @Override // com.amazon.rabbit.android.dvic.business.DvicDebugPreferences
    public void setSimulatedPhotoError(PhotoError photoError) {
        throw new IllegalStateException("Must not be called in production");
    }
}
