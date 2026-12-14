package com.mrousavy.camera.core;

import androidx.room.RoomMasterTable$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class PropRequiresFormatToBeNonNullError extends CameraError {
    public PropRequiresFormatToBeNonNullError(String str) {
        super("format", "format-required", RoomMasterTable$$ExternalSyntheticOutline0.m(str, "propName", "The prop \"", str, "\" requires a format to be set, but format was null!"), null);
    }
}
