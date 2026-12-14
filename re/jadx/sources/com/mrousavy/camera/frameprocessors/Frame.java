package com.mrousavy.camera.frameprocessors;

import android.media.Image;
import androidx.camera.core.ImageProxy;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.proguard.annotations.DoNotStrip;
import com.mrousavy.camera.core.FrameInvalidError;
import com.mrousavy.camera.core.HardwareBuffersNotAvailableError;
import com.mrousavy.camera.core.types.Orientation;
import com.mrousavy.camera.core.types.PixelFormat;
import com.mrousavy.camera.core.utils.ImageFormatUtils;

/* JADX INFO: loaded from: classes17.dex */
public final class Frame {
    public final ImageProxy imageProxy;
    public int refCount = 0;

    public Frame(ImageProxy imageProxy) {
        this.imageProxy = imageProxy;
    }

    @DoNotStrip
    private Object getHardwareBufferBoxed() throws HardwareBuffersNotAvailableError, FrameInvalidError {
        assertIsValid();
        assertIsValid();
        Image image = this.imageProxy.getImage();
        if (image != null) {
            return image.getHardwareBuffer();
        }
        throw new FrameInvalidError();
    }

    public final void assertIsValid() throws FrameInvalidError {
        ImageProxy imageProxy = this.imageProxy;
        synchronized (this) {
            if (this.refCount > 0) {
                try {
                    imageProxy.getFormat();
                    return;
                } catch (IllegalStateException unused) {
                }
            }
            throw new FrameInvalidError();
        }
    }

    @DoNotStrip
    public synchronized void decrementRefCount() {
        int i2 = this.refCount - 1;
        this.refCount = i2;
        if (i2 <= 0) {
            this.imageProxy.close();
        }
    }

    @DoNotStrip
    public int getBytesPerRow() throws FrameInvalidError {
        assertIsValid();
        return this.imageProxy.getPlanes()[0].getRowStride();
    }

    @DoNotStrip
    public int getHeight() throws FrameInvalidError {
        assertIsValid();
        return this.imageProxy.getHeight();
    }

    @DoNotStrip
    public boolean getIsMirrored() throws FrameInvalidError {
        assertIsValid();
        float[] fArr = new float[9];
        this.imageProxy.getImageInfo().getSensorToBufferTransformMatrix().getValues(fArr);
        return fArr[0] < 0.0f;
    }

    @DoNotStrip
    public boolean getIsValid() {
        ImageProxy imageProxy = this.imageProxy;
        synchronized (this) {
            if (this.refCount <= 0) {
                return false;
            }
            try {
                imageProxy.getFormat();
                return true;
            } catch (IllegalStateException unused) {
                return false;
            }
        }
    }

    @DoNotStrip
    public Orientation getOrientation() throws FrameInvalidError {
        assertIsValid();
        int rotationDegrees = this.imageProxy.getImageInfo().getRotationDegrees();
        Orientation.INSTANCE.getClass();
        return Orientation.Companion.fromRotationDegrees(rotationDegrees).reversed();
    }

    @DoNotStrip
    public PixelFormat getPixelFormat() throws FrameInvalidError {
        String strM;
        assertIsValid();
        PixelFormat.Companion companion = PixelFormat.INSTANCE;
        int format = this.imageProxy.getFormat();
        companion.getClass();
        if (format == 1) {
            return PixelFormat.RGB;
        }
        if (format == 35) {
            return PixelFormat.YUV;
        }
        ImageFormatUtils.INSTANCE.getClass();
        if (format == 3) {
            strM = "RGB_888";
        } else if (format == 4) {
            strM = "RGB_565";
        } else if (format == 16) {
            strM = "NV16";
        } else if (format == 17) {
            strM = "NV21";
        } else if (format == 20) {
            strM = "YUY2";
        } else if (format == 54) {
            strM = "YCBCR_P010";
        } else if (format == 256) {
            strM = "JPEG";
        } else if (format == 538982489) {
            strM = "Y8";
        } else if (format == 842094169) {
            strM = "YV12";
        } else if (format == 34) {
            strM = "PRIVATE";
        } else if (format != 35) {
            switch (format) {
                case 39:
                    strM = "YUV_422_888";
                    break;
                case 40:
                    strM = "YUV_444_888";
                    break;
                case 41:
                    strM = "FLEX_RGB_888";
                    break;
                case 42:
                    strM = "FLEX_RGBA_8888";
                    break;
                default:
                    strM = Transition$$ExternalSyntheticLambda2.m(format, "UNKNOWN (", CrashDetailKeys.CLOSED_PARENTHESIS);
                    break;
            }
        } else {
            strM = "YUV_420_888";
        }
        MotionLayout$$ExternalSyntheticOutline0.m("Unknown PixelFormat! ", strM, "PixelFormat");
        return PixelFormat.UNKNOWN;
    }

    @DoNotStrip
    public int getPlanesCount() throws FrameInvalidError {
        assertIsValid();
        return this.imageProxy.getPlanes().length;
    }

    @DoNotStrip
    public long getTimestamp() throws FrameInvalidError {
        assertIsValid();
        return this.imageProxy.getImageInfo().getTimestamp();
    }

    @DoNotStrip
    public int getWidth() throws FrameInvalidError {
        assertIsValid();
        return this.imageProxy.getWidth();
    }

    @DoNotStrip
    public synchronized void incrementRefCount() {
        this.refCount++;
    }
}
