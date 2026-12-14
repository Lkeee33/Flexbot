package org.tensorflow.lite.support.image;

import android.graphics.Bitmap;
import org.tensorflow.lite.DataType;
import org.tensorflow.lite.support.tensorbuffer.TensorBuffer;

/* JADX INFO: loaded from: classes21.dex */
public interface ImageContainer {
    /* JADX INFO: renamed from: clone */
    ImageContainer mo23265clone();

    Bitmap getBitmap();

    ColorSpaceType getColorSpaceType();

    TensorBuffer getTensorBuffer(DataType dataType);
}
