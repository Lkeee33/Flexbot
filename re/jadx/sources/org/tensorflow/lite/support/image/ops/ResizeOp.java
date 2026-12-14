package org.tensorflow.lite.support.image.ops;

import android.graphics.Bitmap;
import org.tensorflow.lite.support.common.internal.SupportPreconditions;
import org.tensorflow.lite.support.image.BitmapContainer;
import org.tensorflow.lite.support.image.ColorSpaceType;
import org.tensorflow.lite.support.image.ImageContainer;
import org.tensorflow.lite.support.image.ImageOperator;
import org.tensorflow.lite.support.image.TensorImage;

/* JADX INFO: loaded from: classes21.dex */
public final class ResizeOp implements ImageOperator {
    public final int targetHeight;
    public final int targetWidth;
    public final boolean useBilinear;

    public enum ResizeMethod {
        BILINEAR,
        NEAREST_NEIGHBOR
    }

    public ResizeOp(int i2, int i3, ResizeMethod resizeMethod) {
        this.targetHeight = i2;
        this.targetWidth = i3;
        this.useBilinear = resizeMethod == ResizeMethod.BILINEAR;
    }

    @Override // org.tensorflow.lite.support.common.Operator
    public final TensorImage apply(TensorImage tensorImage) {
        TensorImage tensorImage2 = tensorImage;
        SupportPreconditions.checkArgument(tensorImage2.getColorSpaceType() == ColorSpaceType.RGB, "Only RGB images are supported in ResizeOp, but not " + tensorImage2.getColorSpaceType().name());
        ImageContainer imageContainer = tensorImage2.container;
        if (imageContainer == null) {
            throw new IllegalStateException("No image has been loaded yet.");
        }
        tensorImage2.container = BitmapContainer.create(Bitmap.createScaledBitmap(imageContainer.getBitmap(), this.targetWidth, this.targetHeight, this.useBilinear));
        return tensorImage2;
    }
}
