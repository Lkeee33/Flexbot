package com.mrousavy.camera.core;

import a.Q$$ExternalSyntheticOutline0;
import com.mrousavy.camera.core.types.VideoStabilizationMode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class InvalidVideoStabilizationMode extends CameraError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidVideoStabilizationMode(VideoStabilizationMode mode) {
        super("format", "invalid-video-stabilization-mode", Q$$ExternalSyntheticOutline0.m("The given format does not support the videoStabilizationMode \"", mode.getUnionValue(), "\"! Select a format that contains ", mode.getUnionValue(), " in `format.supportedVideoStabilizationModes`."), null);
        Intrinsics.checkNotNullParameter(mode, "mode");
    }
}
