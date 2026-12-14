package com.withpersona.sdk2.camera.camera2;

/* JADX INFO: compiled from: Camera2Manager.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class Camera2ManagerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String toErrorMessage(int i2) {
        if (i2 == 1) {
            return "Camera in use";
        }
        if (i2 == 2) {
            return "Maximum cameras in use";
        }
        if (i2 == 3) {
            return "Device policy";
        }
        if (i2 != 4) {
            return i2 != 5 ? "Unknown" : "Fatal (service)";
        }
        return "Fatal (device)";
    }
}
