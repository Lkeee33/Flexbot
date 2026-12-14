package com.amazon.rabbit.android.geofence.bric.instructions;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeofenceInstructionsInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsViewState;", "", "showActionText", "", "<init>", "(Z)V", "getShowActionText", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeofenceInstructionsViewState {
    private final boolean showActionText;

    public GeofenceInstructionsViewState(boolean z2) {
        this.showActionText = z2;
    }

    public static /* synthetic */ GeofenceInstructionsViewState copy$default(GeofenceInstructionsViewState geofenceInstructionsViewState, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = geofenceInstructionsViewState.showActionText;
        }
        return geofenceInstructionsViewState.copy(z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShowActionText() {
        return this.showActionText;
    }

    public final GeofenceInstructionsViewState copy(boolean showActionText) {
        return new GeofenceInstructionsViewState(showActionText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GeofenceInstructionsViewState) && this.showActionText == ((GeofenceInstructionsViewState) other).showActionText;
    }

    public final boolean getShowActionText() {
        return this.showActionText;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showActionText);
    }

    public String toString() {
        return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("GeofenceInstructionsViewState(showActionText=", CrashDetailKeys.CLOSED_PARENTHESIS, this.showActionText);
    }
}
