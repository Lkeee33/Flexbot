package com.amazon.rabbit.android.geofence.bric.instructions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeofenceInstructionsContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsContract;", "", "instructionsText", "", "actionText", "listener", "Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsListener;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsListener;)V", "getInstructionsText", "()Ljava/lang/String;", "getActionText", "getListener", "()Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsListener;", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class GeofenceInstructionsContract {
    private final String actionText;
    private final String instructionsText;
    private final GeofenceInstructionsListener listener;

    public GeofenceInstructionsContract(String instructionsText, String actionText, GeofenceInstructionsListener geofenceInstructionsListener) {
        Intrinsics.checkNotNullParameter(instructionsText, "instructionsText");
        Intrinsics.checkNotNullParameter(actionText, "actionText");
        this.instructionsText = instructionsText;
        this.actionText = actionText;
        this.listener = geofenceInstructionsListener;
    }

    public final String getActionText() {
        return this.actionText;
    }

    public final String getInstructionsText() {
        return this.instructionsText;
    }

    public final GeofenceInstructionsListener getListener() {
        return this.listener;
    }
}
