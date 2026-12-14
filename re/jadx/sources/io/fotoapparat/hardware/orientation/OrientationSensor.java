package io.fotoapparat.hardware.orientation;

import android.content.Context;
import io.fotoapparat.hardware.Device;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OrientationSensor.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class OrientationSensor {
    public final Device device;
    public Orientation lastKnownDeviceOrientation;
    public Function1<? super OrientationState, Unit> listener;
    public final RotationListener rotationListener;

    public OrientationSensor(Context context, Device device) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(device, "device");
        Intrinsics.checkParameterIsNotNull(context, "context");
        RotationListener rotationListener = new RotationListener(context);
        Intrinsics.checkParameterIsNotNull(rotationListener, "rotationListener");
        Intrinsics.checkParameterIsNotNull(device, "device");
        this.rotationListener = rotationListener;
        this.device = device;
        OrientationSensor$onOrientationChanged$1 orientationSensor$onOrientationChanged$1 = new OrientationSensor$onOrientationChanged$1(this);
        this.lastKnownDeviceOrientation = Orientation.Vertical.Portrait.INSTANCE;
        Intrinsics.checkParameterIsNotNull(orientationSensor$onOrientationChanged$1, "<set-?>");
        rotationListener.orientationChanged = orientationSensor$onOrientationChanged$1;
    }

    public static final /* synthetic */ Function1 access$getListener$p(OrientationSensor orientationSensor) {
        Function1<? super OrientationState, Unit> function1 = orientationSensor.listener;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
        }
        return function1;
    }
}
