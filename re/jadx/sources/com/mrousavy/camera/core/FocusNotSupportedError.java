package com.mrousavy.camera.core;

import com.amazon.location.engine.source.fusion.DeviceLocationProviderAdapter;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mrousavy/camera/core/FocusNotSupportedError;", "Lcom/mrousavy/camera/core/CameraError;", "<init>", "()V", "react-native-vision-camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FocusNotSupportedError extends CameraError {
    public FocusNotSupportedError() {
        super(DeviceLocationProviderAdapter.PROVIDER_NAME, "focus-not-supported", "The currently selected camera device does not support focusing!", null);
    }
}
