package com.amazon.rabbit.android.dvic.business;

import com.amazon.rabbit.android.dvic.models.PhotoError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DvicDebugPreferences.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"throwIfSimulated", "", "Lcom/amazon/rabbit/android/dvic/business/DvicDebugPreferences;", "photoError", "Lcom/amazon/rabbit/android/dvic/models/PhotoError;", "RabbitDriverToVehicle-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DvicDebugPreferencesKt {
    public static final void throwIfSimulated(DvicDebugPreferences dvicDebugPreferences, PhotoError photoError) {
        Intrinsics.checkNotNullParameter(dvicDebugPreferences, "<this>");
        Intrinsics.checkNotNullParameter(photoError, "photoError");
        if (dvicDebugPreferences.getSimulatedPhotoError() != photoError) {
            return;
        }
        throw new IllegalStateException(("Simulating " + photoError).toString());
    }
}
