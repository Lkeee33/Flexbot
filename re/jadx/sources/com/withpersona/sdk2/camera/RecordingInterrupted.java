package com.withpersona.sdk2.camera;

/* JADX INFO: compiled from: CameraController.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class RecordingInterrupted extends CameraError {
    public final boolean isClosedDueToBadCameraConfiguration;

    public RecordingInterrupted(boolean z2) {
        super(0);
        this.isClosedDueToBadCameraConfiguration = z2;
    }
}
