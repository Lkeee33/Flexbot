package com.withpersona.sdk2.camera;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.Image;
import com.google.mlkit.vision.common.InputImage;

/* JADX INFO: compiled from: ImageToAnalyze.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface ImageToAnalyze {
    Bitmap getBitmap();

    Bitmap getCroppedBitmap(Rect rect);

    int getHeight();

    Image getImage();

    InputImage getInputImage();

    int getRotationDegrees();

    int getWidth();
}
