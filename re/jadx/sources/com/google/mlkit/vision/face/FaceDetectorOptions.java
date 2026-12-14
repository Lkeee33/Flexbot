package com.google.mlkit.vision.face;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.internal.mlkit_vision_face.zzt;
import com.google.android.gms.internal.mlkit_vision_face.zzv;
import com.google.android.gms.internal.mlkit_vision_face.zzw;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
/* JADX INFO: loaded from: classes15.dex */
public final class FaceDetectorOptions {
    public static final int CLASSIFICATION_MODE_ALL = 2;
    public static final int CLASSIFICATION_MODE_NONE = 1;
    public static final int CONTOUR_MODE_ALL = 2;
    public static final int CONTOUR_MODE_NONE = 1;
    public static final int LANDMARK_MODE_ALL = 2;
    public static final int LANDMARK_MODE_NONE = 1;
    public static final int PERFORMANCE_MODE_ACCURATE = 2;
    public static final int PERFORMANCE_MODE_FAST = 1;
    public final int zza;
    public final float zzf;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-face-detection@@17.1.0 */
    public static class Builder {
        public int zza = 1;
        public float zzf = 0.1f;

        @NonNull
        public final FaceDetectorOptions build() {
            return new FaceDetectorOptions(this.zza, this.zzf);
        }
    }

    public /* synthetic */ FaceDetectorOptions(int i2, float f2) {
        this.zza = i2;
        this.zzf = f2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj != this) {
            if (!(obj instanceof FaceDetectorOptions)) {
                return false;
            }
            FaceDetectorOptions faceDetectorOptions = (FaceDetectorOptions) obj;
            if (Float.floatToIntBits(this.zzf) != Float.floatToIntBits(faceDetectorOptions.zzf) || !Objects.equal(Integer.valueOf(this.zza), Integer.valueOf(faceDetectorOptions.zza)) || !Objects.equal(1, 1) || !Objects.equal(1, 1)) {
                return false;
            }
            Boolean bool = Boolean.FALSE;
            if (!Objects.equal(bool, bool) || !Objects.equal(1, 1) || !Objects.equal(null, null)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(Float.floatToIntBits(this.zzf)), Integer.valueOf(this.zza), 1, 1, Boolean.FALSE, 1, null);
    }

    @NonNull
    public final String toString() {
        zzv zzvVarZza = zzw.zza("FaceDetectorOptions");
        zzvVarZza.zzb(this.zza, "landmarkMode");
        zzvVarZza.zzb(1, "contourMode");
        zzvVarZza.zzb(1, "classificationMode");
        zzvVarZza.zzb(1, "performanceMode");
        String strValueOf = String.valueOf(false);
        zzt zztVar = new zzt();
        zzvVarZza.zzc.zzc = zztVar;
        zzvVarZza.zzc = zztVar;
        zztVar.zzb = strValueOf;
        zztVar.zza = "trackingEnabled";
        zzvVarZza.zza("minFaceSize", this.zzf);
        return zzvVarZza.toString();
    }
}
