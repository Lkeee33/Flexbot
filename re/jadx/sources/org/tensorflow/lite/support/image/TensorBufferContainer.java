package org.tensorflow.lite.support.image;

import android.graphics.Bitmap;
import android.util.Log;
import org.tensorflow.lite.DataType;
import org.tensorflow.lite.support.common.internal.SupportPreconditions;
import org.tensorflow.lite.support.tensorbuffer.TensorBuffer;

/* JADX INFO: loaded from: classes21.dex */
public final class TensorBufferContainer implements ImageContainer {
    private static final String TAG = "TensorBufferContainer";
    public final TensorBuffer buffer;
    public final ColorSpaceType colorSpaceType;
    public final int height;
    public final int width;

    public TensorBufferContainer(TensorBuffer tensorBuffer, ColorSpaceType colorSpaceType, int i2, int i3) {
        SupportPreconditions.checkArgument(colorSpaceType != ColorSpaceType.YUV_420_888, "The actual encoding format of YUV420 is required. Choose a ColorSpaceType from: NV12, NV21, YV12, YV21. Use YUV_420_888 only when loading an android.media.Image.");
        tensorBuffer.assertShapeIsCorrect();
        colorSpaceType.assertNumElements(tensorBuffer.flatSize, i2, i3);
        this.buffer = tensorBuffer;
        this.colorSpaceType = colorSpaceType;
        this.height = i2;
        this.width = i3;
    }

    public static TensorBufferContainer create(TensorBuffer tensorBuffer, ColorSpaceType colorSpaceType) {
        SupportPreconditions.checkArgument(colorSpaceType == ColorSpaceType.RGB || colorSpaceType == ColorSpaceType.GRAYSCALE, "Only ColorSpaceType.RGB and ColorSpaceType.GRAYSCALE are supported. Use `create(TensorBuffer, ImageProperties)` for other color space types.");
        return new TensorBufferContainer(tensorBuffer, colorSpaceType, colorSpaceType.getHeight(tensorBuffer.getShape()), colorSpaceType.getWidth(tensorBuffer.getShape()));
    }

    public static TensorBufferContainer create(TensorBuffer tensorBuffer, ImageProperties imageProperties) {
        return new TensorBufferContainer(tensorBuffer, imageProperties.getColorSpaceType(), imageProperties.getHeight(), imageProperties.getWidth());
    }

    @Override // org.tensorflow.lite.support.image.ImageContainer
    public final TensorBufferContainer clone() {
        TensorBuffer tensorBuffer = this.buffer;
        TensorBuffer tensorBufferCreateFrom = TensorBuffer.createFrom(tensorBuffer, tensorBuffer.getDataType());
        tensorBuffer.assertShapeIsCorrect();
        int i2 = tensorBuffer.flatSize;
        ColorSpaceType colorSpaceType = this.colorSpaceType;
        int i3 = this.height;
        int i4 = this.width;
        colorSpaceType.assertNumElements(i2, i3, i4);
        tensorBuffer.assertShapeIsCorrect();
        colorSpaceType.assertNumElements(tensorBuffer.flatSize, i3, i4);
        return new TensorBufferContainer(tensorBufferCreateFrom, colorSpaceType, i3, i4);
    }

    @Override // org.tensorflow.lite.support.image.ImageContainer
    public final Bitmap getBitmap() {
        TensorBuffer tensorBuffer = this.buffer;
        if (tensorBuffer.getDataType() != DataType.UINT8) {
            Log.w(TAG, "<Warning> TensorBufferContainer is holding a non-uint8 image. The conversion to Bitmap will cause numeric casting and clamping on the data value.");
        }
        return this.colorSpaceType.convertTensorBufferToBitmap(tensorBuffer);
    }

    @Override // org.tensorflow.lite.support.image.ImageContainer
    public final ColorSpaceType getColorSpaceType() {
        return this.colorSpaceType;
    }

    @Override // org.tensorflow.lite.support.image.ImageContainer
    public final TensorBuffer getTensorBuffer(DataType dataType) {
        TensorBuffer tensorBuffer = this.buffer;
        return tensorBuffer.getDataType() == dataType ? tensorBuffer : TensorBuffer.createFrom(tensorBuffer, dataType);
    }
}
