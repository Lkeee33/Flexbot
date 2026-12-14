package org.tensorflow.lite.support.image.ops;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import org.tensorflow.lite.support.common.internal.SupportPreconditions;
import org.tensorflow.lite.support.image.BitmapContainer;
import org.tensorflow.lite.support.image.ColorSpaceType;
import org.tensorflow.lite.support.image.ImageContainer;
import org.tensorflow.lite.support.image.ImageOperator;
import org.tensorflow.lite.support.image.TensorImage;

/* JADX INFO: loaded from: classes21.dex */
public class Rot90Op implements ImageOperator {
    public final int numRotation;

    public Rot90Op() {
        this(1);
    }

    public Rot90Op(int i2) {
        this.numRotation = i2 % 4;
    }

    private static PointF transformImpl(PointF pointF, int i2, int i3, int i4) {
        if (i4 == 0) {
            return pointF;
        }
        if (i4 == 1) {
            return new PointF(pointF.y, i3 - pointF.x);
        }
        return i4 == 2 ? new PointF(i3 - pointF.x, i2 - pointF.y) : new PointF(i2 - pointF.y, pointF.x);
    }

    @Override // org.tensorflow.lite.support.common.Operator
    public final TensorImage apply(TensorImage tensorImage) {
        TensorImage tensorImage2 = tensorImage;
        SupportPreconditions.checkArgument(tensorImage2.getColorSpaceType() == ColorSpaceType.RGB, "Only RGB images are supported in Rot90Op, but not " + tensorImage2.getColorSpaceType().name());
        ImageContainer imageContainer = tensorImage2.container;
        if (imageContainer == null) {
            throw new IllegalStateException("No image has been loaded yet.");
        }
        Bitmap bitmap = imageContainer.getBitmap();
        int i2 = this.numRotation;
        if (i2 != 0) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Matrix matrix = new Matrix();
            matrix.postTranslate(width * 0.5f, height * 0.5f);
            matrix.postRotate(i2 * (-90));
            int i3 = i2 % 2;
            matrix.postTranslate((i3 == 0 ? width : height) * 0.5f, (i3 == 0 ? height : width) * 0.5f);
            tensorImage2.container = BitmapContainer.create(Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false));
        }
        return tensorImage2;
    }
}
