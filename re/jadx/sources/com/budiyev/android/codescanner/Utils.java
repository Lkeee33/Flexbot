package com.budiyev.android.codescanner;

import android.content.Context;
import android.graphics.Matrix;
import android.hardware.Camera;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.LuminanceSource;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.common.HybridBinarizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes26.dex */
public final class Utils {
    private static final float DISTORTION_STEP = 0.1f;
    private static final float MAX_DISTORTION = 3.0f;
    private static final int MAX_FPS = 30000;
    private static final float MIN_DISTORTION = 0.3f;
    private static final int MIN_FPS = 10000;
    private static final int MIN_PREVIEW_PIXELS = 589824;

    public static final class CameraSizeComparator implements Comparator<Camera.Size> {
        private CameraSizeComparator() {
        }

        public /* synthetic */ CameraSizeComparator(int i2) {
            this();
        }

        @Override // java.util.Comparator
        public final int compare(@NonNull Camera.Size size, @NonNull Camera.Size size2) {
            Camera.Size size3 = size;
            Camera.Size size4 = size2;
            return Integer.compare(size4.height * size4.width, size3.height * size3.width);
        }
    }

    public static final class FpsRangeComparator implements Comparator<int[]> {
        private FpsRangeComparator() {
        }

        public /* synthetic */ FpsRangeComparator(int i2) {
            this();
        }

        @Override // java.util.Comparator
        public final int compare(int[] iArr, int[] iArr2) {
            int[] iArr3 = iArr;
            int[] iArr4 = iArr2;
            int iCompare = Integer.compare(iArr4[1], iArr3[1]);
            return iCompare == 0 ? Integer.compare(iArr4[0], iArr3[0]) : iCompare;
        }
    }

    public static final class SuppressErrorCallback implements ErrorCallback {
    }

    private Utils() {
    }

    public static void configureDefaultFocusArea(@NonNull Camera.Parameters parameters, @NonNull DecoderWrapper decoderWrapper, @NonNull Rect rect) {
        Point point = decoderWrapper.mImageSize;
        configureDefaultFocusArea(parameters, rect, decoderWrapper.mPreviewSize, decoderWrapper.mViewSize, point.mX, point.mY, decoderWrapper.mDisplayOrientation);
    }

    public static void configureDefaultFocusArea(@NonNull Camera.Parameters parameters, @NonNull Rect rect, @NonNull Point point, @NonNull Point point2, int i2, int i3, int i4) {
        boolean zIsPortrait = isPortrait(i4);
        int i5 = zIsPortrait ? i3 : i2;
        if (!zIsPortrait) {
            i2 = i3;
        }
        configureFocusArea(parameters, getImageFrameRect(i5, i2, rect, point, point2), i5, i2, i4);
    }

    public static void configureFocusArea(@NonNull Camera.Parameters parameters, @NonNull Rect rect, int i2, int i3, int i4) {
        ArrayList arrayList = new ArrayList(1);
        rect.getClass();
        Matrix matrix = new Matrix();
        float[] fArr = {rect.mLeft, rect.mTop, rect.mRight, rect.mBottom};
        matrix.postRotate(-i4, i2 / 2.0f, i3 / 2.0f);
        matrix.mapPoints(fArr);
        int i5 = (int) fArr[0];
        int i6 = (int) fArr[1];
        int i7 = (int) fArr[2];
        int i8 = (int) fArr[3];
        if (i5 > i7) {
            i7 = i5;
            i5 = i7;
        }
        if (i6 > i8) {
            i8 = i6;
            i6 = i8;
        }
        Rect rect2 = new Rect(i5, i6, i7, i8);
        if (i5 < 0 || i6 < 0 || i7 > i2 || i8 > i3) {
            rect2 = new Rect(Math.max(i5, 0), Math.max(i6, 0), Math.min(i7, i2), Math.min(i8, i3));
        }
        arrayList.add(new Camera.Area(new android.graphics.Rect(mapCoordinate(rect2.mLeft, i2), mapCoordinate(rect2.mTop, i3), mapCoordinate(rect2.mRight, i2), mapCoordinate(rect2.mBottom, i3)), 1000));
        if (parameters.getMaxNumFocusAreas() > 0) {
            parameters.setFocusAreas(arrayList);
        }
        if (parameters.getMaxNumMeteringAreas() > 0) {
            parameters.setMeteringAreas(arrayList);
        }
    }

    public static void configureFocusModeForTouch(@NonNull Camera.Parameters parameters) {
        List<String> supportedFocusModes;
        if ("auto".equals(parameters.getFocusMode()) || (supportedFocusModes = parameters.getSupportedFocusModes()) == null || !supportedFocusModes.contains("auto")) {
            return;
        }
        parameters.setFocusMode("auto");
    }

    public static void configureFpsRange(@NonNull Camera.Parameters parameters) {
        int i2;
        List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
        if (supportedPreviewFpsRange == null || supportedPreviewFpsRange.isEmpty()) {
            return;
        }
        Collections.sort(supportedPreviewFpsRange, new FpsRangeComparator(0));
        for (int[] iArr : supportedPreviewFpsRange) {
            int i3 = iArr[0];
            if (i3 >= 10000 && (i2 = iArr[1]) <= 30000) {
                parameters.setPreviewFpsRange(i3, i2);
                return;
            }
        }
    }

    public static void configureSceneMode(@NonNull Camera.Parameters parameters) {
        List<String> supportedSceneModes;
        if (OptionalModuleUtils.BARCODE.equals(parameters.getSceneMode()) || (supportedSceneModes = parameters.getSupportedSceneModes()) == null || !supportedSceneModes.contains(OptionalModuleUtils.BARCODE)) {
            return;
        }
        parameters.setSceneMode(OptionalModuleUtils.BARCODE);
    }

    public static void configureVideoStabilization(@NonNull Camera.Parameters parameters) {
        if (!parameters.isVideoStabilizationSupported() || parameters.getVideoStabilization()) {
            return;
        }
        parameters.setVideoStabilization(true);
    }

    @Nullable
    public static Result decodeLuminanceSource(@NonNull MultiFormatReader multiFormatReader, @NonNull LuminanceSource luminanceSource) throws ReaderException {
        try {
            BinaryBitmap binaryBitmap = new BinaryBitmap(new HybridBinarizer(luminanceSource));
            if (multiFormatReader.readers == null) {
                multiFormatReader.setHints(null);
            }
            return multiFormatReader.decodeInternal(binaryBitmap);
        } catch (NotFoundException unused) {
            BinaryBitmap binaryBitmap2 = new BinaryBitmap(new HybridBinarizer(luminanceSource.invert()));
            if (multiFormatReader.readers == null) {
                multiFormatReader.setHints(null);
            }
            return multiFormatReader.decodeInternal(binaryBitmap2);
        } finally {
            multiFormatReader.reset();
        }
    }

    public static void disableAutoFocus(@NonNull Camera.Parameters parameters) {
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        if (supportedFocusModes == null || supportedFocusModes.isEmpty()) {
            return;
        }
        String focusMode = parameters.getFocusMode();
        if (supportedFocusModes.contains("fixed")) {
            if ("fixed".equals(focusMode)) {
                return;
            }
            parameters.setFocusMode("fixed");
        } else {
            if (!supportedFocusModes.contains("auto") || "auto".equals(focusMode)) {
                return;
            }
            parameters.setFocusMode("auto");
        }
    }

    @NonNull
    public static Point findSuitableImageSize(@NonNull Camera.Parameters parameters, int i2, int i3) {
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        if (supportedPreviewSizes != null && !supportedPreviewSizes.isEmpty()) {
            Collections.sort(supportedPreviewSizes, new CameraSizeComparator(0));
            float f2 = i2 / i3;
            for (float f3 = 0.3f; f3 <= 3.0f; f3 += 0.1f) {
                for (Camera.Size size : supportedPreviewSizes) {
                    int i4 = size.width;
                    int i5 = size.height;
                    if (i4 * i5 >= 589824 && Math.abs(f2 - (i4 / i5)) <= f3) {
                        return new Point(i4, i5);
                    }
                }
            }
        }
        Camera.Size previewSize = parameters.getPreviewSize();
        if (previewSize != null) {
            return new Point(previewSize.width, previewSize.height);
        }
        throw new CodeScannerException("Unable to configure camera preview size");
    }

    public static int getDisplayOrientation(@NonNull Context context, @NonNull Camera.CameraInfo cameraInfo) {
        int i2;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            throw new CodeScannerException("Unable to access window manager");
        }
        int rotation = windowManager.getDefaultDisplay().getRotation();
        if (rotation == 0) {
            i2 = 0;
        } else if (rotation == 1) {
            i2 = 90;
        } else if (rotation == 2) {
            i2 = 180;
        } else if (rotation == 3) {
            i2 = 270;
        } else {
            if (rotation % 90 != 0) {
                throw new CodeScannerException("Invalid display rotation");
            }
            i2 = (rotation + 360) % 360;
        }
        return (((cameraInfo.facing != 1 ? 360 : 180) + cameraInfo.orientation) - i2) % 360;
    }

    @NonNull
    public static Rect getImageFrameRect(int i2, int i3, @NonNull Rect rect, @NonNull Point point, @NonNull Point point2) {
        int i4 = point.mX;
        int i5 = point.mY;
        int i6 = (i4 - point2.mX) / 2;
        int i7 = (i5 - point2.mY) / 2;
        float f2 = i2 / i4;
        float f3 = i3 / i5;
        return new Rect(Math.max(Math.round((rect.mLeft + i6) * f2), 0), Math.max(Math.round((rect.mTop + i7) * f3), 0), Math.min(Math.round((rect.mRight + i6) * f2), i2), Math.min(Math.round((rect.mBottom + i7) * f3), i3));
    }

    @NonNull
    public static Point getPreviewSize(int i2, int i3, int i4, int i5) {
        if (i2 == i4 && i3 == i5) {
            return new Point(i4, i5);
        }
        int i6 = (i2 * i5) / i3;
        return i6 < i4 ? new Point(i4, (i3 * i4) / i2) : new Point(i6, i5);
    }

    public static boolean isPortrait(int i2) {
        return i2 == 90 || i2 == 270;
    }

    private static int mapCoordinate(int i2, int i3) {
        return ((i2 * 2000) / i3) - 1000;
    }

    @NonNull
    public static byte[] rotateYuv(@NonNull byte[] bArr, int i2, int i3, int i4) {
        if (i4 == 0 || i4 == 360) {
            return bArr;
        }
        if (i4 % 90 != 0 || i4 < 0 || i4 > 270) {
            throw new IllegalArgumentException("Invalid rotation (valid: 0, 90, 180, 270)");
        }
        byte[] bArr2 = new byte[bArr.length];
        int i5 = i2 * i3;
        boolean z2 = i4 % 180 != 0;
        boolean z3 = i4 % 270 != 0;
        boolean z4 = i4 >= 180;
        for (int i6 = 0; i6 < i3; i6++) {
            for (int i7 = 0; i7 < i2; i7++) {
                int i8 = (i6 * i2) + i7;
                int i9 = ((i6 >> 1) * i2) + i5 + (i7 & (-2));
                int i10 = i9 + 1;
                int i11 = z2 ? i3 : i2;
                int i12 = z2 ? i2 : i3;
                int i13 = z2 ? i6 : i7;
                int i14 = z2 ? i7 : i6;
                if (z3) {
                    i13 = (i11 - i13) - 1;
                }
                if (z4) {
                    i14 = (i12 - i14) - 1;
                }
                int i15 = (i14 * i11) + i13;
                int i16 = ((i14 >> 1) * i11) + i5 + (i13 & (-2));
                bArr2[i15] = (byte) (bArr[i8] & 255);
                bArr2[i16] = (byte) (bArr[i9] & 255);
                bArr2[i16 + 1] = (byte) (bArr[i10] & 255);
            }
        }
        return bArr2;
    }

    public static void setAutoFocusMode(@NonNull Camera.Parameters parameters, AutoFocusMode autoFocusMode) {
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        if (supportedFocusModes == null || supportedFocusModes.isEmpty()) {
            return;
        }
        if (autoFocusMode == AutoFocusMode.CONTINUOUS) {
            if ("continuous-picture".equals(parameters.getFocusMode())) {
                return;
            }
            if (supportedFocusModes.contains("continuous-picture")) {
                parameters.setFocusMode("continuous-picture");
                return;
            }
        }
        if (!"auto".equals(parameters.getFocusMode()) && supportedFocusModes.contains("auto")) {
            parameters.setFocusMode("auto");
        }
    }

    public static void setFlashMode(@NonNull Camera.Parameters parameters, @NonNull String str) {
        List<String> supportedFlashModes;
        if (str.equals(parameters.getFlashMode()) || (supportedFlashModes = parameters.getSupportedFlashModes()) == null || !supportedFlashModes.contains(str)) {
            return;
        }
        parameters.setFlashMode(str);
    }

    public static void setZoom(@NonNull Camera.Parameters parameters, int i2) {
        if (!parameters.isZoomSupported() || parameters.getZoom() == i2) {
            return;
        }
        int maxZoom = parameters.getMaxZoom();
        if (i2 <= maxZoom) {
            parameters.setZoom(i2);
        } else {
            parameters.setZoom(maxZoom);
        }
    }
}
