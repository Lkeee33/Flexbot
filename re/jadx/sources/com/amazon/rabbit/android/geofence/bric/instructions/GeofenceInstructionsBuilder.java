package com.amazon.rabbit.android.geofence.bric.instructions;

import android.content.Context;
import android.view.ViewGroup;
import com.amazon.rabbit.brics.ViewBuilder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeofenceInstructionsBuilder.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\fJ\u001a\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsBuilder;", "Lcom/amazon/rabbit/brics/ViewBuilder;", "Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsView;", "<init>", "()V", "context", "Landroid/content/Context;", "getContext$RabbitAndroidGeofence_Kotlin_release", "()Landroid/content/Context;", "setContext$RabbitAndroidGeofence_Kotlin_release", "(Landroid/content/Context;)V", "contract", "Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsContract;", "getContract$RabbitAndroidGeofence_Kotlin_release", "()Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsContract;", "setContract$RabbitAndroidGeofence_Kotlin_release", "(Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsContract;)V", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/android/geofence/bric/instructions/GeofenceInstructionsRouter;", "onCreateView", "parent", "Landroid/view/ViewGroup;", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GeofenceInstructionsBuilder implements ViewBuilder<GeofenceInstructionsView> {

    @Inject
    public Context context;
    public GeofenceInstructionsContract contract;

    public final GeofenceInstructionsRouter build(GeofenceInstructionsContract contract) {
        Intrinsics.checkNotNullParameter(contract, "contract");
        setContract$RabbitAndroidGeofence_Kotlin_release(contract);
        return new GeofenceInstructionsRouter(new GeofenceInstructionsInteractor(contract), this, contract);
    }

    public final Context getContext$RabbitAndroidGeofence_Kotlin_release() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final GeofenceInstructionsContract getContract$RabbitAndroidGeofence_Kotlin_release() {
        GeofenceInstructionsContract geofenceInstructionsContract = this.contract;
        if (geofenceInstructionsContract != null) {
            return geofenceInstructionsContract;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contract");
        return null;
    }

    @Override // com.amazon.rabbit.brics.ViewBuilder
    public GeofenceInstructionsView onCreateView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new GeofenceInstructionsView(context, getContract$RabbitAndroidGeofence_Kotlin_release());
    }

    public final void setContext$RabbitAndroidGeofence_Kotlin_release(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public final void setContract$RabbitAndroidGeofence_Kotlin_release(GeofenceInstructionsContract geofenceInstructionsContract) {
        Intrinsics.checkNotNullParameter(geofenceInstructionsContract, "<set-?>");
        this.contract = geofenceInstructionsContract;
    }
}
