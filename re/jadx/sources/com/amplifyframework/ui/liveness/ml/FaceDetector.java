package com.amplifyframework.ui.liveness.ml;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.RectF;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.majixplatform.featureflag.FeatureFlaggingImpl;
import com.amplifyframework.predictions.aws.models.FaceTargetChallenge;
import com.amplifyframework.predictions.aws.models.FaceTargetMatchingParameters;
import com.amplifyframework.ui.liveness.R;
import com.amplifyframework.ui.liveness.state.LivenessState;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: compiled from: FaceDetector.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u0000 12\u00020\u0001:\u0006,-./01B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J9\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\f2\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\f¢\u0006\u0002\u0010\u000fJF\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0013J\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J(\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0002J\u0010\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u0013H\u0002J*\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00072\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H\u0002J\u0018\u0010)\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/amplifyframework/ui/liveness/ml/FaceDetector;", "", "livenessState", "Lcom/amplifyframework/ui/liveness/state/LivenessState;", "<init>", "(Lcom/amplifyframework/ui/liveness/state/LivenessState;)V", "anchors", "", "Lcom/amplifyframework/ui/liveness/ml/FaceDetector$Anchor;", "getBoundingBoxes", "Lcom/amplifyframework/ui/liveness/ml/FaceDetector$Detection;", "outputBoxes", "", "", "outputScores", "([[[F[[[F)Ljava/util/List;", "generateBoundingBoxFromLandmarks", "Landroid/graphics/RectF;", "faceBottom", "", "leftEye", "Lcom/amplifyframework/ui/liveness/ml/FaceDetector$Landmark;", "rightEye", "nose", "mouth", "leftEar", "rightEar", "heightWidthRatio", "generateAnchors", "calculateScale", "minScale", "maxScale", "strideIndex", "", "numStrides", "computeSigmoid", "inputValue", "weightedNonMaxSuppression", "indexedScores", "Lcom/amplifyframework/ui/liveness/ml/FaceDetector$IndexedScore;", "detections", "overlapSimilarity", "rect1", "rect2", "Anchor", "Landmark", "Detection", "IndexedScore", "FaceOvalPosition", "Companion", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FaceDetector {
    private static final float ALPHA = 2.0f;
    private static final float ANCHOR_OFFSET_X = 0.5f;
    private static final float ANCHOR_OFFSET_Y = 0.5f;
    private static final int ASPECT_RATIOS_SIZE = 1;
    private static final float GAMMA = 1.8f;
    public static final float H_SCALE = 128.0f;
    private static final int INPUT_SIZE_HEIGHT = 128;
    private static final int INPUT_SIZE_WIDTH = 128;
    private static final float MAX_SCALE = 0.75f;
    private static final float MIN_SCALE = 0.1484375f;
    private static final float MIN_SUPPRESSION_THRESHOLD = 0.3f;
    public static final int NUM_BOXES = 896;
    public static final int NUM_COORDS = 16;
    public static final float W_SCALE = 128.0f;
    public static final float X_SCALE = 128.0f;
    public static final float Y_SCALE = 128.0f;
    private final List<Anchor> anchors;
    private final LivenessState livenessState;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<Integer> strides = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{8, 16, 16, 16});

    /* JADX INFO: compiled from: FaceDetector.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/amplifyframework/ui/liveness/ml/FaceDetector$Anchor;", "", "xCenter", "", "yCenter", "h", "w", "<init>", "(FFFF)V", "getXCenter", "()F", "getYCenter", "getH", "getW", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Anchor {
        private final float h;
        private final float w;
        private final float xCenter;
        private final float yCenter;

        public Anchor(float f2, float f3, float f4, float f5) {
            this.xCenter = f2;
            this.yCenter = f3;
            this.h = f4;
            this.w = f5;
        }

        public final float getH() {
            return this.h;
        }

        public final float getW() {
            return this.w;
        }

        public final float getXCenter() {
            return this.xCenter;
        }

        public final float getYCenter() {
            return this.yCenter;
        }
    }

    /* JADX INFO: compiled from: FaceDetector.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"J&\u0010#\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0005J.\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\bJ\u001d\u0010,\u001a\u00020\u00052\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'H\u0001¢\u0006\u0002\b-J%\u0010.\u001a\u00020\u00052\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'H\u0001¢\u0006\u0002\b/J\"\u00100\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u00052\b\b\u0002\u00101\u001a\u00020\bH\u0002J\u0016\u00102\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u001f2\u0006\u00104\u001a\u00020\u001fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/amplifyframework/ui/liveness/ml/FaceDetector$Companion;", "", "<init>", "()V", "MIN_SUPPRESSION_THRESHOLD", "", "strides", "", "", "ASPECT_RATIOS_SIZE", "MIN_SCALE", "MAX_SCALE", "ANCHOR_OFFSET_X", "ANCHOR_OFFSET_Y", "INPUT_SIZE_HEIGHT", "INPUT_SIZE_WIDTH", "ALPHA", FeatureFlaggingImpl.GAMMA_ENVIRONMENT, "X_SCALE", "Y_SCALE", "H_SCALE", "W_SCALE", "NUM_BOXES", "NUM_COORDS", "loadModel", "Lorg/tensorflow/lite/Interpreter;", "context", "Landroid/content/Context;", "calculateFaceOvalPosition", "Lcom/amplifyframework/ui/liveness/ml/FaceDetector$FaceOvalPosition;", OptionalModuleUtils.FACE, "Landroid/graphics/RectF;", "ovalRect", "faceOvalMatching", "Lcom/amplifyframework/predictions/aws/models/FaceTargetMatchingParameters;", "calculateFaceMatchPercentage", "initialIou", "calculateFaceDistance", "leftEye", "Lcom/amplifyframework/ui/liveness/ml/FaceDetector$Landmark;", "rightEye", "mouth", "width", "height", "calculatePupilDistance", "calculatePupilDistance$liveness_release", "calculateFaceHeight", "calculateFaceHeight$liveness_release", "getStaticOvalWidth", "enlargeFactor", "intersectionOverUnion", "boxOne", "boxTwo", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final float getStaticOvalWidth(float width, float height, int enlargeFactor) {
            float f2 = enlargeFactor * 0.8f;
            if (width > height) {
                width = height * 0.75f;
            }
            return f2 * width;
        }

        public static /* synthetic */ float getStaticOvalWidth$default(Companion companion, float f2, float f3, int i2, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                i2 = 1;
            }
            return companion.getStaticOvalWidth(f2, f3, i2);
        }

        public final float calculateFaceDistance(Landmark leftEye, Landmark rightEye, Landmark mouth, int width, int height) {
            Intrinsics.checkNotNullParameter(leftEye, "leftEye");
            Intrinsics.checkNotNullParameter(rightEye, "rightEye");
            Intrinsics.checkNotNullParameter(mouth, "mouth");
            return ((((calculateFaceHeight$liveness_release(leftEye, rightEye, mouth) * FaceDetector.GAMMA) + (calculatePupilDistance$liveness_release(leftEye, rightEye) * 2.0f)) / 2.0f) / 2.0f) / getStaticOvalWidth$default(this, width, height, 0, 4, null);
        }

        @VisibleForTesting(otherwise = 2)
        public final float calculateFaceHeight$liveness_release(Landmark leftEye, Landmark rightEye, Landmark mouth) {
            Intrinsics.checkNotNullParameter(leftEye, "leftEye");
            Intrinsics.checkNotNullParameter(rightEye, "rightEye");
            Intrinsics.checkNotNullParameter(mouth, "mouth");
            float f2 = 2;
            double d2 = 2;
            return (float) Math.sqrt(((float) Math.pow(((rightEye.getX() + leftEye.getX()) / f2) - mouth.getX(), d2)) + ((float) Math.pow(((rightEye.getY() + leftEye.getY()) / f2) - mouth.getY(), d2)));
        }

        public final float calculateFaceMatchPercentage(RectF face, RectF ovalRect, FaceTargetMatchingParameters faceOvalMatching, float initialIou) {
            Intrinsics.checkNotNullParameter(face, "face");
            Intrinsics.checkNotNullParameter(ovalRect, "ovalRect");
            Intrinsics.checkNotNullParameter(faceOvalMatching, "faceOvalMatching");
            return Math.max(Math.min(1.0f, (((intersectionOverUnion(face, ovalRect) - initialIou) * 0.75f) / (faceOvalMatching.getTargetIouThreshold() - initialIou)) + 0.25f), 0.0f);
        }

        public final FaceOvalPosition calculateFaceOvalPosition(RectF face, RectF ovalRect, FaceTargetMatchingParameters faceOvalMatching) {
            Intrinsics.checkNotNullParameter(face, "face");
            Intrinsics.checkNotNullParameter(ovalRect, "ovalRect");
            Intrinsics.checkNotNullParameter(faceOvalMatching, "faceOvalMatching");
            float fIntersectionOverUnion = intersectionOverUnion(face, ovalRect);
            float targetIouWidthThreshold = faceOvalMatching.getTargetIouWidthThreshold() * ovalRect.width();
            float targetIouHeightThreshold = faceOvalMatching.getTargetIouHeightThreshold() * ovalRect.height();
            float faceIouWidthThreshold = faceOvalMatching.getFaceIouWidthThreshold() * ovalRect.width();
            float faceIouHeightThreshold = faceOvalMatching.getFaceIouHeightThreshold() * ovalRect.height();
            if (fIntersectionOverUnion > faceOvalMatching.getTargetIouThreshold() && Math.abs(ovalRect.left - face.left) < targetIouWidthThreshold && Math.abs(ovalRect.right - face.right) < targetIouWidthThreshold && Math.abs(ovalRect.bottom - face.bottom) < targetIouHeightThreshold) {
                return FaceOvalPosition.MATCHED;
            }
            float f2 = ovalRect.left;
            float f3 = face.left;
            if (f2 > f3 && ovalRect.right > face.right) {
                return FaceOvalPosition.TOO_FAR_LEFT;
            }
            if (f3 <= f2 || face.right <= ovalRect.right) {
                return (ovalRect.top - face.top > faceIouHeightThreshold || face.bottom - ovalRect.bottom > faceIouHeightThreshold || (f2 - f3 > faceIouWidthThreshold && face.right - ovalRect.right > faceIouWidthThreshold)) ? FaceOvalPosition.TOO_CLOSE : FaceOvalPosition.TOO_FAR;
            }
            return FaceOvalPosition.TOO_FAR_RIGHT;
        }

        @VisibleForTesting(otherwise = 2)
        public final float calculatePupilDistance$liveness_release(Landmark leftEye, Landmark rightEye) {
            Intrinsics.checkNotNullParameter(leftEye, "leftEye");
            Intrinsics.checkNotNullParameter(rightEye, "rightEye");
            double d2 = 2;
            return (float) Math.sqrt(((float) Math.pow(leftEye.getX() - rightEye.getX(), d2)) + ((float) Math.pow(leftEye.getY() - rightEye.getY(), d2)));
        }

        public final float intersectionOverUnion(RectF boxOne, RectF boxTwo) {
            Intrinsics.checkNotNullParameter(boxOne, "boxOne");
            Intrinsics.checkNotNullParameter(boxTwo, "boxTwo");
            float fMax = Math.max(boxOne.left, boxTwo.left);
            float fMax2 = Math.max(boxOne.top, boxTwo.top);
            float fMin = Math.min(boxOne.right, boxTwo.right);
            float fMin2 = Math.min(boxOne.bottom, boxTwo.bottom);
            float fMax3 = Math.max(0.0f, fMin2 - fMax2) * Math.max(0.0f, fMin - fMax);
            if (fMax3 == 0.0f) {
                return 0.0f;
            }
            return fMax3 / ((Math.abs((boxTwo.right - boxTwo.left) * (boxTwo.bottom - boxTwo.top)) + Math.abs((boxOne.right - boxOne.left) * (boxOne.bottom - boxOne.top))) - fMax3);
        }

        public final Interpreter loadModel(Context context) throws IOException {
            Intrinsics.checkNotNullParameter(context, "context");
            AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd("face_detection_short_range.tflite");
            Intrinsics.checkNotNullExpressionValue(assetFileDescriptorOpenFd, "openFd(...)");
            return new Interpreter(new FileInputStream(assetFileDescriptorOpenFd.getFileDescriptor()).getChannel().map(FileChannel.MapMode.READ_ONLY, assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getDeclaredLength()), null);
        }
    }

    /* JADX INFO: compiled from: FaceDetector.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/amplifyframework/ui/liveness/ml/FaceDetector$Detection;", "", "location", "Landroid/graphics/RectF;", "leftEye", "Lcom/amplifyframework/ui/liveness/ml/FaceDetector$Landmark;", "rightEye", "nose", "mouth", "leftEar", "rightEar", "score", "", "<init>", "(Landroid/graphics/RectF;Lcom/amplifyframework/ui/liveness/ml/FaceDetector$Landmark;Lcom/amplifyframework/ui/liveness/ml/FaceDetector$Landmark;Lcom/amplifyframework/ui/liveness/ml/FaceDetector$Landmark;Lcom/amplifyframework/ui/liveness/ml/FaceDetector$Landmark;Lcom/amplifyframework/ui/liveness/ml/FaceDetector$Landmark;Lcom/amplifyframework/ui/liveness/ml/FaceDetector$Landmark;F)V", "getLocation", "()Landroid/graphics/RectF;", "getLeftEye", "()Lcom/amplifyframework/ui/liveness/ml/FaceDetector$Landmark;", "getRightEye", "getNose", "getMouth", "getLeftEar", "getRightEar", "getScore", "()F", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Detection {
        public static final int $stable = 8;
        private final Landmark leftEar;
        private final Landmark leftEye;
        private final RectF location;
        private final Landmark mouth;
        private final Landmark nose;
        private final Landmark rightEar;
        private final Landmark rightEye;
        private final float score;

        public Detection(RectF location, Landmark leftEye, Landmark rightEye, Landmark nose, Landmark mouth, Landmark leftEar, Landmark rightEar, float f2) {
            Intrinsics.checkNotNullParameter(location, "location");
            Intrinsics.checkNotNullParameter(leftEye, "leftEye");
            Intrinsics.checkNotNullParameter(rightEye, "rightEye");
            Intrinsics.checkNotNullParameter(nose, "nose");
            Intrinsics.checkNotNullParameter(mouth, "mouth");
            Intrinsics.checkNotNullParameter(leftEar, "leftEar");
            Intrinsics.checkNotNullParameter(rightEar, "rightEar");
            this.location = location;
            this.leftEye = leftEye;
            this.rightEye = rightEye;
            this.nose = nose;
            this.mouth = mouth;
            this.leftEar = leftEar;
            this.rightEar = rightEar;
            this.score = f2;
        }

        public final Landmark getLeftEar() {
            return this.leftEar;
        }

        public final Landmark getLeftEye() {
            return this.leftEye;
        }

        public final RectF getLocation() {
            return this.location;
        }

        public final Landmark getMouth() {
            return this.mouth;
        }

        public final Landmark getNose() {
            return this.nose;
        }

        public final Landmark getRightEar() {
            return this.rightEar;
        }

        public final Landmark getRightEye() {
            return this.rightEye;
        }

        public final float getScore() {
            return this.score;
        }
    }

    /* JADX INFO: compiled from: FaceDetector.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amplifyframework/ui/liveness/ml/FaceDetector$FaceOvalPosition;", "", "instructionStringRes", "", "<init>", "(Ljava/lang/String;II)V", "getInstructionStringRes", "()I", "MATCHED", "TOO_FAR_LEFT", "TOO_FAR_RIGHT", "TOO_CLOSE", "TOO_FAR", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum FaceOvalPosition {
        MATCHED(R.string.amplify_ui_liveness_challenge_instruction_hold_face_during_freshness),
        TOO_FAR_LEFT(R.string.amplify_ui_liveness_challenge_instruction_move_face_closer),
        TOO_FAR_RIGHT(R.string.amplify_ui_liveness_challenge_instruction_move_face_closer),
        TOO_CLOSE(R.string.amplify_ui_liveness_challenge_instruction_move_face_further),
        TOO_FAR(R.string.amplify_ui_liveness_challenge_instruction_move_face_closer);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int instructionStringRes;

        FaceOvalPosition(int i2) {
            this.instructionStringRes = i2;
        }

        public static EnumEntries<FaceOvalPosition> getEntries() {
            return $ENTRIES;
        }

        public final int getInstructionStringRes() {
            return this.instructionStringRes;
        }
    }

    /* JADX INFO: compiled from: FaceDetector.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amplifyframework/ui/liveness/ml/FaceDetector$IndexedScore;", "", "index", "", "score", "", "<init>", "(IF)V", "getIndex", "()I", "getScore", "()F", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class IndexedScore {
        private final int index;
        private final float score;

        public IndexedScore(int i2, float f2) {
            this.index = i2;
            this.score = f2;
        }

        public final int getIndex() {
            return this.index;
        }

        public final float getScore() {
            return this.score;
        }
    }

    /* JADX INFO: compiled from: FaceDetector.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/amplifyframework/ui/liveness/ml/FaceDetector$Landmark;", "", "x", "", "y", "<init>", "(FF)V", "getX", "()F", "getY", "liveness_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Landmark {
        public static final int $stable = 0;
        private final float x;
        private final float y;

        public Landmark(float f2, float f3) {
            this.x = f2;
            this.y = f3;
        }

        public final float getX() {
            return this.x;
        }

        public final float getY() {
            return this.y;
        }
    }

    public FaceDetector(LivenessState livenessState) {
        Intrinsics.checkNotNullParameter(livenessState, "livenessState");
        this.livenessState = livenessState;
        this.anchors = generateAnchors();
    }

    private final float calculateScale(float minScale, float maxScale, int strideIndex, int numStrides) {
        return ((((maxScale - minScale) * 1.0f) * strideIndex) / (numStrides - 1.0f)) + minScale;
    }

    private final float computeSigmoid(float inputValue) {
        return 1.0f / (((float) Math.exp(Math.min(Math.max(inputValue, -100.0f), 100.0f) * (-1))) + 1.0f);
    }

    private final List<Anchor> generateAnchors() {
        Float fValueOf = Float.valueOf(1.0f);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < strides.size()) {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            int i3 = i2;
            while (true) {
                List<Integer> list = strides;
                if (i3 >= list.size() || list.get(i3).intValue() != list.get(i2).intValue()) {
                    break;
                }
                float fCalculateScale = calculateScale(MIN_SCALE, 0.75f, i3, list.size());
                arrayList4.add(fValueOf);
                arrayList5.add(Float.valueOf(fCalculateScale));
                arrayList5.add(Float.valueOf((float) Math.sqrt(fCalculateScale * (i3 == list.size() + (-1) ? 1.0f : calculateScale(MIN_SCALE, 0.75f, i3 + 1, list.size())))));
                arrayList4.add(fValueOf);
                i3++;
            }
            int size = arrayList4.size();
            for (int i4 = 0; i4 < size; i4++) {
                float fSqrt = (float) Math.sqrt(((Number) arrayList4.get(i4)).floatValue());
                arrayList2.add(Float.valueOf(((Number) arrayList5.get(i4)).floatValue() / fSqrt));
                arrayList3.add(Float.valueOf(((Number) arrayList5.get(i4)).floatValue() * fSqrt));
            }
            double dIntValue = 128.0f / strides.get(i2).intValue();
            int iCeil = (int) Math.ceil(dIntValue);
            int iCeil2 = (int) Math.ceil(dIntValue);
            for (int i5 = 0; i5 < iCeil; i5++) {
                for (int i6 = 0; i6 < iCeil2; i6++) {
                    int size2 = arrayList2.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        arrayList.add(new Anchor(((i6 + 0.5f) * 1.0f) / iCeil2, ((i5 + 0.5f) * 1.0f) / iCeil, 1.0f, 1.0f));
                    }
                }
            }
            i2 = i3;
        }
        return arrayList;
    }

    private final float overlapSimilarity(RectF rect1, RectF rect2) {
        if (!RectF.intersects(rect1, rect2)) {
            return 0.0f;
        }
        RectF rectF = new RectF();
        rectF.setIntersect(rect1, rect2);
        float fWidth = rectF.width() * rectF.height();
        float fWidth2 = ((rect2.width() * rect2.height()) + (rect1.width() * rect1.height())) - fWidth;
        if (fWidth2 > 0.0f) {
            return fWidth / fWidth2;
        }
        return 0.0f;
    }

    private final List<Detection> weightedNonMaxSuppression(List<IndexedScore> indexedScores, List<Detection> detections) {
        ArrayList arrayList;
        Detection detection;
        Landmark landmark;
        Landmark landmark2;
        Landmark landmark3;
        Landmark landmark4;
        List<IndexedScore> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) indexedScores);
        ArrayList arrayList2 = new ArrayList();
        ArrayList<IndexedScore> arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        while (!mutableList.isEmpty()) {
            Detection detection2 = detections.get(((IndexedScore) mutableList.get(0)).getIndex());
            if (detection2.getScore() < -1.0f) {
                break;
            }
            arrayList2.clear();
            arrayList3.clear();
            RectF rectF = new RectF(detection2.getLocation());
            for (IndexedScore indexedScore : mutableList) {
                if (overlapSimilarity(new RectF(detections.get(indexedScore.getIndex()).getLocation()), rectF) > 0.3f) {
                    arrayList3.add(indexedScore);
                } else {
                    arrayList2.add(indexedScore);
                }
            }
            RectF rectF2 = new RectF(detection2.getLocation());
            Landmark leftEye = detection2.getLeftEye();
            Landmark rightEye = detection2.getRightEye();
            Landmark nose = detection2.getNose();
            Landmark mouth = detection2.getMouth();
            Landmark leftEar = detection2.getLeftEar();
            Landmark rightEar = detection2.getRightEar();
            if (arrayList3.isEmpty()) {
                arrayList = arrayList3;
                detection = detection2;
                landmark = nose;
                landmark2 = mouth;
                landmark3 = leftEar;
                landmark4 = rightEar;
            } else {
                float score = 0.0f;
                float score2 = 0.0f;
                float score3 = 0.0f;
                float score4 = 0.0f;
                float score5 = 0.0f;
                float x2 = 0.0f;
                float y2 = 0.0f;
                float x3 = 0.0f;
                float y3 = 0.0f;
                float x4 = 0.0f;
                float y4 = 0.0f;
                float x5 = 0.0f;
                float y5 = 0.0f;
                float x6 = 0.0f;
                float y6 = 0.0f;
                float x7 = 0.0f;
                float y7 = 0.0f;
                for (IndexedScore indexedScore2 : arrayList3) {
                    score2 += indexedScore2.getScore();
                    ArrayList arrayList5 = arrayList3;
                    RectF location = detections.get(indexedScore2.getIndex()).getLocation();
                    Detection detection3 = detection2;
                    Landmark leftEye2 = detections.get(indexedScore2.getIndex()).getLeftEye();
                    Landmark rightEye2 = detections.get(indexedScore2.getIndex()).getRightEye();
                    Landmark nose2 = detections.get(indexedScore2.getIndex()).getNose();
                    Landmark mouth2 = detections.get(indexedScore2.getIndex()).getMouth();
                    Landmark leftEar2 = detections.get(indexedScore2.getIndex()).getLeftEar();
                    Landmark rightEar2 = detections.get(indexedScore2.getIndex()).getRightEar();
                    score += location.left * indexedScore2.getScore();
                    score3 += location.top * indexedScore2.getScore();
                    score4 += location.right * indexedScore2.getScore();
                    score5 += location.bottom * indexedScore2.getScore();
                    x2 += leftEye2.getX() * indexedScore2.getScore();
                    y2 += leftEye2.getY() * indexedScore2.getScore();
                    x3 = (rightEye2.getX() * indexedScore2.getScore()) + x3;
                    y3 = (rightEye2.getY() * indexedScore2.getScore()) + y3;
                    x4 = (nose2.getX() * indexedScore2.getScore()) + x4;
                    y4 = (nose2.getY() * indexedScore2.getScore()) + y4;
                    x5 = (mouth2.getX() * indexedScore2.getScore()) + x5;
                    y5 = (mouth2.getY() * indexedScore2.getScore()) + y5;
                    x6 = (leftEar2.getX() * indexedScore2.getScore()) + x6;
                    y6 = (leftEar2.getY() * indexedScore2.getScore()) + y6;
                    x7 = (rightEar2.getX() * indexedScore2.getScore()) + x7;
                    y7 = (rightEar2.getY() * indexedScore2.getScore()) + y7;
                    arrayList3 = arrayList5;
                    detections = detections;
                    detection2 = detection3;
                }
                arrayList = arrayList3;
                detection = detection2;
                float f2 = 128;
                rectF2.left = (score / score2) * f2;
                rectF2.top = (score3 / score2) * f2;
                rectF2.right = (score4 / score2) * f2;
                rectF2.bottom = (score5 / score2) * f2;
                leftEye = new Landmark((x2 / score2) * f2, (y2 / score2) * f2);
                rightEye = new Landmark((x3 / score2) * f2, (y3 / score2) * f2);
                Landmark landmark5 = new Landmark((x4 / score2) * f2, (y4 / score2) * f2);
                Landmark landmark6 = new Landmark((x5 / score2) * f2, (y5 / score2) * f2);
                Landmark landmark7 = new Landmark((x6 / score2) * f2, (y6 / score2) * f2);
                landmark4 = new Landmark((x7 / score2) * f2, f2 * (y7 / score2));
                landmark = landmark5;
                landmark2 = landmark6;
                landmark3 = landmark7;
            }
            Landmark landmark8 = rightEye;
            Landmark landmark9 = leftEye;
            mutableList.clear();
            mutableList.addAll(arrayList2);
            arrayList4.add(new Detection(rectF2, landmark9, landmark8, landmark, landmark2, landmark3, landmark4, detection.getScore()));
            arrayList3 = arrayList;
        }
        return arrayList4;
    }

    public final RectF generateBoundingBoxFromLandmarks(float faceBottom, Landmark leftEye, Landmark rightEye, Landmark nose, Landmark mouth, Landmark leftEar, Landmark rightEar, float heightWidthRatio) {
        Intrinsics.checkNotNullParameter(leftEye, "leftEye");
        Intrinsics.checkNotNullParameter(rightEye, "rightEye");
        Intrinsics.checkNotNullParameter(nose, "nose");
        Intrinsics.checkNotNullParameter(mouth, "mouth");
        Intrinsics.checkNotNullParameter(leftEar, "leftEar");
        Intrinsics.checkNotNullParameter(rightEar, "rightEar");
        Companion companion = INSTANCE;
        float fCalculatePupilDistance$liveness_release = companion.calculatePupilDistance$liveness_release(leftEye, rightEye);
        float fCalculateFaceHeight$liveness_release = companion.calculateFaceHeight$liveness_release(leftEye, rightEye, mouth) * GAMMA;
        float f2 = 2;
        float f3 = (fCalculateFaceHeight$liveness_release + (fCalculatePupilDistance$liveness_release * 2.0f)) / f2;
        float f4 = heightWidthRatio * f3;
        float x2 = (rightEye.getX() + leftEye.getX()) / f2;
        float y2 = (rightEye.getY() + leftEye.getY()) / f2;
        FaceTargetChallenge faceTargetChallenge = this.livenessState.getFaceTargetChallenge();
        if (faceTargetChallenge != null && y2 <= faceTargetChallenge.getTargetCenterY() / f2) {
            x2 = (nose.getX() + x2) / f2;
        }
        float f5 = f3 / f2;
        return new RectF(Math.min(x2 - f5, rightEar.getX()), faceBottom - f4, Math.max(x2 + f5, leftEar.getX()), faceBottom);
    }

    public final List<Detection> getBoundingBoxes(float[][][] outputBoxes, float[][][] outputScores) {
        ArrayList arrayList;
        float[][][] outputBoxes2 = outputBoxes;
        float[][][] outputScores2 = outputScores;
        Intrinsics.checkNotNullParameter(outputBoxes2, "outputBoxes");
        Intrinsics.checkNotNullParameter(outputScores2, "outputScores");
        ArrayList arrayList2 = new ArrayList();
        FaceTargetChallenge faceTargetChallenge = this.livenessState.getFaceTargetChallenge();
        if (faceTargetChallenge == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        char c2 = 0;
        int i2 = 0;
        while (i2 < 896) {
            float fComputeSigmoid = computeSigmoid(outputScores2[c2][i2][c2]);
            if (fComputeSigmoid < faceTargetChallenge.getFaceTargetMatching().getFaceDetectionThreshold()) {
                arrayList = arrayList2;
            } else {
                float[] fArr = outputBoxes2[c2][i2];
                float f2 = fArr[c2];
                float f3 = fArr[1];
                float f4 = fArr[2];
                float f5 = fArr[3];
                float f6 = fArr[4];
                float f7 = fArr[5];
                float f8 = fArr[6];
                float f9 = fArr[7];
                float f10 = fArr[8];
                float f11 = fArr[9];
                float f12 = fArr[10];
                float f13 = fArr[11];
                float f14 = fArr[12];
                float f15 = fArr[13];
                float f16 = fArr[14];
                float f17 = fArr[15];
                float w2 = ((f2 / 128.0f) * this.anchors.get(i2).getW()) + this.anchors.get(i2).getXCenter();
                float h2 = ((f3 / 128.0f) * this.anchors.get(i2).getH()) + this.anchors.get(i2).getYCenter();
                float h3 = ((f5 / 128.0f) * this.anchors.get(i2).getH()) / 2.0f;
                float w3 = ((f4 / 128.0f) * this.anchors.get(i2).getW()) / 2.0f;
                arrayList = arrayList2;
                arrayList.add(new Detection(new RectF(w2 - w3, h2 - h3, w2 + w3, h2 + h3), new Landmark(((f8 / 128.0f) * this.anchors.get(i2).getW()) + this.anchors.get(i2).getXCenter(), ((f9 / 128.0f) * this.anchors.get(i2).getH()) + this.anchors.get(i2).getYCenter()), new Landmark(((f6 / 128.0f) * this.anchors.get(i2).getW()) + this.anchors.get(i2).getXCenter(), ((f7 / 128.0f) * this.anchors.get(i2).getH()) + this.anchors.get(i2).getYCenter()), new Landmark(((f10 / 128.0f) * this.anchors.get(i2).getW()) + this.anchors.get(i2).getXCenter(), ((f11 / 128.0f) * this.anchors.get(i2).getH()) + this.anchors.get(i2).getYCenter()), new Landmark(((f12 / 128.0f) * this.anchors.get(i2).getW()) + this.anchors.get(i2).getXCenter(), ((f13 / 128.0f) * this.anchors.get(i2).getH()) + this.anchors.get(i2).getYCenter()), new Landmark(((f16 / 128.0f) * this.anchors.get(i2).getW()) + this.anchors.get(i2).getXCenter(), ((f17 / 128.0f) * this.anchors.get(i2).getH()) + this.anchors.get(i2).getYCenter()), new Landmark(((f14 / 128.0f) * this.anchors.get(i2).getW()) + this.anchors.get(i2).getXCenter(), ((f15 / 128.0f) * this.anchors.get(i2).getH()) + this.anchors.get(i2).getYCenter()), fComputeSigmoid));
            }
            i2++;
            outputScores2 = outputScores;
            arrayList2 = arrayList;
            faceTargetChallenge = faceTargetChallenge;
            c2 = 0;
            outputBoxes2 = outputBoxes;
        }
        ArrayList arrayList3 = arrayList2;
        FaceTargetChallenge faceTargetChallenge2 = faceTargetChallenge;
        if (arrayList3.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList3.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList4.add(new IndexedScore(i3, arrayList3.get(i3).getScore()));
        }
        List<Detection> listWeightedNonMaxSuppression = weightedNonMaxSuppression(CollectionsKt___CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.amplifyframework.ui.liveness.ml.FaceDetector$getBoundingBoxes$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(Float.valueOf(((FaceDetector.IndexedScore) t2).getScore()), Float.valueOf(((FaceDetector.IndexedScore) t3).getScore()));
            }
        }), arrayList3);
        ArrayList arrayList5 = new ArrayList();
        for (Detection detection : listWeightedNonMaxSuppression) {
            float f18 = 640;
            float f19 = (detection.getLocation().bottom / 128.0f) * f18;
            float f20 = 480;
            float x2 = (detection.getLeftEye().getX() / 128.0f) * f20;
            float y2 = (detection.getLeftEye().getY() / 128.0f) * f18;
            float x3 = (detection.getRightEye().getX() / 128.0f) * f20;
            float y3 = (detection.getRightEye().getY() / 128.0f) * f18;
            float x4 = (detection.getNose().getX() / 128.0f) * f20;
            float y4 = (detection.getNose().getY() / 128.0f) * f18;
            float x5 = (detection.getMouth().getX() / 128.0f) * f20;
            float y5 = (detection.getMouth().getY() / 128.0f) * f18;
            float x6 = (detection.getLeftEar().getX() / 128.0f) * f20;
            float y6 = (detection.getLeftEar().getY() / 128.0f) * f18;
            float x7 = f20 * (detection.getRightEar().getX() / 128.0f);
            float y7 = f18 * (detection.getRightEar().getY() / 128.0f);
            Landmark landmark = new Landmark(x2, y2);
            Landmark landmark2 = new Landmark(x3, y3);
            Landmark landmark3 = new Landmark(x4, y4);
            Landmark landmark4 = new Landmark(x5, y5);
            Landmark landmark5 = new Landmark(x6, y6);
            Landmark landmark6 = new Landmark(x7, y7);
            arrayList5.add(new Detection(generateBoundingBoxFromLandmarks(f19, landmark, landmark2, landmark3, landmark4, landmark5, landmark6, faceTargetChallenge2.getFaceTargetMatching().getTargetHeightWidthRatio()), landmark, landmark2, landmark3, landmark4, landmark5, landmark6, detection.getScore()));
        }
        return arrayList5;
    }
}
