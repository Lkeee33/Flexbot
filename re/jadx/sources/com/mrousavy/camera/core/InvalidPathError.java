package com.mrousavy.camera.core;

import androidx.room.RoomMasterTable$$ExternalSyntheticOutline0;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;

/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class InvalidPathError extends CameraError {
    public InvalidPathError(String str) {
        super("capture", "invalid-path", RoomMasterTable$$ExternalSyntheticOutline0.m(str, RabbitGeoStudioLaunchContext.PARAM_PATH, "The given path (", str, ") is invalid, or not writable!"), null);
    }
}
