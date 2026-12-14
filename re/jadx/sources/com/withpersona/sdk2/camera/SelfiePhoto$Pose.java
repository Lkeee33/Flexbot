package com.withpersona.sdk2.camera;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: SelfiePhoto.kt */
/* JADX INFO: loaded from: classes19.dex */
public abstract class SelfiePhoto$Pose {
    public final Bitmap bitmap;

    /* JADX INFO: compiled from: SelfiePhoto.kt */
    public static final class Center extends SelfiePhoto$Pose {
    }

    /* JADX INFO: compiled from: SelfiePhoto.kt */
    public static final class Down extends SelfiePhoto$Pose {
    }

    /* JADX INFO: compiled from: SelfiePhoto.kt */
    public static final class Left extends SelfiePhoto$Pose {
    }

    /* JADX INFO: compiled from: SelfiePhoto.kt */
    public static final class Right extends SelfiePhoto$Pose {
    }

    /* JADX INFO: compiled from: SelfiePhoto.kt */
    public static final class Up extends SelfiePhoto$Pose {
    }

    public SelfiePhoto$Pose(Bitmap bitmap) {
        this.bitmap = bitmap;
    }
}
