package org.tensorflow.lite.support.image;

import android.graphics.Bitmap;
import android.graphics.Color;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.tensorflow.lite.DataType;
import org.tensorflow.lite.support.tensorbuffer.TensorBuffer;

/* JADX INFO: loaded from: classes21.dex */
public class ImageConversions {

    /* JADX INFO: renamed from: org.tensorflow.lite.support.image.ImageConversions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$tensorflow$lite$DataType;

        static {
            int[] iArr = new int[DataType.values().length];
            $SwitchMap$org$tensorflow$lite$DataType = iArr;
            try {
                iArr[DataType.UINT8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$tensorflow$lite$DataType[DataType.FLOAT32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private ImageConversions() {
    }

    public static void convertBitmapToTensorBuffer(Bitmap bitmap, TensorBuffer tensorBuffer) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i2 = width * height;
        int[] iArr = new int[i2];
        int i3 = 0;
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int[] iArr2 = {height, width, 3};
        int i4 = AnonymousClass1.$SwitchMap$org$tensorflow$lite$DataType[tensorBuffer.getDataType().ordinal()];
        if (i4 == 1) {
            byte[] bArr = new byte[i2 * 3];
            int i5 = 0;
            while (i3 < i2) {
                int i6 = iArr[i3];
                bArr[i5] = (byte) ((i6 >> 16) & 255);
                int i7 = i5 + 2;
                bArr[i5 + 1] = (byte) ((i6 >> 8) & 255);
                i5 += 3;
                bArr[i7] = (byte) (i6 & 255);
                i3++;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.order(ByteOrder.nativeOrder());
            tensorBuffer.loadBuffer(iArr2, byteBufferWrap);
            return;
        }
        if (i4 != 2) {
            throw new IllegalStateException("The type of TensorBuffer, " + tensorBuffer.buffer + ", is unsupported.");
        }
        float[] fArr = new float[i2 * 3];
        int i8 = 0;
        while (i3 < i2) {
            int i9 = iArr[i3];
            fArr[i8] = (i9 >> 16) & 255;
            int i10 = i8 + 2;
            fArr[i8 + 1] = (i9 >> 8) & 255;
            i8 += 3;
            fArr[i10] = i9 & 255;
            i3++;
        }
        tensorBuffer.loadArray(fArr, iArr2);
    }

    public static Bitmap convertGrayscaleTensorBufferToBitmap(TensorBuffer tensorBuffer) {
        DataType dataType = tensorBuffer.getDataType();
        DataType dataType2 = DataType.UINT8;
        if (dataType != dataType2) {
            tensorBuffer = TensorBuffer.createFrom(tensorBuffer, dataType2);
        }
        int[] shape = tensorBuffer.getShape();
        ColorSpaceType colorSpaceType = ColorSpaceType.GRAYSCALE;
        colorSpaceType.assertShape(shape);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(colorSpaceType.getWidth(shape), colorSpaceType.getHeight(shape), colorSpaceType.toBitmapConfig());
        tensorBuffer.buffer.rewind();
        bitmapCreateBitmap.copyPixelsFromBuffer(tensorBuffer.buffer);
        return bitmapCreateBitmap;
    }

    public static Bitmap convertRgbTensorBufferToBitmap(TensorBuffer tensorBuffer) {
        int[] shape = tensorBuffer.getShape();
        ColorSpaceType colorSpaceType = ColorSpaceType.RGB;
        colorSpaceType.assertShape(shape);
        int height = colorSpaceType.getHeight(shape);
        int width = colorSpaceType.getWidth(shape);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, colorSpaceType.toBitmapConfig());
        int i2 = width * height;
        int[] iArr = new int[i2];
        int[] intArray = tensorBuffer.getIntArray();
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = intArray[i3];
            int i6 = i3 + 2;
            int i7 = intArray[i3 + 1];
            i3 += 3;
            iArr[i4] = Color.rgb(i5, i7, intArray[i6]);
        }
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }
}
