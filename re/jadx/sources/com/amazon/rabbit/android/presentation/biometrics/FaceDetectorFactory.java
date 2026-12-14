package com.amazon.rabbit.android.presentation.biometrics;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.vision.face.FaceDetector;
import com.google.android.gms.vision.face.internal.client.zzc;
import com.google.android.gms.vision.face.internal.client.zze;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FaceDetectorFactory.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/FaceDetectorFactory;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getFaceDetector", "Lcom/google/android/gms/vision/face/FaceDetector;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class FaceDetectorFactory {
    public static final int $stable = 8;
    private final Context context;

    @Inject
    public FaceDetectorFactory(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public FaceDetector getFaceDetector() {
        Context context = this.context;
        zze zzeVar = new zze();
        zzeVar.mode = 0;
        zzeVar.landmarkType = 0;
        zzeVar.zzcn = 1;
        zzeVar.zzcm = false;
        zzeVar.trackingEnabled = false;
        zzeVar.proportionalMinFaceSize = -1.0f;
        if (!FaceDetector.zza(zzeVar)) {
            throw new IllegalArgumentException("Invalid build options");
        }
        FaceDetector faceDetector = new FaceDetector(new zzc(context, zzeVar));
        Intrinsics.checkNotNullExpressionValue(faceDetector, "build(...)");
        return faceDetector;
    }
}
