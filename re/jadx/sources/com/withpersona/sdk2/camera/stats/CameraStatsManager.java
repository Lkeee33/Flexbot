package com.withpersona.sdk2.camera.stats;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: compiled from: CameraStatsManager.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface CameraStatsManager {

    /* JADX INFO: compiled from: CameraStatsManager.kt */
    public static final class CameraStats {
        public final double averageRotation;

        public CameraStats(double d2) {
            this.averageRotation = d2;
        }

        public static CameraStats copy$default(CameraStats cameraStats, double d2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                d2 = cameraStats.averageRotation;
            }
            cameraStats.getClass();
            return new CameraStats(d2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof CameraStats) && Double.compare(this.averageRotation, ((CameraStats) obj).averageRotation) == 0;
        }

        public final int hashCode() {
            return Double.hashCode(this.averageRotation);
        }

        public final String toString() {
            return "CameraStats(averageRotation=" + this.averageRotation + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    CameraStats getCameraStats();

    void resetStats();

    void startRecordingState();

    void stopRecordingState();
}
