package com.microblink.core.image;

import android.graphics.Rect;
import android.media.Image;
import android.util.Log;
import android.util.Size;
import androidx.camera.core.ImageProxy;
import com.microblink.core.NativeLibraryLoader;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public interface InputImage extends AutoCloseable {
    public static final Companion Companion = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J@\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000bH\u0082 ¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/microblink/core/image/InputImage$Bitmap;", "Lcom/microblink/core/image/InputImage;", "Landroid/graphics/Bitmap;", "bitmap", "", "orientationCode", "", "roiX", "roiY", "roiW", "roiH", "", "nativeInit", "(Landroid/graphics/Bitmap;IFFFF)J", "nativeImage", "", "nativeTerminate", "(J)V", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Bitmap implements InputImage {
        public long nativeContext;

        public Bitmap(android.graphics.Bitmap bitmap, ImageRotation imageRotation, Rect cropRect) {
            Size size = new Size(bitmap.getWidth(), bitmap.getHeight());
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(imageRotation, "imageRotation");
            Intrinsics.checkNotNullParameter(cropRect, "cropRect");
            Intrinsics.checkNotNullParameter(size, "size");
            NativeLibraryLoader.INSTANCE.getClass();
            NativeLibraryLoader.ensureNativeLibraryLoaded();
            if (bitmap.getConfig() != android.graphics.Bitmap.Config.ARGB_8888) {
                throw new IllegalArgumentException("Bitmap must be in ARGB_8888 config!");
            }
            this.nativeContext = nativeInit(bitmap, NativeImageScreenOrientationKt.toNativeImageOrientation(imageRotation).ordinal(), cropRect.left / bitmap.getWidth(), cropRect.top / bitmap.getHeight(), (cropRect.right - cropRect.left) / bitmap.getWidth(), (cropRect.bottom - cropRect.top) / bitmap.getHeight());
        }

        private final native long nativeInit(android.graphics.Bitmap bitmap, int orientationCode, float roiX, float roiY, float roiW, float roiH);

        private final native void nativeTerminate(long nativeImage);

        @Override // java.lang.AutoCloseable
        public final void close() {
            long j2 = this.nativeContext;
            if (j2 != 0) {
                nativeTerminate(j2);
                this.nativeContext = 0L;
            }
        }

        public final void finalize() {
            close();
        }

        @Override // com.microblink.core.image.InputImage
        /* JADX INFO: renamed from: getNativeInputImage, reason: from getter */
        public final long getNativeContext() {
            return this.nativeContext;
        }
    }

    public static final class Camera2 extends Camera2Like {
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\u0007\u0010\bJ\u0090\u0001\u0010\u001c\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tH\u0084 ¢\u0006\u0004\b\u001c\u0010\u001d\u0082\u0001\u0002\u001e\u001f¨\u0006 "}, d2 = {"Lcom/microblink/core/image/InputImage$Camera2Like;", "Lcom/microblink/core/image/InputImage;", "<init>", "()V", "", "ctx", "", "nativeTerminate", "(J)V", "", "width", "height", "imageOrientation", "", "roiX", "roiY", "roiWidth", "roiHeight", "Ljava/nio/ByteBuffer;", "yBuffer", "yBufferRowStride", "yBufferPixelStride", "uBuffer", "uBufferRowStride", "uBufferPixelStride", "vBuffer", "vBufferRowStride", "vBufferPixelStride", "nativeInit", "(IIIFFFFLjava/nio/ByteBuffer;IILjava/nio/ByteBuffer;IILjava/nio/ByteBuffer;II)J", "Lcom/microblink/core/image/InputImage$Camera2;", "Lcom/microblink/core/image/InputImage$CameraX;", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static abstract class Camera2Like implements InputImage {
        public long nativeContext;

        private Camera2Like() {
            NativeLibraryLoader.INSTANCE.getClass();
            NativeLibraryLoader.ensureNativeLibraryLoaded();
        }

        public /* synthetic */ Camera2Like(int i2) {
            this();
        }

        private final native void nativeTerminate(long ctx);

        @Override // java.lang.AutoCloseable
        public final void close() {
            long j2 = this.nativeContext;
            if (j2 != 0) {
                nativeTerminate(j2);
                this.nativeContext = 0L;
            }
        }

        public final void finalize() {
            close();
        }

        @Override // com.microblink.core.image.InputImage
        /* JADX INFO: renamed from: getNativeInputImage, reason: from getter */
        public final long getNativeContext() {
            return this.nativeContext;
        }

        public final native long nativeInit(int width, int height, int imageOrientation, float roiX, float roiY, float roiWidth, float roiHeight, ByteBuffer yBuffer, int yBufferRowStride, int yBufferPixelStride, ByteBuffer uBuffer, int uBufferRowStride, int uBufferPixelStride, ByteBuffer vBuffer, int vBufferRowStride, int vBufferPixelStride);
    }

    public static final class CameraX extends Camera2Like {
        public final ImageProxy image;

        public CameraX(ImageProxy image, ImageRotation imageRotation, Rect cropRect) {
            Size size = new Size(image.getWidth(), image.getHeight());
            Intrinsics.checkNotNullParameter(image, "image");
            Intrinsics.checkNotNullParameter(imageRotation, "imageRotation");
            Intrinsics.checkNotNullParameter(cropRect, "cropRect");
            Intrinsics.checkNotNullParameter(size, "size");
            super(0);
            this.image = image;
            NativeLibraryLoader.INSTANCE.getClass();
            NativeLibraryLoader.ensureNativeLibraryLoaded();
            if (image.getFormat() != 35) {
                throw new RuntimeException("Only YUV_420_888 media format is supported");
            }
            int width = image.getWidth();
            int height = image.getHeight();
            int iOrdinal = NativeImageScreenOrientationKt.toNativeImageOrientation(imageRotation).ordinal();
            float width2 = cropRect.left / image.getWidth();
            float height2 = cropRect.top / image.getHeight();
            float width3 = (cropRect.right - cropRect.left) / image.getWidth();
            float height3 = (cropRect.bottom - cropRect.top) / image.getHeight();
            ByteBuffer buffer = image.getPlanes()[0].getBuffer();
            Intrinsics.checkNotNullExpressionValue(buffer, "getBuffer(...)");
            int rowStride = image.getPlanes()[0].getRowStride();
            int pixelStride = image.getPlanes()[0].getPixelStride();
            ByteBuffer buffer2 = image.getPlanes()[1].getBuffer();
            Intrinsics.checkNotNullExpressionValue(buffer2, "getBuffer(...)");
            int rowStride2 = image.getPlanes()[1].getRowStride();
            int pixelStride2 = image.getPlanes()[1].getPixelStride();
            ByteBuffer buffer3 = image.getPlanes()[2].getBuffer();
            Intrinsics.checkNotNullExpressionValue(buffer3, "getBuffer(...)");
            this.nativeContext = nativeInit(width, height, iOrdinal, width2, height2, width3, height3, buffer, rowStride, pixelStride, buffer2, rowStride2, pixelStride2, buffer3, image.getPlanes()[2].getRowStride(), image.getPlanes()[2].getPixelStride());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/microblink/core/image/InputImage$Companion;", "", "<init>", "()V", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public static InputImage createFromAndroidMediaImage$default(Companion companion, Image image, ImageRotation imageRotation, Rect rect, int i2, Object obj) {
            ImageRotation imageRotation2 = (i2 & 2) != 0 ? ImageRotation.Rotation0 : imageRotation;
            int i3 = 0;
            Rect cropRect = (i2 & 4) != 0 ? new Rect(0, 0, image.getWidth(), image.getHeight()) : rect;
            companion.getClass();
            Intrinsics.checkNotNullParameter(image, "input");
            Intrinsics.checkNotNullParameter(imageRotation2, "rotation");
            Intrinsics.checkNotNullParameter(cropRect, "cropRect");
            Size size = new Size(image.getWidth(), image.getHeight());
            Intrinsics.checkNotNullParameter(image, "image");
            Intrinsics.checkNotNullParameter(imageRotation2, "imageRotation");
            Intrinsics.checkNotNullParameter(cropRect, "cropRect");
            Intrinsics.checkNotNullParameter(size, "size");
            Camera2 camera2 = new Camera2(i3);
            NativeLibraryLoader.INSTANCE.getClass();
            NativeLibraryLoader.ensureNativeLibraryLoaded();
            if (image.getFormat() != 35) {
                throw new RuntimeException("Only YUV_420_888 media format is supported");
            }
            int width = image.getWidth();
            int height = image.getHeight();
            int iOrdinal = NativeImageScreenOrientationKt.toNativeImageOrientation(imageRotation2).ordinal();
            float width2 = cropRect.left / image.getWidth();
            float height2 = cropRect.top / image.getHeight();
            float width3 = (cropRect.right - cropRect.left) / image.getWidth();
            float height3 = (cropRect.bottom - cropRect.top) / image.getHeight();
            ByteBuffer buffer = image.getPlanes()[0].getBuffer();
            Intrinsics.checkNotNullExpressionValue(buffer, "getBuffer(...)");
            int rowStride = image.getPlanes()[0].getRowStride();
            int pixelStride = image.getPlanes()[0].getPixelStride();
            ByteBuffer buffer2 = image.getPlanes()[1].getBuffer();
            Intrinsics.checkNotNullExpressionValue(buffer2, "getBuffer(...)");
            int rowStride2 = image.getPlanes()[1].getRowStride();
            int pixelStride2 = image.getPlanes()[1].getPixelStride();
            ByteBuffer buffer3 = image.getPlanes()[2].getBuffer();
            Intrinsics.checkNotNullExpressionValue(buffer3, "getBuffer(...)");
            camera2.nativeContext = camera2.nativeInit(width, height, iOrdinal, width2, height2, width3, height3, buffer, rowStride, pixelStride, buffer2, rowStride2, pixelStride2, buffer3, image.getPlanes()[2].getRowStride(), image.getPlanes()[2].getPixelStride());
            return camera2;
        }

        public static InputImage createFromBitmap$default(Companion companion, android.graphics.Bitmap input, ImageRotation rotation, Rect cropRect, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                rotation = ImageRotation.Rotation0;
            }
            if ((i2 & 4) != 0) {
                cropRect = new Rect(0, 0, input.getWidth(), input.getHeight());
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(rotation, "rotation");
            Intrinsics.checkNotNullParameter(cropRect, "cropRect");
            return new Bitmap(input, rotation, cropRect);
        }

        public static InputImage createFromCameraXImageProxy$default(Companion companion, ImageProxy image, ImageRotation rotation, Rect cropRect, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                ImageRotation.Companion companion2 = ImageRotation.INSTANCE;
                int rotationDegrees = image.getImageInfo().getRotationDegrees();
                companion2.getClass();
                if (rotationDegrees == 0) {
                    rotation = ImageRotation.Rotation0;
                } else if (rotationDegrees == 90) {
                    rotation = ImageRotation.Rotation90;
                } else if (rotationDegrees == 180) {
                    rotation = ImageRotation.Rotation180;
                } else if (rotationDegrees != 270) {
                    Log.e("ImageRotation", "Rotation degrees " + rotationDegrees + " is not supported, fallback to 90.");
                    rotation = ImageRotation.Rotation90;
                } else {
                    rotation = ImageRotation.Rotation270;
                }
            }
            if ((i2 & 4) != 0) {
                cropRect = image.getCropRect();
                Intrinsics.checkNotNullExpressionValue(cropRect, "getCropRect(...)");
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(image, "image");
            Intrinsics.checkNotNullParameter(rotation, "rotation");
            Intrinsics.checkNotNullParameter(cropRect, "cropRect");
            return new CameraX(image, rotation, cropRect);
        }
    }

    /* JADX INFO: renamed from: getNativeInputImage */
    long getNativeContext();
}
