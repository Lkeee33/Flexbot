package com.amplifyframework.ui.liveness.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.camera.camera2.Camera2UtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FaceLivenessDetector.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/amplifyframework/ui/liveness/ui/LivenessChallenge;", "", Camera2UtilsKt.LOG_CATEGORY_CAMERA, "Lcom/amplifyframework/ui/liveness/ui/Camera;", "<init>", "(Lcom/amplifyframework/ui/liveness/ui/Camera;)V", "getCamera", "()Lcom/amplifyframework/ui/liveness/ui/Camera;", "FaceMovement", "FaceMovementAndLight", "Lcom/amplifyframework/ui/liveness/ui/LivenessChallenge$FaceMovement;", "Lcom/amplifyframework/ui/liveness/ui/LivenessChallenge$FaceMovementAndLight;", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class LivenessChallenge {
    public static final int $stable = 0;
    private final Camera camera;

    /* JADX INFO: compiled from: FaceLivenessDetector.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amplifyframework/ui/liveness/ui/LivenessChallenge$FaceMovement;", "Lcom/amplifyframework/ui/liveness/ui/LivenessChallenge;", Camera2UtilsKt.LOG_CATEGORY_CAMERA, "Lcom/amplifyframework/ui/liveness/ui/Camera;", "<init>", "(Lcom/amplifyframework/ui/liveness/ui/Camera;)V", "getCamera", "()Lcom/amplifyframework/ui/liveness/ui/Camera;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FaceMovement extends LivenessChallenge {
        public static final int $stable = 0;
        private final Camera camera;

        /* JADX WARN: Multi-variable type inference failed */
        public FaceMovement() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FaceMovement(Camera camera) {
            super(camera, null);
            Intrinsics.checkNotNullParameter(camera, "camera");
            this.camera = camera;
        }

        public /* synthetic */ FaceMovement(Camera camera, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? Camera.Front.INSTANCE : camera);
        }

        public static /* synthetic */ FaceMovement copy$default(FaceMovement faceMovement, Camera camera, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                camera = faceMovement.camera;
            }
            return faceMovement.copy(camera);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Camera getCamera() {
            return this.camera;
        }

        public final FaceMovement copy(Camera camera) {
            Intrinsics.checkNotNullParameter(camera, "camera");
            return new FaceMovement(camera);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FaceMovement) && Intrinsics.areEqual(this.camera, ((FaceMovement) other).camera);
        }

        @Override // com.amplifyframework.ui.liveness.ui.LivenessChallenge
        public Camera getCamera() {
            return this.camera;
        }

        public int hashCode() {
            return this.camera.hashCode();
        }

        public String toString() {
            return "FaceMovement(camera=" + this.camera + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: FaceLivenessDetector.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/amplifyframework/ui/liveness/ui/LivenessChallenge$FaceMovementAndLight;", "Lcom/amplifyframework/ui/liveness/ui/LivenessChallenge;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FaceMovementAndLight extends LivenessChallenge {
        public static final int $stable = 0;
        public static final FaceMovementAndLight INSTANCE = new FaceMovementAndLight();

        /* JADX WARN: Multi-variable type inference failed */
        private FaceMovementAndLight() {
            super(null, 1, 0 == true ? 1 : 0);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof FaceMovementAndLight);
        }

        public int hashCode() {
            return 490294763;
        }

        public String toString() {
            return "FaceMovementAndLight";
        }
    }

    private LivenessChallenge(Camera camera) {
        this.camera = camera;
    }

    public /* synthetic */ LivenessChallenge(Camera camera, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? Camera.Front.INSTANCE : camera, null);
    }

    public /* synthetic */ LivenessChallenge(Camera camera, DefaultConstructorMarker defaultConstructorMarker) {
        this(camera);
    }

    public Camera getCamera() {
        return this.camera;
    }
}
