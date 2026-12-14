package org.tensorflow.lite.support.image;

import android.graphics.Bitmap;
import org.tensorflow.lite.DataType;
import org.tensorflow.lite.support.common.internal.SupportPreconditions;
import org.tensorflow.lite.support.tensorbuffer.TensorBuffer;

/* JADX INFO: loaded from: classes21.dex */
public final class BitmapContainer implements ImageContainer {
    public final Bitmap bitmap;

    public BitmapContainer(Bitmap bitmap) {
        SupportPreconditions.checkNotNull(bitmap, "Cannot load null bitmap.");
        SupportPreconditions.checkArgument(bitmap.getConfig().equals(Bitmap.Config.ARGB_8888), "Only supports loading ARGB_8888 bitmaps.");
        this.bitmap = bitmap;
    }

    public static BitmapContainer create(Bitmap bitmap) {
        return new BitmapContainer(bitmap);
    }

    public final Object clone() throws CloneNotSupportedException {
        Bitmap bitmap = this.bitmap;
        return create(bitmap.copy(bitmap.getConfig(), bitmap.isMutable()));
    }

    @Override // org.tensorflow.lite.support.image.ImageContainer
    public final ImageContainer clone() {
        Bitmap bitmap = this.bitmap;
        return create(bitmap.copy(bitmap.getConfig(), bitmap.isMutable()));
    }

    @Override // org.tensorflow.lite.support.image.ImageContainer
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    @Override // org.tensorflow.lite.support.image.ImageContainer
    public final ColorSpaceType getColorSpaceType() {
        return ColorSpaceType.fromBitmapConfig(this.bitmap.getConfig());
    }

    @Override // org.tensorflow.lite.support.image.ImageContainer
    public final TensorBuffer getTensorBuffer(DataType dataType) {
        TensorBuffer tensorBufferCreateDynamic = TensorBuffer.createDynamic(dataType);
        ImageConversions.convertBitmapToTensorBuffer(this.bitmap, tensorBufferCreateDynamic);
        return tensorBufferCreateDynamic;
    }
}
